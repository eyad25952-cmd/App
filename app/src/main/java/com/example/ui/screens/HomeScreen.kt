package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Autorenew
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.HourglassTop
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.curriculum.FrenchContentLibrary
import com.example.data.curriculum.FrenchCurriculum
import com.example.data.curriculum.RotationScheduler
import com.example.data.model.DailyChallengeSpec
import com.example.data.model.LessonUnit
import com.example.data.model.UserProgress
import com.example.ui.components.FrenchLtrText
import com.example.ui.components.SpeakControlsRow
import com.example.ui.components.StatBadgePill
import com.example.ui.theme.CroissantContainer
import com.example.ui.theme.CroissantGold
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.OnCroissantContainer
import com.example.ui.theme.PlayfairDisplayFontFamily

@Composable
fun HomeScreen(
    progress: UserProgress,
    todayKey: String,
    rotationCycle: Long = RotationScheduler.currentCycleIndex(),
    rotationRemainingLabel: String = RotationScheduler.formatRemainingRotationAr(
        RotationScheduler.remainingUntilNextRotationMs()
    ),
    isGuestMode: Boolean = false,
    guestRemainingLabel: String = "",
    onRequestSignIn: () -> Unit = {},
    onOpenFlashcards: (String) -> Unit,
    onOpenUnitQuiz: (String) -> Unit,
    onOpenPlayHub: () -> Unit,
    onOpenLibrary: () -> Unit,
    onClaimDailyChallenge: (String) -> Unit,
    onSpeak: (String, Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    val featuredWord = remember(rotationCycle) { FrenchCurriculum.getWordOfCycle(rotationCycle) }
    val activeUnits = remember(rotationCycle) { FrenchCurriculum.getUnitsForCycle(rotationCycle) }
    val (levelTitleAr, levelTitleFr) = remember(progress.xp) {
        FrenchCurriculum.getLearnerLevelTitle(progress.xp)
    }

    val isToday = progress.lastPracticeDate == todayKey
    val todayXp = if (isToday) progress.dailyXp else 0L
    val todayWords = if (isToday) progress.dailyWordsReviewed else 0L
    val todayLessons = if (isToday) progress.dailyLessonsDone else 0L
    val todayGames = if (isToday) progress.dailyGamesPlayed else 0L

    val dailyFraction = (todayXp.toFloat() / progress.dailyGoalXp.coerceAtLeast(1L).toFloat())
        .coerceIn(0f, 1f)

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 700.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (isGuestMode) {
                item {
                    Surface(
                        color = CroissantContainer,
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("home_guest_trial_banner")
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.HourglassTop,
                                contentDescription = "الوقت المتبقي للضيف",
                                tint = OnCroissantContainer,
                                modifier = Modifier.size(22.dp)
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "تجربة الضيف (يوم واحد)",
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                    color = OnCroissantContainer
                                )
                                Text(
                                    text = "متبقي $guestRemainingLabel قبل طلب تسجيل الدخول",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = OnCroissantContainer.copy(alpha = 0.85f)
                                )
                            }
                            TextButton(
                                onClick = onRequestSignIn,
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("home_guest_signin_button")
                            ) {
                                Text("سجّل الآن")
                            }
                        }
                    }
                }
            }

            // Greeting & Hero Card
            item {
                Card(
                    shape = RoundedCornerShape(28.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                ) {
                    Column {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(136.dp)
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.img_hero_paris),
                                contentDescription = "مشهد مقهى باريسي",
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(
                                                Color.Black.copy(alpha = 0.15f),
                                                Color.Black.copy(alpha = 0.65f)
                                            )
                                        )
                                    )
                            )
                            Column(
                                modifier = Modifier
                                    .align(Alignment.BottomStart)
                                    .padding(16.dp)
                            ) {
                                Text(
                                    text = "أهلاً ${progress.displayName.substringBefore(" ")}!",
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = Color.White
                                )
                                Text(
                                    text = "$levelTitleAr • $levelTitleFr",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = Color.White.copy(alpha = 0.9f)
                                )
                            }
                        }

                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                StatBadgePill(
                                    emoji = "🔥",
                                    valueText = "${progress.streakDays}",
                                    label = "يوم متتالي",
                                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                                    modifier = Modifier.weight(1f)
                                )
                                StatBadgePill(
                                    emoji = "⭐",
                                    valueText = "${progress.xp}",
                                    label = "نقطة XP",
                                    containerColor = CroissantContainer,
                                    contentColor = OnCroissantContainer,
                                    modifier = Modifier.weight(1f)
                                )
                            }

                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = "شريط التقدم اليومي",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = "$todayXp / ${progress.dailyGoalXp} XP",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                                LinearProgressIndicator(
                                    progress = { dailyFraction },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(10.dp)
                                        .clip(RoundedCornerShape(5.dp)),
                                    color = EmeraldSuccess,
                                    trackColor = MaterialTheme.colorScheme.surfaceVariant,
                                    strokeCap = StrokeCap.Round
                                )
                            }
                        }
                    }
                }
            }

            // Daily Challenges System Card
            item {
                DailyChallengesCard(
                    todayKey = todayKey,
                    todayWords = todayWords,
                    todayLessons = todayLessons,
                    todayGames = todayGames,
                    claimedDailyChallenges = progress.claimedDailyChallenges,
                    onClaimChallenge = onClaimDailyChallenge,
                    onActionShortcut = { challengeId ->
                        when (challengeId) {
                            "daily_words_5" -> onOpenFlashcards(FrenchCurriculum.units.first().id)
                            "daily_lesson_1" -> onOpenLibrary()
                            else -> onOpenPlayHub()
                        }
                    }
                )
            }

            // Featured 30-Hour Word & Sentence Card
            item {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f)
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("featured_rotation_card")
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                color = MaterialTheme.colorScheme.primary,
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Text(
                                    text = "كلمة وجملة الـ 30 ساعة ✨",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onPrimary,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                            SpeakControlsRow(
                                onSpeakNormal = { onSpeak(featuredWord.french, false) },
                                onSpeakSlow = { onSpeak(featuredWord.french, true) },
                                compact = true
                            )
                        }

                        FrenchLtrText(
                            text = featuredWord.french,
                            style = MaterialTheme.typography.headlineMedium.copy(
                                fontFamily = PlayfairDisplayFontFamily,
                                fontWeight = FontWeight.Bold
                            ),
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            text = "${featuredWord.arabicMeaning}  •  النطق: ${featuredWord.arabicPhonetic}",
                            style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Surface(
                            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.72f),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    FrenchLtrText(
                                        text = featuredWord.exampleFr,
                                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = featuredWord.exampleAr,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                IconButton(
                                    onClick = { onSpeak(featuredWord.exampleFr, false) },
                                    modifier = Modifier.minimumInteractiveComponentSize()
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                        contentDescription = "استمع للجملة",
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        }
                        Text(
                            text = "⏳ تتجدد تلقائياً بكلمات وجمل جديدة كل 30 ساعة (باقي $rotationRemainingLabel)",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                        )
                    }
                }
            }

            // Section Title + 30-Hour Rotation Banner
            item {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "مسار الدروس الفرنسية",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = "${progress.masteredWords.size} / ${FrenchCurriculum.allWords.size} كلمة",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("rotation_banner_home")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Autorenew,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = "جميع الخانات تتجدد بكلمات وجمل جديدة كل 30 ساعة • التجديد خلال $rotationRemainingLabel",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                    }
                }
            }

            // Lesson Units List
            items(activeUnits, key = { it.id }) { unit ->
                LessonUnitCard(
                    unit = unit,
                    masteredIds = progress.masteredWords,
                    isCompleted = unit.id in progress.completedLessons,
                    onSpeakPreview = { text -> onSpeak(text, false) },
                    onStartFlashcards = { onOpenFlashcards(unit.id) },
                    onStartQuiz = { onOpenUnitQuiz(unit.id) }
                )
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}

@Composable
private fun DailyChallengesCard(
    todayKey: String,
    todayWords: Long,
    todayLessons: Long,
    todayGames: Long,
    claimedDailyChallenges: List<String>,
    onClaimChallenge: (String) -> Unit,
    onActionShortcut: (String) -> Unit
) {
    val challenges = FrenchContentLibrary.dailyChallenges
    val completedCount = challenges.count { spec ->
        val progressVal = when (spec.id) {
            "daily_words_5" -> todayWords
            "daily_lesson_1" -> todayLessons
            else -> todayGames
        }
        progressVal >= spec.targetCount
    }

    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("daily_challenges_card")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "التحديات اليومية 🎯",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Surface(
                    color = if (completedCount == challenges.size) {
                        EmeraldSuccess.copy(alpha = 0.16f)
                    } else {
                        CroissantContainer
                    },
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        text = "$completedCount / ${challenges.size} مكتمل",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = if (completedCount == challenges.size) EmeraldSuccess else OnCroissantContainer,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            LinearProgressIndicator(
                progress = { completedCount.toFloat() / challenges.size.coerceAtLeast(1).toFloat() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp)),
                color = CroissantGold,
                trackColor = MaterialTheme.colorScheme.surfaceVariant,
                strokeCap = StrokeCap.Round
            )

            challenges.forEach { spec ->
                val currentCount = when (spec.id) {
                    "daily_words_5" -> todayWords
                    "daily_lesson_1" -> todayLessons
                    else -> todayGames
                }.coerceAtMost(spec.targetCount)
                val isDone = currentCount >= spec.targetCount
                val isClaimed = "$todayKey:${spec.id}" in claimedDailyChallenges

                DailyChallengeRow(
                    spec = spec,
                    currentCount = currentCount,
                    isDone = isDone,
                    isClaimed = isClaimed,
                    onClaim = { onClaimChallenge(spec.id) },
                    onStart = { onActionShortcut(spec.id) }
                )
            }
        }
    }
}

@Composable
private fun DailyChallengeRow(
    spec: DailyChallengeSpec,
    currentCount: Long,
    isDone: Boolean,
    isClaimed: Boolean,
    onClaim: () -> Unit,
    onStart: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = spec.emoji,
                    style = MaterialTheme.typography.headlineMedium
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = spec.titleAr,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = spec.subtitleAr,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                when {
                    isClaimed -> {
                        Surface(
                            color = EmeraldSuccess.copy(alpha = 0.16f),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text(
                                text = "تمت ✓",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = EmeraldSuccess,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            )
                        }
                    }
                    isDone -> {
                        Button(
                            onClick = onClaim,
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = EmeraldSuccess),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("claim_challenge_${spec.id}")
                        ) {
                            Icon(
                                imageVector = Icons.Default.CardGiftcard,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("+${spec.bonusXp} XP")
                        }
                    }
                    else -> {
                        TextButton(
                            onClick = onStart,
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("start_challenge_${spec.id}")
                        ) {
                            Text("ابدأ (+${spec.bonusXp})")
                        }
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                LinearProgressIndicator(
                    progress = { currentCount.toFloat() / spec.targetCount.coerceAtLeast(1L).toFloat() },
                    modifier = Modifier
                        .weight(1f)
                        .height(6.dp)
                        .clip(RoundedCornerShape(3.dp)),
                    color = if (isDone) EmeraldSuccess else MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant,
                    strokeCap = StrokeCap.Round
                )
                Text(
                    text = "$currentCount/${spec.targetCount}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun LessonUnitCard(
    unit: LessonUnit,
    masteredIds: List<String>,
    isCompleted: Boolean,
    onSpeakPreview: (String) -> Unit,
    onStartFlashcards: () -> Unit,
    onStartQuiz: () -> Unit
) {
    val masteredInUnit = unit.words.count { it.id in masteredIds }
    val totalInUnit = unit.words.size.coerceAtLeast(1)
    val unitFraction = masteredInUnit.toFloat() / totalInUnit.toFloat()
    val previewWord = unit.words.firstOrNull()

    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("lesson_card_${unit.id}")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(52.dp)
                        .clip(CircleShape)
                        .background(unit.accentColor.copy(alpha = 0.14f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = unit.emojiIcon,
                        style = MaterialTheme.typography.headlineMedium
                    )
                }

                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = unit.titleAr,
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        if (isCompleted) {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = "درس مكتمل",
                                tint = EmeraldSuccess,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                    FrenchLtrText(
                        text = unit.titleFr,
                        style = MaterialTheme.typography.labelLarge,
                        color = unit.accentColor
                    )
                    Text(
                        text = unit.subtitleAr,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            if (previewWord != null) {
                Surface(
                    color = unit.accentColor.copy(alpha = 0.08f),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            FrenchLtrText(
                                text = "${previewWord.french}  •  ${previewWord.exampleFr}",
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.SemiBold),
                                color = unit.accentColor
                            )
                            Text(
                                text = "${previewWord.arabicMeaning} — ${previewWord.exampleAr}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        IconButton(
                            onClick = { onSpeakPreview(previewWord.exampleFr) },
                            modifier = Modifier.minimumInteractiveComponentSize()
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                contentDescription = "استمع للمثال",
                                tint = unit.accentColor
                            )
                        }
                    }
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "الإتقان",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "$masteredInUnit / ${unit.words.size} كلمات",
                        style = MaterialTheme.typography.labelMedium,
                        color = unit.accentColor
                    )
                }
                LinearProgressIndicator(
                    progress = { unitFraction },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(4.dp)),
                    color = unit.accentColor,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant,
                    strokeCap = StrokeCap.Round
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = onStartFlashcards,
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = unit.accentColor),
                    modifier = Modifier
                        .weight(1f)
                        .minimumInteractiveComponentSize()
                        .testTag("start_flashcards_${unit.id}")
                ) {
                    Icon(
                        imageVector = Icons.Default.PlayArrow,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("تعلّم البطاقات")
                }

                FilledTonalButton(
                    onClick = onStartQuiz,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .weight(1f)
                        .minimumInteractiveComponentSize()
                        .testTag("start_quiz_${unit.id}")
                ) {
                    Icon(
                        imageVector = Icons.Default.Quiz,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("تحدي سريع")
                }
            }
        }
    }
}
