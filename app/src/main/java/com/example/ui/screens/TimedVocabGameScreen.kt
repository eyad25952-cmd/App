package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalIconButton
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
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.curriculum.FrenchContentLibrary
import com.example.data.curriculum.RotationScheduler
import com.example.ui.components.FrenchLtrText
import com.example.ui.theme.CroissantGold
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.PlayfairDisplayFontFamily
import com.example.ui.theme.RougeCoral
import kotlinx.coroutines.delay

private data class VisualOption(
    val french: String,
    val arabic: String,
    val emoji: String
)

private data class TimedRound(
    val target: VisualOption,
    val choices: List<VisualOption>
)

private const val ROUND_TIME_MS = 10_000L
private const val TOTAL_TIMED_ROUNDS = 8

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimedVocabGameScreen(
    rotationCycle: Long = RotationScheduler.currentCycleIndex(),
    onSpeak: (String, Boolean) -> Unit,
    onComplete: (Long) -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)

    var gameSeed by remember(rotationCycle) { mutableIntStateOf(0) }
    val rounds = remember(gameSeed, rotationCycle) {
        val pool = FrenchContentLibrary.getVisualVocabCards(rotationCycle).map { (fr, ar, em) ->
            VisualOption(fr, ar, em)
        }
        pool.shuffled().take(TOTAL_TIMED_ROUNDS).map { target ->
            val distractors = pool.filter { it.french != target.french }.shuffled().take(3)
            TimedRound(
                target = target,
                choices = (distractors + target).shuffled()
            )
        }
    }

    var currentIndex by remember(gameSeed) { mutableIntStateOf(0) }
    var remainingMs by remember(gameSeed, currentIndex) { mutableLongStateOf(ROUND_TIME_MS) }
    var selectedFrench by remember(gameSeed, currentIndex) { mutableStateOf<String?>(null) }
    var timedOut by remember(gameSeed, currentIndex) { mutableStateOf(false) }
    var totalScore by remember(gameSeed) { mutableIntStateOf(0) }
    var earnedXp by remember(gameSeed) { mutableLongStateOf(0L) }
    var combo by remember(gameSeed) { mutableIntStateOf(0) }
    var finished by remember(gameSeed) { mutableStateOf(false) }
    var reportedWin by remember(gameSeed) { mutableStateOf(false) }

    val activeRound = rounds.getOrNull(currentIndex)
    val isLocked = selectedFrench != null || timedOut

    // Speak each new French word automatically
    LaunchedEffect(gameSeed, currentIndex, finished) {
        if (!finished && activeRound != null) {
            onSpeak(activeRound.target.french, false)
        }
    }

    // Countdown timer loop
    LaunchedEffect(gameSeed, currentIndex, isLocked, finished) {
        if (!finished && !isLocked) {
            while (remainingMs > 0L) {
                delay(100L)
                remainingMs = (remainingMs - 100L).coerceAtLeast(0L)
            }
            timedOut = true
            combo = 0
        }
    }

    // Auto-advance briefly after selection or timeout
    LaunchedEffect(isLocked, finished) {
        if (isLocked && !finished) {
            delay(950L)
            if (currentIndex + 1 < rounds.size) {
                currentIndex += 1
            } else {
                finished = true
            }
        }
    }

    LaunchedEffect(finished) {
        if (finished && !reportedWin) {
            reportedWin = true
            onComplete(earnedXp.coerceAtLeast(10L))
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("سباق المفردات المؤقت ⏱️", style = MaterialTheme.typography.titleLarge) },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("timed_game_back_button")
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
            if (finished || activeRound == null) {
                TimedGameCelebration(
                    score = totalScore,
                    total = rounds.size,
                    earnedXp = earnedXp.coerceAtLeast(10L),
                    onPlayAgain = { gameSeed += 1 },
                    onBack = onBack
                )
            } else {
                val timeFraction = (remainingMs.toFloat() / ROUND_TIME_MS.toFloat()).coerceIn(0f, 1f)
                val timerColor = when {
                    timeFraction > 0.5f -> EmeraldSuccess
                    timeFraction > 0.25f -> CroissantGold
                    else -> RougeCoral
                }
                val secondsLeft = ((remainingMs + 999L) / 1000L).coerceAtLeast(0L)

                Column(
                    modifier = Modifier
                        .widthIn(max = 600.dp)
                        .fillMaxSize()
                        .padding(horizontal = 20.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    // Header: Round + Timer Bar
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "الجولة ${currentIndex + 1} من ${rounds.size}  •  النتيجة: $totalScore",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Surface(
                                color = timerColor.copy(alpha = 0.16f),
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Timer,
                                        contentDescription = "الوقت المتبقي",
                                        tint = timerColor,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(
                                        text = "${secondsLeft}ث",
                                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                        color = timerColor
                                    )
                                }
                            }
                        }

                        LinearProgressIndicator(
                            progress = { timeFraction },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(10.dp)
                                .clip(RoundedCornerShape(5.dp)),
                            color = timerColor,
                            trackColor = MaterialTheme.colorScheme.surfaceVariant,
                            strokeCap = StrokeCap.Round
                        )
                    }

                    // French Word Prompt Card
                    Card(
                        shape = RoundedCornerShape(26.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = if (timedOut) "انتهى الوقت! الإجابة الصحيحة موضحة بالأسفل"
                                else "اختر الصورة والمعنى المقابل قبل انتهاء الوقت:",
                                style = MaterialTheme.typography.bodyLarge,
                                color = if (timedOut) RougeCoral else MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center
                            )
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                FrenchLtrText(
                                    text = activeRound.target.french,
                                    style = MaterialTheme.typography.headlineLarge.copy(
                                        fontFamily = PlayfairDisplayFontFamily,
                                        fontWeight = FontWeight.Bold
                                    ),
                                    color = MaterialTheme.colorScheme.primary,
                                    textAlign = TextAlign.Center
                                )
                                FilledTonalIconButton(
                                    onClick = { onSpeak(activeRound.target.french, false) },
                                    modifier = Modifier.minimumInteractiveComponentSize()
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                        contentDescription = "استمع للكلمة"
                                    )
                                }
                            }
                            if (combo >= 2) {
                                Surface(
                                    color = CroissantGold.copy(alpha = 0.2f),
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Text(
                                        text = "🔥 سرعة رائعة! سلسلة $combo",
                                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                        color = Color(0xFF92400E),
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                            }
                        }
                    }

                    // 2x2 Visual + Meaning Choice Cards
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        activeRound.choices.chunked(2).forEachIndexed { rowIdx, rowItems ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                rowItems.forEachIndexed { colIdx, option ->
                                    val isCorrect = option.french == activeRound.target.french
                                    val isSelected = selectedFrench == option.french
                                    val bg = when {
                                        isLocked && isCorrect -> EmeraldSuccess.copy(alpha = 0.16f)
                                        isLocked && isSelected && !isCorrect -> RougeCoral.copy(alpha = 0.18f)
                                        else -> MaterialTheme.colorScheme.surface
                                    }
                                    val border = when {
                                        isLocked && isCorrect -> EmeraldSuccess
                                        isLocked && isSelected && !isCorrect -> RougeCoral
                                        else -> MaterialTheme.colorScheme.outline
                                    }
                                    Surface(
                                        shape = RoundedCornerShape(22.dp),
                                        color = bg,
                                        border = BorderStroke(if (isLocked && (isCorrect || isSelected)) 2.5.dp else 1.dp, border),
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(132.dp)
                                            .clip(RoundedCornerShape(22.dp))
                                            .clickable(enabled = !isLocked) {
                                                selectedFrench = option.french
                                                if (isCorrect) {
                                                    totalScore += 1
                                                    combo += 1
                                                    val speedBonus = if (remainingMs >= 6000L) 3L else 0L
                                                    earnedXp += 5L + speedBonus
                                                } else {
                                                    combo = 0
                                                }
                                            }
                                            .testTag("timed_choice_${rowIdx}_$colIdx")
                                    ) {
                                        Column(
                                            modifier = Modifier
                                                .fillMaxSize()
                                                .padding(12.dp),
                                            horizontalAlignment = Alignment.CenterHorizontally,
                                            verticalArrangement = Arrangement.Center
                                        ) {
                                            Text(
                                                text = option.emoji,
                                                fontSize = 40.sp
                                            )
                                            Spacer(modifier = Modifier.height(8.dp))
                                            Text(
                                                text = option.arabic,
                                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                                color = MaterialTheme.colorScheme.onSurface,
                                                textAlign = TextAlign.Center
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }
    }
}

@Composable
private fun TimedGameCelebration(
    score: Int,
    total: Int,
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
            text = if (score >= 6) "سرعة بديهة مذهلة! ⚡" else "تحدٍّ ممتع! 👏",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "أصبت في $score من أصل $total كلمات ضمن الوقت المحدد",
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
                .testTag("timed_play_again_button")
        ) {
            Text("العب سباقاً جديداً")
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
