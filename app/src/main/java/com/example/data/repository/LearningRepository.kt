package com.example.data.repository

import android.content.Context
import com.example.R
import com.example.data.curriculum.FrenchContentLibrary
import com.example.data.curriculum.FrenchCurriculum
import com.example.data.model.CustomWord
import com.example.data.model.UserProgress
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

class LearningRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth
) {
    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private fun requireUserId(): String {
        return auth.currentUser?.uid
            ?: throw IllegalStateException("User must be signed in with Google before accessing Firestore.")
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

    fun observeUserProgress(userId: String): Flow<UserProgress> = flow {
        val uid = requireUserId()
        check(uid == userId) { "Signed-in user mismatch" }
        val docRef = db.collection("users").document(uid)
        val path = docRef.path
        emitAll(
            docRef.snapshots()
                .map { snapshot ->
                    snapshot.toObject(
                        UserProgress::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    ) ?: UserProgress(
                        userId = uid,
                        displayName = auth.currentUser?.displayName?.takeIf { it.isNotBlank() }?.take(60)
                            ?: "متعلم الفرنسية"
                    )
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exceptionToLog = firestoreError ?: (error as? Exception)
                    if (exceptionToLog != null && auth.currentUser?.uid == uid) {
                        handleFirestoreError(exceptionToLog, OperationType.GET, path)
                    }
                    throw error
                }
        )
    }

    fun observeCustomWords(userId: String): Flow<List<CustomWord>> = flow {
        val uid = requireUserId()
        check(uid == userId) { "Signed-in user mismatch" }
        val colRef = db.collection("users").document(uid).collection("customWords")
        val path = colRef.path
        emitAll(
            colRef.snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        CustomWord::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    ).sortedByDescending { it.createdAt?.seconds ?: 0L }
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exceptionToLog = firestoreError ?: (error as? Exception)
                    if (exceptionToLog != null && auth.currentUser?.uid == uid) {
                        handleFirestoreError(exceptionToLog, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    suspend fun ensureUserProfileExists(
        displayName: String?,
        initialSeed: UserProgress? = null
    ): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}"
        return try {
            val uid = requireUserId()
            val docRef = db.collection("users").document(uid)
            docPath = docRef.path
            val snapshot = docRef.get().await()
            if (!snapshot.exists()) {
                val safeName = (displayName?.trim()?.takeIf { it.isNotEmpty() } ?: "متعلم الفرنسية").take(80)
                val today = todayDateString()
                val sameDaySeed = initialSeed?.lastPracticeDate == today
                val payload = mapOf(
                    "userId" to uid,
                    "displayName" to safeName,
                    "xp" to (initialSeed?.xp ?: 0L).coerceIn(0L, 10_000_000L),
                    "streakDays" to (initialSeed?.streakDays ?: 0L).coerceIn(0L, 10_000L),
                    "dailyXp" to (if (sameDaySeed) initialSeed?.dailyXp ?: 0L else 0L).coerceIn(0L, 100_000L),
                    "dailyGoalXp" to (initialSeed?.dailyGoalXp ?: 50L).coerceIn(10L, 1000L),
                    "dailyWordsReviewed" to (if (sameDaySeed) initialSeed?.dailyWordsReviewed ?: 0L else 0L).coerceIn(0L, 10_000L),
                    "dailyLessonsDone" to (if (sameDaySeed) initialSeed?.dailyLessonsDone ?: 0L else 0L).coerceIn(0L, 10_000L),
                    "dailyGamesPlayed" to (if (sameDaySeed) initialSeed?.dailyGamesPlayed ?: 0L else 0L).coerceIn(0L, 10_000L),
                    "claimedDailyChallenges" to (if (sameDaySeed) initialSeed?.claimedDailyChallenges.orEmpty() else emptyList()).take(50),
                    "completedStories" to (initialSeed?.completedStories.orEmpty()).take(50),
                    "lastPracticeDate" to today,
                    "completedLessons" to (initialSeed?.completedLessons.orEmpty()).take(50),
                    "masteredWords" to (initialSeed?.masteredWords.orEmpty()).take(500),
                    "favoriteWords" to (initialSeed?.favoriteWords.orEmpty()).take(500),
                    "quizzesCompleted" to (initialSeed?.quizzesCompleted ?: 0L).coerceIn(0L, 1_000_000L),
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                docRef.set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    private data class DailyMetrics(
        val streakDays: Long,
        val dailyXp: Long,
        val dailyWordsReviewed: Long,
        val dailyLessonsDone: Long,
        val dailyGamesPlayed: Long,
        val claimedToday: List<String>,
        val today: String
    )

    private fun computeDailyMetrics(
        current: UserProgress,
        earnedXp: Long,
        wordsDelta: Long = 0L,
        lessonsDelta: Long = 0L,
        gamesDelta: Long = 0L
    ): DailyMetrics {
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
        return DailyMetrics(
            streakDays = newStreak,
            dailyXp = newDailyXp,
            dailyWordsReviewed = newWords,
            dailyLessonsDone = newLessons,
            dailyGamesPlayed = newGames,
            claimedToday = claimedToday,
            today = today
        )
    }

    suspend fun markWordMastered(
        current: UserProgress,
        wordId: String,
        unitId: String
    ): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}"
        return try {
            val uid = requireUserId()
            val docRef = db.collection("users").document(uid)
            docPath = docRef.path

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

            val m = computeDailyMetrics(
                current = current,
                earnedXp = earnedXp,
                wordsDelta = 1L,
                lessonsDelta = if (newlyCompletedUnit) 1L else 0L
            )
            docRef.update(
                mapOf(
                    "xp" to (current.xp + earnedXp),
                    "dailyXp" to m.dailyXp,
                    "streakDays" to m.streakDays,
                    "dailyWordsReviewed" to m.dailyWordsReviewed,
                    "dailyLessonsDone" to m.dailyLessonsDone,
                    "dailyGamesPlayed" to m.dailyGamesPlayed,
                    "claimedDailyChallenges" to m.claimedToday,
                    "lastPracticeDate" to m.today,
                    "masteredWords" to updatedMastered,
                    "completedLessons" to updatedCompletedLessons,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun recordShortLessonCompleted(
        current: UserProgress,
        unitId: String
    ): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}"
        return try {
            val uid = requireUserId()
            val docRef = db.collection("users").document(uid)
            docPath = docRef.path

            val updatedLessons = if (unitId !in current.completedLessons) {
                (current.completedLessons + unitId).take(50)
            } else {
                current.completedLessons
            }
            val m = computeDailyMetrics(current = current, earnedXp = 15L, lessonsDelta = 1L)
            docRef.update(
                mapOf(
                    "xp" to (current.xp + 15L),
                    "dailyXp" to m.dailyXp,
                    "streakDays" to m.streakDays,
                    "dailyWordsReviewed" to m.dailyWordsReviewed,
                    "dailyLessonsDone" to m.dailyLessonsDone,
                    "dailyGamesPlayed" to m.dailyGamesPlayed,
                    "claimedDailyChallenges" to m.claimedToday,
                    "lastPracticeDate" to m.today,
                    "completedLessons" to updatedLessons,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun recordStoryCompleted(
        current: UserProgress,
        storyId: String
    ): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}"
        return try {
            val uid = requireUserId()
            val docRef = db.collection("users").document(uid)
            docPath = docRef.path

            val alreadyDone = storyId in current.completedStories
            val earnedXp = if (alreadyDone) 5L else 20L
            val updatedStories = if (alreadyDone) current.completedStories else (current.completedStories + storyId).take(50)
            val m = computeDailyMetrics(current = current, earnedXp = earnedXp, lessonsDelta = 1L)
            docRef.update(
                mapOf(
                    "xp" to (current.xp + earnedXp),
                    "dailyXp" to m.dailyXp,
                    "streakDays" to m.streakDays,
                    "dailyWordsReviewed" to m.dailyWordsReviewed,
                    "dailyLessonsDone" to m.dailyLessonsDone,
                    "dailyGamesPlayed" to m.dailyGamesPlayed,
                    "claimedDailyChallenges" to m.claimedToday,
                    "completedStories" to updatedStories,
                    "lastPracticeDate" to m.today,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun claimDailyChallenge(
        current: UserProgress,
        challengeId: String
    ): Result<Long> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}"
        return try {
            val uid = requireUserId()
            val spec = FrenchContentLibrary.dailyChallenges.firstOrNull { it.id == challengeId }
                ?: error("Unknown challenge")
            val today = todayDateString()
            val claimKey = "$today:$challengeId"
            val m = computeDailyMetrics(current = current, earnedXp = spec.bonusXp)
            if (claimKey in m.claimedToday) {
                return Result.success(0L)
            }
            val updatedClaims = (m.claimedToday + claimKey).take(50)
            val docRef = db.collection("users").document(uid)
            docPath = docRef.path
            docRef.update(
                mapOf(
                    "xp" to (current.xp + spec.bonusXp),
                    "dailyXp" to m.dailyXp,
                    "streakDays" to m.streakDays,
                    "dailyWordsReviewed" to m.dailyWordsReviewed,
                    "dailyLessonsDone" to m.dailyLessonsDone,
                    "dailyGamesPlayed" to m.dailyGamesPlayed,
                    "claimedDailyChallenges" to updatedClaims,
                    "lastPracticeDate" to m.today,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(spec.bonusXp)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun toggleFavoriteWord(current: UserProgress, wordId: String): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}"
        return try {
            val uid = requireUserId()
            val docRef = db.collection("users").document(uid)
            docPath = docRef.path

            val updatedFavorites = if (wordId in current.favoriteWords) {
                current.favoriteWords.filterNot { it == wordId }
            } else {
                (current.favoriteWords + wordId).take(500)
            }
            docRef.update(
                mapOf(
                    "favoriteWords" to updatedFavorites,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun recordQuizOrGameCompletion(
        current: UserProgress,
        earnedXp: Long,
        unitId: String? = null
    ): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}"
        return try {
            val uid = requireUserId()
            val docRef = db.collection("users").document(uid)
            docPath = docRef.path

            val safeXp = earnedXp.coerceIn(0L, 500L)
            val m = computeDailyMetrics(
                current = current,
                earnedXp = safeXp,
                lessonsDelta = if (unitId != null) 1L else 0L,
                gamesDelta = 1L
            )
            val updatedCompletedLessons = if (unitId != null && unitId !in current.completedLessons && safeXp >= 20L) {
                (current.completedLessons + unitId).take(50)
            } else {
                current.completedLessons
            }

            docRef.update(
                mapOf(
                    "xp" to (current.xp + safeXp),
                    "dailyXp" to m.dailyXp,
                    "streakDays" to m.streakDays,
                    "dailyWordsReviewed" to m.dailyWordsReviewed,
                    "dailyLessonsDone" to m.dailyLessonsDone,
                    "dailyGamesPlayed" to m.dailyGamesPlayed,
                    "claimedDailyChallenges" to m.claimedToday,
                    "lastPracticeDate" to m.today,
                    "completedLessons" to updatedCompletedLessons,
                    "quizzesCompleted" to (current.quizzesCompleted + 1L),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun updateDailyGoal(goalXp: Long): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}"
        return try {
            val uid = requireUserId()
            val safeGoal = goalXp.coerceIn(10L, 1000L)
            val docRef = db.collection("users").document(uid)
            docPath = docRef.path
            docRef.update(
                mapOf(
                    "dailyGoalXp" to safeGoal,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun addCustomWord(
        french: String,
        arabic: String,
        phonetic: String?,
        note: String?
    ): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}/customWords"
        return try {
            val uid = requireUserId()
            val cleanFrench = french.trim().take(120)
            val cleanArabic = arabic.trim().take(120)
            require(cleanFrench.isNotEmpty() && cleanArabic.isNotEmpty()) {
                "يرجى كتابة الكلمة الفرنسية ومعناها بالعربية"
            }
            val cleanPhonetic = phonetic?.trim()?.takeIf { it.isNotEmpty() }?.take(120)
            val cleanNote = note?.trim()?.takeIf { it.isNotEmpty() }?.take(250)

            val docRef = db.collection("users").document(uid).collection("customWords").document()
            docPath = docRef.path
            val payload = mapOf(
                "userId" to uid,
                "french" to cleanFrench,
                "arabic" to cleanArabic,
                "phonetic" to cleanPhonetic,
                "note" to cleanNote,
                "mastered" to false,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            ).filterValues { it != null } as Map<String, Any>

            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun toggleCustomWordMastered(word: CustomWord): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}/customWords/${word.id}"
        return try {
            val uid = requireUserId()
            require(word.id.isNotBlank()) { "Word ID must not be blank" }
            val docRef = db.collection("users").document(uid).collection("customWords").document(word.id)
            docPath = docRef.path
            docRef.update(
                mapOf(
                    "mastered" to !word.mastered,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun deleteCustomWord(wordId: String): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}/customWords/$wordId"
        return try {
            val uid = requireUserId()
            require(wordId.isNotBlank()) { "Word ID must not be blank" }
            val docRef = db.collection("users").document(uid).collection("customWords").document(wordId)
            docPath = docRef.path
            docRef.delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }
}
