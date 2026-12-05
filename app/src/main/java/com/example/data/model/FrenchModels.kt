package com.example.data.model

import androidx.annotation.Keep
import androidx.compose.ui.graphics.Color
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String) : UiState<Nothing>
}

@Keep
@IgnoreExtraProperties
data class UserProgress(
    val userId: String = "",
    val displayName: String = "متعلم الفرنسية",
    val xp: Long = 0L,
    val streakDays: Long = 0L,
    val dailyXp: Long = 0L,
    val dailyGoalXp: Long = 50L,
    val dailyWordsReviewed: Long = 0L,
    val dailyLessonsDone: Long = 0L,
    val dailyGamesPlayed: Long = 0L,
    val claimedDailyChallenges: List<String> = emptyList(),
    val completedStories: List<String> = emptyList(),
    val lastPracticeDate: String = "",
    val completedLessons: List<String> = emptyList(),
    val masteredWords: List<String> = emptyList(),
    val favoriteWords: List<String> = emptyList(),
    val quizzesCompleted: Long = 0L,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class CustomWord(
    @DocumentId val id: String = "",
    val userId: String = "",
    val french: String = "",
    val arabic: String = "",
    val phonetic: String? = null,
    val note: String? = null,
    val mastered: Boolean = false,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

data class VocabWord(
    val id: String,
    val unitId: String,
    val french: String,
    val arabicMeaning: String,
    val arabicPhonetic: String,
    val latinPhonetic: String,
    val exampleFr: String,
    val exampleAr: String,
    val tipAr: String,
    val visualEmoji: String = "🇫🇷"
)

data class LessonUnit(
    val id: String,
    val titleAr: String,
    val titleFr: String,
    val subtitleAr: String,
    val emojiIcon: String,
    val accentColor: Color,
    val words: List<VocabWord>
)

data class BadgeInfo(
    val id: String,
    val titleAr: String,
    val descriptionAr: String,
    val iconEmoji: String,
    val unlocked: Boolean
)

data class DailyChallengeSpec(
    val id: String,
    val titleAr: String,
    val subtitleAr: String,
    val emoji: String,
    val targetCount: Long,
    val bonusXp: Long
)

enum class ContentDifficulty(val titleAr: String, val titleFr: String, val badgeColorHex: Long) {
    EASY("مستوى سهل", "Facile • A1–A2", 0xFF10B981L),
    MEDIUM("مستوى متوسط", "Intermédiaire • B1–B2", 0xFFD97706L),
    HARD("مستوى صعب", "Avancé • C1", 0xFFE04F5FL);

    val badgeColor: Color
        get() = Color(badgeColorHex)
}

data class StoryParagraph(
    val french: String,
    val arabic: String
)

data class FrenchStory(
    val id: String,
    val titleFr: String,
    val titleAr: String,
    val authorOrSource: String,
    val difficulty: ContentDifficulty,
    val readTimeMinutes: Int,
    val coverEmoji: String,
    val summaryAr: String,
    val keyVocabulary: List<Pair<String, String>>,
    val paragraphs: List<StoryParagraph>
)

data class FrenchMovie(
    val id: String,
    val titleFr: String,
    val titleAr: String,
    val year: Int,
    val director: String,
    val genreAr: String,
    val difficulty: ContentDifficulty,
    val posterEmoji: String,
    val synopsisAr: String,
    val whyThisLevelAr: String,
    val usefulQuotes: List<Pair<String, String>>
)
