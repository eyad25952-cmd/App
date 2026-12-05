package com.example.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.auth.GuestSessionManager
import com.example.data.model.CustomWord
import com.example.data.model.UiState
import com.example.data.model.UserProgress
import com.example.data.repository.LearningRepository
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class LearningViewModel(
    private val repository: LearningRepository?,
    private val guestSessionManager: GuestSessionManager?,
    private val currentUserId: String,
    private val isGuestMode: Boolean
) : ViewModel() {

    val progressState: StateFlow<UiState<UserProgress>> = if (isGuestMode && guestSessionManager != null) {
        guestSessionManager.guestProgress
            .map<UserProgress, UiState<UserProgress>> { UiState.Success(it) }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
                initialValue = UiState.Success(guestSessionManager.guestProgress.value)
            )
    } else {
        requireNotNull(repository).observeUserProgress(currentUserId)
            .map<UserProgress, UiState<UserProgress>> { UiState.Success(it) }
            .catch { error ->
                val firestoreError = generateSequence(error) { it.cause }
                    .filterIsInstance<FirebaseFirestoreException>()
                    .firstOrNull()
                if (firestoreError == null && error is CancellationException) throw error
                val rootError = firestoreError ?: error
                Log.w(TAG, "Error observing user progress", rootError)
                emit(UiState.Error(rootError.message ?: "تعذر تحميل تقدمك"))
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
                initialValue = UiState.Loading
            )
    }

    val customWordsState: StateFlow<UiState<List<CustomWord>>> = if (isGuestMode && guestSessionManager != null) {
        guestSessionManager.guestCustomWords
            .map<List<CustomWord>, UiState<List<CustomWord>>> { UiState.Success(it) }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
                initialValue = UiState.Success(guestSessionManager.guestCustomWords.value)
            )
    } else {
        requireNotNull(repository).observeCustomWords(currentUserId)
            .map<List<CustomWord>, UiState<List<CustomWord>>> { UiState.Success(it) }
            .catch { error ->
                val firestoreError = generateSequence(error) { it.cause }
                    .filterIsInstance<FirebaseFirestoreException>()
                    .firstOrNull()
                if (firestoreError == null && error is CancellationException) throw error
                val rootError = firestoreError ?: error
                Log.w(TAG, "Error observing custom words", rootError)
                emit(UiState.Error(rootError.message ?: "تعذر تحميل دفترك الخاص"))
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
                initialValue = UiState.Loading
            )
    }

    private val _feedbackMessage = MutableStateFlow<String?>(null)
    val feedbackMessage: StateFlow<String?> = _feedbackMessage.asStateFlow()

    val todayKey: String
        get() = repository?.todayDateString()
            ?: guestSessionManager?.todayDateString()
            ?: ""

    init {
        if (!isGuestMode && repository != null) {
            viewModelScope.launch {
                val displayName = FirebaseAuth.getInstance().currentUser?.displayName
                val seed = guestSessionManager?.consumePendingMigrationProgress()
                repository.ensureUserProfileExists(displayName, seed)
                    .onFailure { err ->
                        _feedbackMessage.value = "تعذر تهيئة الملف الشخصي: ${err.localizedMessage ?: "خطأ"}"
                    }
            }
        }
    }

    fun clearFeedback() {
        _feedbackMessage.value = null
    }

    private fun currentProgress(): UserProgress =
        (progressState.value as? UiState.Success)?.data ?: UserProgress(userId = currentUserId)

    fun markWordMastered(wordId: String, unitId: String) {
        if (isGuestMode && guestSessionManager != null) {
            guestSessionManager.markWordMastered(wordId, unitId)
            return
        }
        viewModelScope.launch {
            repository?.markWordMastered(currentProgress(), wordId, unitId)
                ?.onFailure { _feedbackMessage.value = "تعذر حفظ التقدم، تحقق من الاتصال." }
        }
    }

    fun recordShortLessonDone(unitId: String) {
        if (isGuestMode && guestSessionManager != null) {
            guestSessionManager.recordShortLessonCompleted(unitId)
            _feedbackMessage.value = "أحسنت! +15 XP لإكمال الدرس القصير 🎉"
            return
        }
        viewModelScope.launch {
            repository?.recordShortLessonCompleted(currentProgress(), unitId)
                ?.onSuccess { _feedbackMessage.value = "أحسنت! +15 XP لإكمال الدرس القصير 🎉" }
                ?.onFailure { _feedbackMessage.value = "تعذر حفظ التقدم." }
        }
    }

    fun recordStoryDone(storyId: String) {
        if (isGuestMode && guestSessionManager != null) {
            guestSessionManager.recordStoryCompleted(storyId)
            _feedbackMessage.value = "رائع! تمت إضافة نقاط القراءة إلى رصيدك 📖✨"
            return
        }
        viewModelScope.launch {
            repository?.recordStoryCompleted(currentProgress(), storyId)
                ?.onSuccess { _feedbackMessage.value = "رائع! تمت إضافة نقاط القراءة إلى رصيدك 📖✨" }
                ?.onFailure { _feedbackMessage.value = "تعذر حفظ التقدم." }
        }
    }

    fun claimDailyChallenge(challengeId: String) {
        if (isGuestMode && guestSessionManager != null) {
            val bonus = guestSessionManager.claimDailyChallenge(challengeId)
            if (bonus > 0) {
                _feedbackMessage.value = "مبروك! حصلت على مكافأة +$bonus XP 🏆"
            }
            return
        }
        viewModelScope.launch {
            repository?.claimDailyChallenge(currentProgress(), challengeId)
                ?.onSuccess { bonus ->
                    if (bonus > 0) {
                        _feedbackMessage.value = "مبروك! حصلت على مكافأة +$bonus XP 🏆"
                    }
                }
                ?.onFailure { _feedbackMessage.value = "تعذر استلام المكافأة الآن." }
        }
    }

    fun toggleFavoriteWord(wordId: String) {
        if (isGuestMode && guestSessionManager != null) {
            guestSessionManager.toggleFavoriteWord(wordId)
            return
        }
        viewModelScope.launch {
            repository?.toggleFavoriteWord(currentProgress(), wordId)
                ?.onFailure { _feedbackMessage.value = "تعذر تحديث المفضلة." }
        }
    }

    fun recordQuizOrGameWin(earnedXp: Long, unitId: String? = null) {
        if (isGuestMode && guestSessionManager != null) {
            guestSessionManager.recordQuizOrGameCompletion(earnedXp, unitId)
            return
        }
        viewModelScope.launch {
            repository?.recordQuizOrGameCompletion(currentProgress(), earnedXp, unitId)
                ?.onFailure { _feedbackMessage.value = "تعذر حفظ نقاط التحدي." }
        }
    }

    fun updateDailyGoal(goalXp: Long) {
        if (isGuestMode && guestSessionManager != null) {
            guestSessionManager.updateDailyGoal(goalXp)
            _feedbackMessage.value = "تم تحديث هدفك اليومي إلى $goalXp نقطة ✨"
            return
        }
        viewModelScope.launch {
            repository?.updateDailyGoal(goalXp)
                ?.onSuccess { _feedbackMessage.value = "تم تحديث هدفك اليومي إلى $goalXp نقطة ✨" }
                ?.onFailure { _feedbackMessage.value = "تعذر تحديث الهدف اليومي." }
        }
    }

    fun addCustomWord(french: String, arabic: String, phonetic: String?, note: String?) {
        val guest = guestSessionManager
        if (isGuestMode && guest != null) {
            runCatching {
                guest.addCustomWord(french, arabic, phonetic, note)
            }.onSuccess {
                _feedbackMessage.value = "تمت إضافة الكلمة مؤقتاً في وضع الضيف!"
            }.onFailure {
                _feedbackMessage.value = it.localizedMessage ?: "تعذر حفظ الكلمة."
            }
            return
        }
        viewModelScope.launch {
            repository?.addCustomWord(french, arabic, phonetic, note)
                ?.onSuccess { _feedbackMessage.value = "تمت إضافة الكلمة إلى دفترك!" }
                ?.onFailure { _feedbackMessage.value = it.localizedMessage ?: "تعذر حفظ الكلمة." }
        }
    }

    fun toggleCustomWordMastered(word: CustomWord) {
        if (isGuestMode && guestSessionManager != null) {
            guestSessionManager.toggleCustomWordMastered(word)
            return
        }
        viewModelScope.launch {
            repository?.toggleCustomWordMastered(word)
                ?.onFailure { _feedbackMessage.value = "تعذر تحديث حالة الكلمة." }
        }
    }

    fun deleteCustomWord(wordId: String) {
        if (isGuestMode && guestSessionManager != null) {
            guestSessionManager.deleteCustomWord(wordId)
            _feedbackMessage.value = "تم حذف الكلمة من دفترك."
            return
        }
        viewModelScope.launch {
            repository?.deleteCustomWord(wordId)
                ?.onSuccess { _feedbackMessage.value = "تم حذف الكلمة من دفترك." }
                ?.onFailure { _feedbackMessage.value = "تعذر حذف الكلمة." }
        }
    }

    private companion object {
        const val TAG = "LearningVM"
        const val STOP_TIMEOUT_MILLIS = 5000L
    }
}
