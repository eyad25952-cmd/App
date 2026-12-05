package com.example.auth

import android.content.Context
import android.content.SharedPreferences
import com.example.data.curriculum.FrenchContentLibrary
import com.example.data.curriculum.FrenchCurriculum
import com.example.data.model.CustomWord
import com.example.data.model.UserProgress
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.UUID

enum class GuestEligibility {
    AVAILABLE,
    ACTIVE_TRIAL,
    EXPIRED,
    UNAVAILABLE_RETURNING_USER
}

object GuestTrialPolicy {
    const val GUEST_TRIAL_DURATION_MS: Long = 24L * 60L * 60L * 1000L
    const val GUEST_USER_ID: String = "guest_trial_user"

    fun evaluateEligibility(
        guestStartedAtMs: Long,
        hasEverSignedInGoogle: Boolean,
        nowMs: Long
    ): GuestEligibility {
        if (hasEverSignedInGoogle) {
            return GuestEligibility.UNAVAILABLE_RETURNING_USER
        }
        if (guestStartedAtMs <= 0L) {
            return GuestEligibility.AVAILABLE
        }
        val elapsed = nowMs - guestStartedAtMs
        return if (elapsed in 0L until GUEST_TRIAL_DURATION_MS) {
            GuestEligibility.ACTIVE_TRIAL
        } else {
            GuestEligibility.EXPIRED
        }
    }

    fun remainingTrialMs(guestStartedAtMs: Long, nowMs: Long): Long {
        if (guestStartedAtMs <= 0L) return 0L
        val elapsed = nowMs - guestStartedAtMs
        if (elapsed < 0L) return 0L
        return (GUEST_TRIAL_DURATION_MS - elapsed).coerceIn(0L, GUEST_TRIAL_DURATION_MS)
    }

    fun formatRemainingTimeAr(remainingMs: Long): String {
        val totalMinutes = (remainingMs / 60_000L).coerceAtLeast(1L)
        val hours = totalMinutes / 60L
        val minutes = totalMinutes % 60L
        return when {
            hours > 0L && minutes > 0L -> "$hours ساعة و $minutes دقيقة"
            hours > 0L -> "$hours ساعة"
            else -> "$minutes دقيقة"
        }
    }
}

class GuestSessionManager(context: Context) {

    private val prefs: SharedPreferences = context.applicationContext.getSharedPreferences(
        PREFS_NAME,
        Context.MODE_PRIVATE
    )

    private val _guestProgress = MutableStateFlow(loadProgress())
    val guestProgress: StateFlow<UserProgress> = _guestProgress.asStateFlow()

    private val _guestCustomWords = MutableStateFlow(loadCustomWords())
    val guestCustomWords: StateFlow<List<CustomWord>> = _guestCustomWords.asStateFlow()

    fun getGuestStartedAtMs(): Long = prefs.getLong(KEY_GUEST_STARTED_AT_MS, 0L)

    fun hasEverSignedInGoogle(): Boolean = prefs.getBoolean(KEY_HAS_SIGNED_IN_GOOGLE, false)

    fun isGuestSessionActive(nowMs: Long = System.currentTimeMillis()): Boolean {
        if (!prefs.getBoolean(KEY_GUEST_ACTIVE, false)) return false
        return getEligibility(nowMs) == GuestEligibility.ACTIVE_TRIAL
    }

    fun getEligibility(nowMs: Long = System.currentTimeMillis()): GuestEligibility {
        return GuestTrialPolicy.evaluateEligibility(
            guestStartedAtMs = getGuestStartedAtMs(),
            hasEverSignedInGoogle = hasEverSignedInGoogle(),
            nowMs = nowMs
        )
    }

    fun remainingTrialMs(nowMs: Long = System.currentTimeMillis()): Long {
        if (hasEverSignedInGoogle()) return 0L
        return GuestTrialPolicy.remainingTrialMs(getGuestStartedAtMs(), nowMs)
    }

    fun startOrResumeGuestTrial(nowMs: Long = System.currentTimeMillis()): Boolean {
        val eligibility = getEligibility(nowMs)
        return when (eligibility) {
            GuestEligibility.AVAILABLE -> {
                val initial = UserProgress(
                    userId = GuestTrialPolicy.GUEST_USER_ID,
                    displayName = "ضيف بونجور",
                    lastPracticeDate = todayDateString()
                )
                prefs.edit()
                    .putLong(KEY_GUEST_STARTED_AT_MS, nowMs)
                    .putBoolean(KEY_GUEST_ACTIVE, true)
                    .putBoolean(KEY_GUEST_PENDING_MIGRATION, true)
                    .apply()
                saveProgress(initial)
                true
            }
            GuestEligibility.ACTIVE_TRIAL -> {
                prefs.edit().putBoolean(KEY_GUEST_ACTIVE, true).apply()
                true
            }
            GuestEligibility.EXPIRED, GuestEligibility.UNAVAILABLE_RETURNING_USER -> {
                prefs.edit().putBoolean(KEY_GUEST_ACTIVE, false).apply()
                false
            }
        }
    }

    fun pauseGuestSession() {
        prefs.edit().putBoolean(KEY_GUEST_ACTIVE, false).apply()
    }

    fun markSignedInWithGoogle() {
        prefs.edit()
            .putBoolean(KEY_HAS_SIGNED_IN_GOOGLE, true)
            .putBoolean(KEY_GUEST_ACTIVE, false)
            .apply()
    }

    fun consumePendingMigrationProgress(): UserProgress? {
        if (!prefs.getBoolean(KEY_GUEST_PENDING_MIGRATION, false)) return null
        val progress = loadProgress()
        prefs.edit().putBoolean(KEY_GUEST_PENDING_MIGRATION, false).apply()
        return progress.takeIf {
            it.xp > 0L || it.masteredWords.isNotEmpty() || it.completedStories.isNotEmpty() ||
                it.completedLessons.isNotEmpty() || it.favoriteWords.isNotEmpty()
        }
    }

    fun todayDateString(): String {
        val fmt = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        return fmt.format(Date())
    }

    private fun yesterdayDateString(): String {
        val cal = Calendar.getInstance()
        cal.add(Calendar.DAY_OF_YEAR, -1)
        val fmt = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        return fmt.format(cal.time)
    }

    private fun applyDailyMetrics(
        current: UserProgress,
        earnedXp: Long,
        wordsDelta: Long = 0L,
        lessonsDelta: Long = 0L,
        gamesDelta: Long = 0L
    ): UserProgress {
        val today = todayDateString()
        val yesterday = yesterdayDateString()
        val sameDay = current.lastPracticeDate == today

        val newDailyXp = (if (sameDay) current.dailyXp else 0L) + earnedXp
        val newWords = (if (sameDay) current.dailyWordsReviewed else 0L) + wordsDelta
        val newLessons = (if (sameDay) current.dailyLessonsDone else 0L) + lessonsDelta
        val newGames = (if (sameDay) current.dailyGamesPlayed else 0L) + gamesDelta
        val claimedToday = current.claimedDailyChallenges.filter { it.startsWith("$today:") }.take(50)

        val newStreak = when (current.lastPracticeDate) {
            today -> if (current.streakDays == 0L && earnedXp > 0) 1L else current.streakDays
            yesterday -> current.streakDays + 1L
            else -> if (earnedXp > 0) 1L else current.streakDays
        }

        return current.copy(
            xp = current.xp + earnedXp,
            dailyXp = newDailyXp,
            streakDays = newStreak,
            dailyWordsReviewed = newWords,
            dailyLessonsDone = newLessons,
            dailyGamesPlayed = newGames,
            claimedDailyChallenges = claimedToday,
            lastPracticeDate = today
        )
    }

    fun markWordMastered(wordId: String, unitId: String) {
        val current = _guestProgress.value
        val alreadyMastered = wordId in current.masteredWords
        val updatedMastered = if (alreadyMastered) current.masteredWords else (current.masteredWords + wordId).take(500)
        val earnedXp = if (alreadyMastered) 2L else 10L
        val unitWordIds = FrenchCurriculum.getUnitById(unitId).words.map { it.id }
        val unitCompletedNow = unitWordIds.all { it in updatedMastered }
        val newlyCompletedUnit = unitCompletedNow && unitId !in current.completedLessons
        val updatedCompletedLessons = if (newlyCompletedUnit) {
            (current.completedLessons + unitId).take(50)
        } else {
            current.completedLessons
        }
        val next = applyDailyMetrics(
            current = current,
            earnedXp = earnedXp,
            wordsDelta = 1L,
            lessonsDelta = if (newlyCompletedUnit) 1L else 0L
        ).copy(
            masteredWords = updatedMastered,
            completedLessons = updatedCompletedLessons
        )
        saveProgress(next)
    }

    fun recordShortLessonCompleted(unitId: String) {
        val current = _guestProgress.value
        val updatedLessons = if (unitId !in current.completedLessons) {
            (current.completedLessons + unitId).take(50)
        } else {
            current.completedLessons
        }
        val next = applyDailyMetrics(
            current = current,
            earnedXp = 15L,
            lessonsDelta = 1L
        ).copy(completedLessons = updatedLessons)
        saveProgress(next)
    }

    fun recordStoryCompleted(storyId: String) {
        val current = _guestProgress.value
        val alreadyDone = storyId in current.completedStories
        val earnedXp = if (alreadyDone) 5L else 20L
        val updatedStories = if (alreadyDone) current.completedStories else (current.completedStories + storyId).take(50)
        val next = applyDailyMetrics(
            current = current,
            earnedXp = earnedXp,
            lessonsDelta = 1L
        ).copy(completedStories = updatedStories)
        saveProgress(next)
    }

    fun claimDailyChallenge(challengeId: String): Long {
        val current = _guestProgress.value
        val spec = FrenchContentLibrary.dailyChallenges.firstOrNull { it.id == challengeId } ?: return 0L
        val today = todayDateString()
        val claimKey = "$today:$challengeId"
        val withMetrics = applyDailyMetrics(current = current, earnedXp = spec.bonusXp)
        if (claimKey in withMetrics.claimedDailyChallenges) return 0L
        val next = withMetrics.copy(
            claimedDailyChallenges = (withMetrics.claimedDailyChallenges + claimKey).take(50)
        )
        saveProgress(next)
        return spec.bonusXp
    }

    fun toggleFavoriteWord(wordId: String) {
        val current = _guestProgress.value
        val updatedFavorites = if (wordId in current.favoriteWords) {
            current.favoriteWords.filterNot { it == wordId }
        } else {
            (current.favoriteWords + wordId).take(500)
        }
        saveProgress(current.copy(favoriteWords = updatedFavorites))
    }

    fun recordQuizOrGameCompletion(earnedXp: Long, unitId: String? = null) {
        val current = _guestProgress.value
        val safeXp = earnedXp.coerceIn(0L, 500L)
        val updatedLessons = if (unitId != null && unitId !in current.completedLessons && safeXp >= 20L) {
            (current.completedLessons + unitId).take(50)
        } else {
            current.completedLessons
        }
        val next = applyDailyMetrics(
            current = current,
            earnedXp = safeXp,
            lessonsDelta = if (unitId != null) 1L else 0L,
            gamesDelta = 1L
        ).copy(
            completedLessons = updatedLessons,
            quizzesCompleted = current.quizzesCompleted + 1L
        )
        saveProgress(next)
    }

    fun updateDailyGoal(goalXp: Long) {
        val current = _guestProgress.value
        saveProgress(current.copy(dailyGoalXp = goalXp.coerceIn(10L, 1000L)))
    }

    fun addCustomWord(french: String, arabic: String, phonetic: String?, note: String?) {
        val cleanFrench = french.trim().take(120)
        val cleanArabic = arabic.trim().take(120)
        require(cleanFrench.isNotEmpty() && cleanArabic.isNotEmpty()) {
            "يرجى كتابة الكلمة الفرنسية ومعناها بالعربية"
        }
        val newWord = CustomWord(
            id = "guest_${UUID.randomUUID()}",
            userId = GuestTrialPolicy.GUEST_USER_ID,
            french = cleanFrench,
            arabic = cleanArabic,
            phonetic = phonetic?.trim()?.takeIf { it.isNotEmpty() }?.take(120),
            note = note?.trim()?.takeIf { it.isNotEmpty() }?.take(250),
            mastered = false
        )
        val updated = listOf(newWord) + _guestCustomWords.value
        saveCustomWords(updated)
    }

    fun toggleCustomWordMastered(word: CustomWord) {
        val updated = _guestCustomWords.value.map {
            if (it.id == word.id) it.copy(mastered = !it.mastered) else it
        }
        saveCustomWords(updated)
    }

    fun deleteCustomWord(wordId: String) {
        val updated = _guestCustomWords.value.filterNot { it.id == wordId }
        saveCustomWords(updated)
    }

    private fun saveProgress(progress: UserProgress) {
        _guestProgress.value = progress
        val obj = JSONObject().apply {
            put("xp", progress.xp)
            put("streakDays", progress.streakDays)
            put("dailyXp", progress.dailyXp)
            put("dailyGoalXp", progress.dailyGoalXp)
            put("dailyWordsReviewed", progress.dailyWordsReviewed)
            put("dailyLessonsDone", progress.dailyLessonsDone)
            put("dailyGamesPlayed", progress.dailyGamesPlayed)
            put("claimedDailyChallenges", JSONArray(progress.claimedDailyChallenges))
            put("completedStories", JSONArray(progress.completedStories))
            put("lastPracticeDate", progress.lastPracticeDate)
            put("completedLessons", JSONArray(progress.completedLessons))
            put("masteredWords", JSONArray(progress.masteredWords))
            put("favoriteWords", JSONArray(progress.favoriteWords))
            put("quizzesCompleted", progress.quizzesCompleted)
        }
        prefs.edit().putString(KEY_GUEST_PROGRESS_JSON, obj.toString()).apply()
    }

    private fun loadProgress(): UserProgress {
        val raw = prefs.getString(KEY_GUEST_PROGRESS_JSON, null)
            ?: return UserProgress(
                userId = GuestTrialPolicy.GUEST_USER_ID,
                displayName = "ضيف بونجور",
                lastPracticeDate = todayDateString()
            )
        return try {
            val obj = JSONObject(raw)
            UserProgress(
                userId = GuestTrialPolicy.GUEST_USER_ID,
                displayName = "ضيف بونجور",
                xp = obj.optLong("xp", 0L),
                streakDays = obj.optLong("streakDays", 0L),
                dailyXp = obj.optLong("dailyXp", 0L),
                dailyGoalXp = obj.optLong("dailyGoalXp", 50L),
                dailyWordsReviewed = obj.optLong("dailyWordsReviewed", 0L),
                dailyLessonsDone = obj.optLong("dailyLessonsDone", 0L),
                dailyGamesPlayed = obj.optLong("dailyGamesPlayed", 0L),
                claimedDailyChallenges = obj.optJSONArray("claimedDailyChallenges").toStringList(),
                completedStories = obj.optJSONArray("completedStories").toStringList(),
                lastPracticeDate = obj.optString("lastPracticeDate", todayDateString()),
                completedLessons = obj.optJSONArray("completedLessons").toStringList(),
                masteredWords = obj.optJSONArray("masteredWords").toStringList(),
                favoriteWords = obj.optJSONArray("favoriteWords").toStringList(),
                quizzesCompleted = obj.optLong("quizzesCompleted", 0L)
            )
        } catch (_: Exception) {
            UserProgress(
                userId = GuestTrialPolicy.GUEST_USER_ID,
                displayName = "ضيف بونجور",
                lastPracticeDate = todayDateString()
            )
        }
    }

    private fun saveCustomWords(words: List<CustomWord>) {
        _guestCustomWords.value = words
        val arr = JSONArray()
        words.forEach { cw ->
            arr.put(
                JSONObject().apply {
                    put("id", cw.id)
                    put("french", cw.french)
                    put("arabic", cw.arabic)
                    put("phonetic", cw.phonetic ?: "")
                    put("note", cw.note ?: "")
                    put("mastered", cw.mastered)
                }
            )
        }
        prefs.edit().putString(KEY_GUEST_CUSTOM_WORDS_JSON, arr.toString()).apply()
    }

    private fun loadCustomWords(): List<CustomWord> {
        val raw = prefs.getString(KEY_GUEST_CUSTOM_WORDS_JSON, null) ?: return emptyList()
        return try {
            val arr = JSONArray(raw)
            buildList {
                for (i in 0 until arr.length()) {
                    val obj = arr.getJSONObject(i)
                    add(
                        CustomWord(
                            id = obj.optString("id"),
                            userId = GuestTrialPolicy.GUEST_USER_ID,
                            french = obj.optString("french"),
                            arabic = obj.optString("arabic"),
                            phonetic = obj.optString("phonetic").takeIf { it.isNotBlank() },
                            note = obj.optString("note").takeIf { it.isNotBlank() },
                            mastered = obj.optBoolean("mastered", false)
                        )
                    )
                }
            }
        } catch (_: Exception) {
            emptyList()
        }
    }

    private fun JSONArray?.toStringList(): List<String> {
        if (this == null) return emptyList()
        return buildList {
            for (i in 0 until length()) {
                val item = optString(i)
                if (item.isNotBlank()) add(item)
            }
        }
    }

    private companion object {
        const val PREFS_NAME = "bonjour_guest_prefs"
        const val KEY_GUEST_STARTED_AT_MS = "guest_started_at_ms"
        const val KEY_GUEST_ACTIVE = "guest_mode_active"
        const val KEY_HAS_SIGNED_IN_GOOGLE = "has_ever_signed_in_google"
        const val KEY_GUEST_PENDING_MIGRATION = "guest_pending_migration"
        const val KEY_GUEST_PROGRESS_JSON = "guest_progress_json"
        const val KEY_GUEST_CUSTOM_WORDS_JSON = "guest_custom_words_json"
    }
}
