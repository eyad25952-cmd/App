package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Autorenew
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Extension
import androidx.compose.material.icons.filled.Hearing
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.curriculum.FrenchCurriculum
import com.example.data.curriculum.RotationScheduler
import com.example.data.model.VocabWord
import com.example.ui.components.FrenchLtrText
import com.example.ui.components.SpeakControlsRow
import com.example.ui.theme.CobaltPrimary
import com.example.ui.theme.CroissantGold
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.PlayfairDisplayFontFamily
import com.example.ui.theme.RougeCoral
import kotlinx.coroutines.delay

enum class GameMode {
    HUB,
    TIMED_VOCAB,
    QUICK_QUIZ,
    MATCH_PAIRS,
    LISTENING
}

@Composable
fun PlayHubScreen(
    frenchVoiceAvailable: Boolean,
    rotationCycle: Long = RotationScheduler.currentCycleIndex(),
    rotationRemainingLabel: String = RotationScheduler.formatRemainingRotationAr(
        RotationScheduler.remainingUntilNextRotationMs()
    ),
    onSpeak: (String, Boolean) -> Unit,
    onRecordWin: (earnedXp: Long, unitId: String?) -> Unit,
    modifier: Modifier = Modifier
) {
    var activeMode by remember { mutableStateOf(GameMode.HUB) }

    when (activeMode) {
        GameMode.HUB -> {
            Box(
                modifier = modifier.fillMaxSize(),
                contentAlignment = Alignment.TopCenter
            ) {
                LazyColumn(
                    modifier = Modifier
                        .widthIn(max = 700.dp)
                        .fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    item {
                        Card(
                            shape = RoundedCornerShape(26.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(14.dp)
                            ) {
                                Image(
                                    painter = painterResource(id = R.drawable.img_lesson_cafe),
                                    contentDescription = "مخبز ومقهى فرنسي",
                                    modifier = Modifier
                                        .size(88.dp)
                                        .clip(RoundedCornerShape(18.dp)),
                                    contentScale = ContentScale.Crop
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "ساحة الألعاب والتحدي",
                                        style = MaterialTheme.typography.headlineMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "تدرّب باللعب واجمع نقاط XP إضافية كل يوم!",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Autorenew,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Text(
                                            text = "تتجدد الكلمات كل 30 ساعة • باقي $rotationRemainingLabel",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                }
                            }
                        }
                    }

                    item {
                        GameModeCard(
                            titleAr = "سباق المفردات المؤقت",
                            titleFr = "Course des Mots • 10s",
                            description = "تظهر الكلمة الفرنسية وعليك اختيار الصورة والمعنى المقابل خلال 10 ثوانٍ!",
                            rewardLabel = "+64 XP",
                            icon = Icons.Default.Timer,
                            accentColor = Color(0xFF7C3AED),
                            testTag = "play_timed_vocab_button",
                            onClick = { activeMode = GameMode.TIMED_VOCAB }
                        )
                    }

                    item {
                        GameModeCard(
                            titleAr = "تحدي الاختيار السريع",
                            titleFr = "Quiz Express",
                            description = "اختبر ذاكرتك في 6 أسئلة ممتعة مع مضاعف النقاط عند الإجابات المتتالية.",
                            rewardLabel = "+30 XP",
                            icon = Icons.Default.Bolt,
                            accentColor = CobaltPrimary,
                            testTag = "play_quick_quiz_button",
                            onClick = { activeMode = GameMode.QUICK_QUIZ }
                        )
                    }

                    item {
                        GameModeCard(
                            titleAr = "مطابقة الأزواج",
                            titleFr = "Paires Magiques",
                            description = "صل كل كلمة فرنسية بمعناها العربي الصحيح في 3 جولات سريعة.",
                            rewardLabel = "+35 XP",
                            icon = Icons.Default.Extension,
                            accentColor = RougeCoral,
                            testTag = "play_match_pairs_button",
                            onClick = { activeMode = GameMode.MATCH_PAIRS }
                        )
                    }

                    item {
                        GameModeCard(
                            titleAr = "تحدي السماع والنطق",
                            titleFr = "Écoute & Trouve",
                            description = "استمع للجملة الفرنسية واختر المعنى الصحيح لتقوية أذنك الموسيقية للفرنسية.",
                            rewardLabel = "+30 XP",
                            icon = Icons.Default.Hearing,
                            accentColor = Color(0xFF0D9488),
                            testTag = "play_listening_button",
                            onClick = { activeMode = GameMode.LISTENING }
                        )
                    }
                }
            }
        }

        GameMode.TIMED_VOCAB -> {
            TimedVocabGameScreen(
                rotationCycle = rotationCycle,
                onSpeak = onSpeak,
                onComplete = { xp -> onRecordWin(xp, null) },
                onBack = { activeMode = GameMode.HUB }
            )
        }

        GameMode.QUICK_QUIZ -> {
            QuizSessionScreen(
                unitId = null,
                isListeningMode = false,
                frenchVoiceAvailable = frenchVoiceAvailable,
                rotationCycle = rotationCycle,
                onSpeak = onSpeak,
                onComplete = { xp -> onRecordWin(xp, null) },
                onBack = { activeMode = GameMode.HUB }
            )
        }

        GameMode.LISTENING -> {
            QuizSessionScreen(
                unitId = null,
                isListeningMode = true,
                frenchVoiceAvailable = frenchVoiceAvailable,
                rotationCycle = rotationCycle,
                onSpeak = onSpeak,
                onComplete = { xp -> onRecordWin(xp, null) },
                onBack = { activeMode = GameMode.HUB }
            )
        }

        GameMode.MATCH_PAIRS -> {
            MatchPairsGameScreen(
                rotationCycle = rotationCycle,
                onSpeak = onSpeak,
                onComplete = { xp -> onRecordWin(xp, null) },
                onBack = { activeMode = GameMode.HUB }
            )
        }
    }
}

@Composable
private fun GameModeCard(
    titleAr: String,
    titleFr: String,
    description: String,
    rewardLabel: String,
    icon: ImageVector,
    accentColor: Color,
    testTag: String,
    onClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag(testTag)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
                    .background(accentColor.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = accentColor,
                    modifier = Modifier.size(28.dp)
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = titleAr,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Surface(
                        color = CroissantGold.copy(alpha = 0.2f),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(
                            text = rewardLabel,
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = Color(0xFF92400E),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
                FrenchLtrText(
                    text = titleFr,
                    style = MaterialTheme.typography.labelLarge,
                    color = accentColor
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

private data class QuizRound(
    val promptWord: VocabWord,
    val options: List<VocabWord>,
    val askFrenchToArabic: Boolean
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizSessionScreen(
    unitId: String?,
    isListeningMode: Boolean,
    frenchVoiceAvailable: Boolean,
    rotationCycle: Long = RotationScheduler.currentCycleIndex(),
    onSpeak: (String, Boolean) -> Unit,
    onComplete: (Long) -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)

    var sessionSeed by remember(unitId, isListeningMode, rotationCycle) { mutableIntStateOf(0) }
    val rounds = remember(unitId, isListeningMode, sessionSeed, rotationCycle) {
        val activeWords = FrenchCurriculum.getActiveWords(rotationCycle)
        val pool = if (unitId != null) {
            FrenchCurriculum.getUnitById(unitId, rotationCycle).words
        } else {
            activeWords
        }
        val selected = pool.shuffled().take(6)
        selected.mapIndexed { idx, target ->
            val distractors = activeWords
                .filter { it.id != target.id }
                .shuffled()
                .take(3)
            QuizRound(
                promptWord = target,
                options = (distractors + target).shuffled(),
                askFrenchToArabic = if (isListeningMode) true else idx % 2 == 0
            )
        }
    }

    var currentIdx by remember(sessionSeed) { mutableIntStateOf(0) }
    var selectedOptionId by remember(sessionSeed, currentIdx) { mutableStateOf<String?>(null) }
    var score by remember(sessionSeed) { mutableIntStateOf(0) }
    var combo by remember(sessionSeed) { mutableIntStateOf(0) }
    var finished by remember(sessionSeed) { mutableStateOf(false) }

    val currentRound = rounds.getOrNull(currentIdx)

    LaunchedEffect(currentIdx, finished, isListeningMode, sessionSeed) {
        if (isListeningMode && !finished && currentRound != null) {
            onSpeak(currentRound.promptWord.french, false)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = when {
                            isListeningMode -> "تحدي السماع"
                            unitId != null -> "اختبار: ${FrenchCurriculum.getUnitById(unitId).titleAr}"
                            else -> "تحدي الاختيار السريع"
                        },
                        style = MaterialTheme.typography.titleLarge
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("quiz_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "رجوع"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            if (finished || currentRound == null) {
                val earnedXp = (score * 5L + 5L).coerceAtLeast(10L)
                LaunchedEffect(finished) {
                    if (finished) onComplete(earnedXp)
                }
                GameCelebrationView(
                    title = if (score >= 4) "نتيجة مذهلة! 🌟" else "أحسنت المحاولة! 💪",
                    subtitle = "أجبت بشكل صحيح على $score من ${rounds.size} أسئلة",
                    earnedXp = earnedXp,
                    onPlayAgain = {
                        sessionSeed += 1
                    },
                    onBack = onBack
                )
            } else {
                Column(
                    modifier = Modifier
                        .widthIn(max = 600.dp)
                        .fillMaxSize()
                        .padding(horizontal = 20.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "السؤال ${currentIdx + 1} من ${rounds.size}",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            if (combo >= 2) {
                                Surface(
                                    color = CroissantGold.copy(alpha = 0.2f),
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Text(
                                        text = "🔥 سلسلة $combo",
                                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                        color = Color(0xFF92400E),
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                            }
                        }
                        LinearProgressIndicator(
                            progress = { (currentIdx + 1).toFloat() / rounds.size.toFloat() },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(4.dp)),
                            color = MaterialTheme.colorScheme.primary,
                            trackColor = MaterialTheme.colorScheme.surfaceVariant,
                            strokeCap = StrokeCap.Round
                        )
                    }

                    // Question Prompt Card
                    Card(
                        shape = RoundedCornerShape(26.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(22.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(
                                text = when {
                                    isListeningMode -> "استمع واختر المعنى الصحيح:"
                                    currentRound.askFrenchToArabic -> "ما معنى هذه العبارة الفرنسية؟"
                                    else -> "كيف نقول هذا بالفرنسية؟"
                                },
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center
                            )

                            if (isListeningMode) {
                                SpeakControlsRow(
                                    onSpeakNormal = { onSpeak(currentRound.promptWord.french, false) },
                                    onSpeakSlow = { onSpeak(currentRound.promptWord.french, true) }
                                )
                                if (!frenchVoiceAvailable || selectedOptionId != null) {
                                    Surface(
                                        color = MaterialTheme.colorScheme.surfaceVariant,
                                        shape = RoundedCornerShape(12.dp)
                                    ) {
                                        Text(
                                            text = "النطق: ${currentRound.promptWord.arabicPhonetic}",
                                            style = MaterialTheme.typography.titleMedium,
                                            color = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                        )
                                    }
                                }
                            } else if (currentRound.askFrenchToArabic) {
                                FrenchLtrText(
                                    text = currentRound.promptWord.french,
                                    style = MaterialTheme.typography.headlineLarge.copy(
                                        fontFamily = PlayfairDisplayFontFamily,
                                        fontWeight = FontWeight.Bold
                                    ),
                                    color = MaterialTheme.colorScheme.primary,
                                    textAlign = TextAlign.Center
                                )
                                SpeakControlsRow(
                                    onSpeakNormal = { onSpeak(currentRound.promptWord.french, false) },
                                    onSpeakSlow = { onSpeak(currentRound.promptWord.french, true) },
                                    compact = true
                                )
                            } else {
                                Text(
                                    text = currentRound.promptWord.arabicMeaning,
                                    style = MaterialTheme.typography.headlineLarge,
                                    color = MaterialTheme.colorScheme.primary,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }

                    // Answer Options
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        currentRound.options.forEachIndexed { index, option ->
                            val isSelected = selectedOptionId == option.id
                            val isCorrect = option.id == currentRound.promptWord.id
                            val revealed = selectedOptionId != null

                            val containerColor = when {
                                revealed && isCorrect -> EmeraldSuccess.copy(alpha = 0.16f)
                                revealed && isSelected && !isCorrect -> RougeCoral.copy(alpha = 0.16f)
                                else -> MaterialTheme.colorScheme.surface
                            }
                            val borderColor = when {
                                revealed && isCorrect -> EmeraldSuccess
                                revealed && isSelected && !isCorrect -> RougeCoral
                                else -> MaterialTheme.colorScheme.outline
                            }

                            Surface(
                                shape = RoundedCornerShape(18.dp),
                                color = containerColor,
                                border = BorderStroke(if (revealed && (isCorrect || isSelected)) 2.dp else 1.dp, borderColor),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .minimumInteractiveComponentSize()
                                    .clip(RoundedCornerShape(18.dp))
                                    .clickable(enabled = !revealed) {
                                        selectedOptionId = option.id
                                        if (isCorrect) {
                                            score += 1
                                            combo += 1
                                        } else {
                                            combo = 0
                                        }
                                        if (!currentRound.askFrenchToArabic) {
                                            onSpeak(currentRound.promptWord.french, false)
                                        }
                                    }
                                    .testTag("quiz_option_$index")
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 16.dp, vertical = 14.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    if (currentRound.askFrenchToArabic) {
                                        Text(
                                            text = option.arabicMeaning,
                                            style = MaterialTheme.typography.titleMedium,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    } else {
                                        FrenchLtrText(
                                            text = option.french,
                                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }

                                    if (revealed && isCorrect) {
                                        Icon(
                                            imageVector = Icons.Default.CheckCircle,
                                            contentDescription = "إجابة صحيحة",
                                            tint = EmeraldSuccess
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Next Button
                    Button(
                        onClick = {
                            if (currentIdx + 1 < rounds.size) {
                                currentIdx += 1
                                selectedOptionId = null
                            } else {
                                finished = true
                            }
                        },
                        enabled = selectedOptionId != null,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                            .minimumInteractiveComponentSize()
                            .testTag("quiz_next_button")
                    ) {
                        Text(if (currentIdx + 1 < rounds.size) "السؤال التالي" else "عرض النتيجة")
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MatchPairsGameScreen(
    rotationCycle: Long = RotationScheduler.currentCycleIndex(),
    onSpeak: (String, Boolean) -> Unit,
    onComplete: (Long) -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)

    var roundIndex by remember(rotationCycle) { mutableIntStateOf(0) }
    var mistakes by remember(rotationCycle) { mutableIntStateOf(0) }
    var gameFinished by remember(rotationCycle) { mutableStateOf(false) }

    val totalRounds = 3
    val roundWords = remember(roundIndex, rotationCycle) {
        FrenchCurriculum.getActiveWords(rotationCycle).shuffled().take(4)
    }
    val leftFrench = remember(roundWords) { roundWords.shuffled() }
    val rightArabic = remember(roundWords) { roundWords.shuffled() }

    var selectedFrenchId by remember(roundIndex) { mutableStateOf<String?>(null) }
    var selectedArabicId by remember(roundIndex) { mutableStateOf<String?>(null) }
    var matchedIds by remember(roundIndex) { mutableStateOf<Set<String>>(emptySet()) }
    var wrongFlash by remember { mutableStateOf(false) }

    LaunchedEffect(selectedFrenchId, selectedArabicId) {
        val f = selectedFrenchId
        val a = selectedArabicId
        if (f != null && a != null) {
            if (f == a) {
                matchedIds = matchedIds + f
                selectedFrenchId = null
                selectedArabicId = null
                if (matchedIds.size == roundWords.size) {
                    delay(350)
                    if (roundIndex + 1 < totalRounds) {
                        roundIndex += 1
                    } else {
                        gameFinished = true
                    }
                }
            } else {
                mistakes += 1
                wrongFlash = true
                delay(450)
                wrongFlash = false
                selectedFrenchId = null
                selectedArabicId = null
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("لعبة مطابقة الأزواج", style = MaterialTheme.typography.titleLarge) },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("match_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "رجوع"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            if (gameFinished) {
                val earnedXp = (35L - mistakes * 3L).coerceAtLeast(15L)
                LaunchedEffect(gameFinished) {
                    onComplete(earnedXp)
                }
                GameCelebrationView(
                    title = "ذاكرة حديدية! 🧠✨",
                    subtitle = "أتممت جميع الجولات بنجاح (أخطاء: $mistakes)",
                    earnedXp = earnedXp,
                    onPlayAgain = {
                        mistakes = 0
                        roundIndex = 0
                        gameFinished = false
                    },
                    onBack = onBack
                )
            } else {
                Column(
                    modifier = Modifier
                        .widthIn(max = 620.dp)
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "الجولة ${roundIndex + 1} من $totalRounds",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "اختر الكلمة الفرنسية ثم معناها بالعربية",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    LinearProgressIndicator(
                        progress = { (roundIndex + 1).toFloat() / totalRounds.toFloat() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(4.dp)),
                        color = RougeCoral,
                        trackColor = MaterialTheme.colorScheme.surfaceVariant,
                        strokeCap = StrokeCap.Round
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            leftFrench.forEachIndexed { idx, word ->
                                val isMatched = word.id in matchedIds
                                val isSelected = selectedFrenchId == word.id
                                val bg = when {
                                    isMatched -> EmeraldSuccess.copy(alpha = 0.14f)
                                    isSelected && wrongFlash -> RougeCoral.copy(alpha = 0.2f)
                                    isSelected -> MaterialTheme.colorScheme.primaryContainer
                                    else -> MaterialTheme.colorScheme.surface
                                }
                                val border = when {
                                    isMatched -> EmeraldSuccess
                                    isSelected && wrongFlash -> RougeCoral
                                    isSelected -> MaterialTheme.colorScheme.primary
                                    else -> MaterialTheme.colorScheme.outline
                                }
                                Surface(
                                    shape = RoundedCornerShape(18.dp),
                                    color = bg,
                                    border = BorderStroke(if (isSelected || isMatched) 2.dp else 1.dp, border),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(84.dp)
                                        .clip(RoundedCornerShape(18.dp))
                                        .clickable(enabled = !isMatched) {
                                            selectedFrenchId = word.id
                                            onSpeak(word.french, false)
                                        }
                                        .testTag("match_fr_$idx")
                                ) {
                                    Box(
                                        contentAlignment = Alignment.Center,
                                        modifier = Modifier.padding(10.dp)
                                    ) {
                                        FrenchLtrText(
                                            text = word.french,
                                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                            color = if (isMatched) EmeraldSuccess else MaterialTheme.colorScheme.onSurface,
                                            textAlign = TextAlign.Center
                                        )
                                    }
                                }
                            }
                        }

                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            rightArabic.forEachIndexed { idx, word ->
                                val isMatched = word.id in matchedIds
                                val isSelected = selectedArabicId == word.id
                                val bg = when {
                                    isMatched -> EmeraldSuccess.copy(alpha = 0.14f)
                                    isSelected && wrongFlash -> RougeCoral.copy(alpha = 0.2f)
                                    isSelected -> MaterialTheme.colorScheme.primaryContainer
                                    else -> MaterialTheme.colorScheme.surface
                                }
                                val border = when {
                                    isMatched -> EmeraldSuccess
                                    isSelected && wrongFlash -> RougeCoral
                                    isSelected -> MaterialTheme.colorScheme.primary
                                    else -> MaterialTheme.colorScheme.outline
                                }
                                Surface(
                                    shape = RoundedCornerShape(18.dp),
                                    color = bg,
                                    border = BorderStroke(if (isSelected || isMatched) 2.dp else 1.dp, border),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(84.dp)
                                        .clip(RoundedCornerShape(18.dp))
                                        .clickable(enabled = !isMatched) {
                                            selectedArabicId = word.id
                                        }
                                        .testTag("match_ar_$idx")
                                ) {
                                    Box(
                                        contentAlignment = Alignment.Center,
                                        modifier = Modifier.padding(10.dp)
                                    ) {
                                        Text(
                                            text = word.arabicMeaning,
                                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                                            color = if (isMatched) EmeraldSuccess else MaterialTheme.colorScheme.onSurface,
                                            textAlign = TextAlign.Center
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun GameCelebrationView(
    title: String,
    subtitle: String,
    earnedXp: Long,
    onPlayAgain: () -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .widthIn(max = 520.dp)
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_trophy_owl),
            contentDescription = "كأس التحدي",
            modifier = Modifier
                .size(165.dp)
                .clip(RoundedCornerShape(28.dp)),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.height(18.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(14.dp))
        Surface(
            color = CroissantGold.copy(alpha = 0.22f),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text(
                text = "+$earnedXp XP تمت إضافتها لرصيدك!",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = Color(0xFF92400E),
                modifier = Modifier.padding(horizontal = 18.dp, vertical = 10.dp)
            )
        }
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = onPlayAgain,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
                .minimumInteractiveComponentSize()
                .testTag("play_again_button")
        ) {
            Text("العب جولة جديدة")
        }
        Spacer(modifier = Modifier.height(10.dp))
        OutlinedButton(
            onClick = onBack,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .minimumInteractiveComponentSize()
        ) {
            Text("العودة")
        }
    }
}
