package com.example.ui.screens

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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.curriculum.FrenchCurriculum
import com.example.data.curriculum.RotationScheduler
import com.example.data.model.CustomWord
import com.example.data.model.UiState
import com.example.data.model.UserProgress
import com.example.data.model.VocabWord
import com.example.ui.components.FrenchLtrText
import com.example.ui.theme.EmeraldSuccess

enum class NotebookFilter(val label: String) {
    ALL("الدورة الحالية"),
    MASTERED("المتقنة"),
    FAVORITES("المفضلة"),
    CUSTOM("كلماتي الخاصة")
}

@Composable
fun NotebookScreen(
    progress: UserProgress,
    rotationCycle: Long = RotationScheduler.currentCycleIndex(),
    rotationRemainingLabel: String = RotationScheduler.formatRemainingRotationAr(
        RotationScheduler.remainingUntilNextRotationMs()
    ),
    customWordsState: UiState<List<CustomWord>>,
    onSpeak: (String, Boolean) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onAddCustomWord: (french: String, arabic: String, phonetic: String?, note: String?) -> Unit,
    onToggleCustomMastered: (CustomWord) -> Unit,
    onDeleteCustomWord: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf(NotebookFilter.ALL) }
    var showAddDialog by remember { mutableStateOf(false) }

    val customWords = (customWordsState as? UiState.Success)?.data ?: emptyList()

    val filteredCurriculumWords = remember(searchQuery, selectedFilter, progress, rotationCycle) {
        if (selectedFilter == NotebookFilter.CUSTOM) {
            emptyList()
        } else {
            val q = searchQuery.trim()
            val sourcePool = if (selectedFilter == NotebookFilter.ALL && q.isEmpty()) {
                FrenchCurriculum.getActiveWords(rotationCycle)
            } else {
                FrenchCurriculum.allWords
            }
            sourcePool.filter { w ->
                val matchesFilter = when (selectedFilter) {
                    NotebookFilter.ALL -> true
                    NotebookFilter.MASTERED -> w.id in progress.masteredWords
                    NotebookFilter.FAVORITES -> w.id in progress.favoriteWords
                    NotebookFilter.CUSTOM -> false
                }
                val matchesQuery = q.isEmpty() ||
                    w.french.contains(q, ignoreCase = true) ||
                    w.arabicMeaning.contains(q, ignoreCase = true) ||
                    w.arabicPhonetic.contains(q, ignoreCase = true)
                matchesFilter && matchesQuery
            }
        }
    }

    val filteredCustomWords = remember(searchQuery, selectedFilter, customWords) {
        if (selectedFilter != NotebookFilter.ALL && selectedFilter != NotebookFilter.CUSTOM) {
            emptyList()
        } else {
            val q = searchQuery.trim()
            customWords.filter { cw ->
                q.isEmpty() ||
                    cw.french.contains(q, ignoreCase = true) ||
                    cw.arabic.contains(q, ignoreCase = true)
            }
        }
    }

    Scaffold(
        modifier = modifier,
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { showAddDialog = true },
                icon = { Icon(Icons.Default.Add, contentDescription = null) },
                text = { Text("أضف كلمة") },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.testTag("add_custom_word_fab")
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 700.dp)
                    .fillMaxSize()
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "دفتري والقاموس المصغّر",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )

                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        placeholder = { Text("ابحث بالعربية أو الفرنسية...") },
                        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("notebook_search_input")
                    )

                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(NotebookFilter.entries) { filter ->
                            FilterChip(
                                selected = selectedFilter == filter,
                                onClick = { selectedFilter = filter },
                                label = { Text(filter.label) },
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("filter_${filter.name.lowercase()}")
                            )
                        }
                    }
                }

                if (filteredCustomWords.isEmpty() && filteredCurriculumWords.isEmpty()) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.MenuBook,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.6f),
                            modifier = Modifier.size(64.dp)
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = if (selectedFilter == NotebookFilter.CUSTOM) {
                                "دفترك الخاص فارغ حالياً"
                            } else {
                                "لا توجد كلمات مطابقة"
                            },
                            style = MaterialTheme.typography.titleLarge,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "اضغط على زر «أضف كلمة» لتسجيل كلماتك وملاحظاتك الفرنسية الخاصة.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                } else {
                    LazyColumn(
                        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 88.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        if (filteredCustomWords.isNotEmpty()) {
                            item {
                                Text(
                                    text = "كلماتي الخاصة (${filteredCustomWords.size})",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.padding(top = 4.dp)
                                )
                            }
                            items(filteredCustomWords, key = { "custom_${it.id}" }) { cw ->
                                CustomWordCard(
                                    word = cw,
                                    onSpeak = { onSpeak(cw.french, false) },
                                    onToggleMastered = { onToggleCustomMastered(cw) },
                                    onDelete = { onDeleteCustomWord(cw.id) }
                                )
                            }
                        }

                        if (filteredCurriculumWords.isNotEmpty()) {
                            item {
                                val headerTitle = if (selectedFilter == NotebookFilter.ALL && searchQuery.isBlank()) {
                                    "كلمات الدورة الحالية (${filteredCurriculumWords.size}) • تتجدد خلال $rotationRemainingLabel"
                                } else {
                                    "مفردات المنهج (${filteredCurriculumWords.size})"
                                }
                                Text(
                                    text = headerTitle,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(top = 6.dp)
                                )
                            }
                            items(filteredCurriculumWords, key = { it.id }) { word ->
                                CurriculumWordRow(
                                    word = word,
                                    isMastered = word.id in progress.masteredWords,
                                    isFavorite = word.id in progress.favoriteWords,
                                    onSpeak = { onSpeak(word.french, false) },
                                    onToggleFavorite = { onToggleFavorite(word.id) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    if (showAddDialog) {
        AddCustomWordDialog(
            onDismiss = { showAddDialog = false },
            onConfirm = { fr, ar, ph, note ->
                onAddCustomWord(fr, ar, ph, note)
                showAddDialog = false
            }
        )
    }
}

@Composable
private fun CustomWordCard(
    word: CustomWord,
    onSpeak: () -> Unit,
    onToggleMastered: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            IconButton(
                onClick = onSpeak,
                modifier = Modifier.minimumInteractiveComponentSize()
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                    contentDescription = "استمع",
                    tint = MaterialTheme.colorScheme.primary
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                FrenchLtrText(
                    text = word.french,
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = word.arabic,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                if (!word.phonetic.isNullOrBlank()) {
                    Text(
                        text = "النطق: ${word.phonetic}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                if (!word.note.isNullOrBlank()) {
                    Text(
                        text = word.note,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            IconButton(
                onClick = onToggleMastered,
                modifier = Modifier.minimumInteractiveComponentSize()
            ) {
                Icon(
                    imageVector = if (word.mastered) Icons.Default.CheckCircle else Icons.Outlined.CheckCircle,
                    contentDescription = if (word.mastered) "متقنة" else "تحديد كمتقنة",
                    tint = if (word.mastered) EmeraldSuccess else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            IconButton(
                onClick = onDelete,
                modifier = Modifier.minimumInteractiveComponentSize()
            ) {
                Icon(
                    imageVector = Icons.Default.DeleteOutline,
                    contentDescription = "حذف الكلمة",
                    tint = MaterialTheme.colorScheme.secondary
                )
            }
        }
    }
}

@Composable
private fun CurriculumWordRow(
    word: VocabWord,
    isMastered: Boolean,
    isFavorite: Boolean,
    onSpeak: () -> Unit,
    onToggleFavorite: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            IconButton(
                onClick = onSpeak,
                modifier = Modifier.minimumInteractiveComponentSize()
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                    contentDescription = "استمع للنطق",
                    tint = MaterialTheme.colorScheme.primary
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    FrenchLtrText(
                        text = word.french,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (isMastered) {
                        Surface(
                            color = EmeraldSuccess.copy(alpha = 0.15f),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = "متقنة",
                                style = MaterialTheme.typography.labelSmall,
                                color = EmeraldSuccess,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
                Text(
                    text = "${word.arabicMeaning}  •  ${word.arabicPhonetic}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            IconButton(
                onClick = onToggleFavorite,
                modifier = Modifier.minimumInteractiveComponentSize()
            ) {
                Icon(
                    imageVector = if (isFavorite) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                    contentDescription = if (isFavorite) "إزالة من المفضلة" else "إضافة للمفضلة",
                    tint = if (isFavorite) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun AddCustomWordDialog(
    onDismiss: () -> Unit,
    onConfirm: (french: String, arabic: String, phonetic: String?, note: String?) -> Unit
) {
    var french by remember { mutableStateOf("") }
    var arabic by remember { mutableStateOf("") }
    var phonetic by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("أضف كلمة فرنسية جديدة", style = MaterialTheme.typography.titleLarge) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = french,
                    onValueChange = { if (it.length <= 120) french = it },
                    label = { Text("الكلمة أو الجملة بالفرنسية *") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("custom_word_french_input")
                )
                OutlinedTextField(
                    value = arabic,
                    onValueChange = { if (it.length <= 120) arabic = it },
                    label = { Text("المعنى بالعربية *") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("custom_word_arabic_input")
                )
                OutlinedTextField(
                    value = phonetic,
                    onValueChange = { if (it.length <= 120) phonetic = it },
                    label = { Text("طريقة النطق (اختياري)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = note,
                    onValueChange = { if (it.length <= 250) note = it },
                    label = { Text("ملاحظة أو مثال (اختياري)") },
                    maxLines = 2,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = { onConfirm(french, arabic, phonetic, note) },
                enabled = french.isNotBlank() && arabic.isNotBlank(),
                modifier = Modifier.testTag("save_custom_word_button")
            ) {
                Text("حفظ")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("إلغاء")
            }
        }
    )
}
