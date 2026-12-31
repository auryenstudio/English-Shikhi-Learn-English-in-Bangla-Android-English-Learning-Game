package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.curriculum.ReferenceCatalog
import com.example.data.curriculum.VocabDatabase
import com.example.data.local.NoteEntity
import com.example.data.local.SavedWordEntity
import com.example.data.model.GrammarRule
import com.example.data.model.VocabItem
import com.example.ui.MainUiState
import com.example.ui.components.AudioPlayRow
import com.example.ui.components.EmptyStateCard
import com.example.ui.theme.AmberDark
import com.example.ui.theme.AmberSoft
import com.example.ui.theme.AmberStreak
import com.example.ui.theme.BrandPurpleDark
import com.example.ui.theme.CoralHeart
import com.example.ui.theme.CoralSoft
import com.example.ui.theme.EmeraldBright
import com.example.ui.theme.EmeraldDark
import com.example.ui.theme.EmeraldSoft
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.SkyAccent
import com.example.ui.theme.SubtleViolet
import com.example.ui.theme.SubtleVioletSoft

private const val DICT_PAGE_SIZE = 60

@Composable
fun VocabularyScreen(
    state: MainUiState,
    allVocabWords: List<VocabItem> = ReferenceCatalog.dictionaryWords,
    onPlayAudio: (String, Boolean) -> Unit,
    onToggleSaveWord: (VocabItem) -> Unit,
    onReviewWord: (SavedWordEntity, Int) -> Unit,
    onSaveNote: (Long, String, String) -> Unit,
    onDeleteNote: (Long) -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) } // 0=Flashcards, 1=Dictionary, 2=Grammar, 3=Notes
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("All") }
    var selectedDifficulty by remember { mutableStateOf("All") }
    var visibleLimit by remember { mutableIntStateOf(DICT_PAGE_SIZE) }

    // Flashcard deck state
    var flashCategory by remember { mutableStateOf("All") }
    var deckIndex by remember { mutableIntStateOf(0) }
    var viewedCount by remember { mutableIntStateOf(0) }
    var learntCount by remember { mutableIntStateOf(0) }
    var showAnswer by remember { mutableStateOf(false) }

    var expandedGrammarId by remember { mutableStateOf<String?>("g1") }
    var editingNote by remember { mutableStateOf<NoteEntity?>(null) }
    var showNoteDialog by remember { mutableStateOf(false) }

    val savedWordIds = remember(state.savedWords) { state.savedWords.map { it.wordId }.toSet() }

    val filteredDict = remember(searchQuery, selectedCategory, selectedDifficulty, allVocabWords) {
        VocabDatabase.filterWords(
            query = searchQuery,
            category = selectedCategory,
            difficulty = selectedDifficulty,
            source = allVocabWords
        )
    }

    LaunchedEffect(searchQuery, selectedCategory, selectedDifficulty) {
        visibleLimit = DICT_PAGE_SIZE
    }

    val flashPool = remember(flashCategory, allVocabWords) {
        if (flashCategory == "All") allVocabWords
        else allVocabWords.filter { it.category.equals(flashCategory, ignoreCase = true) }
    }

    LaunchedEffect(flashCategory) {
        deckIndex = 0
        showAnswer = false
    }

    val visibleDict = remember(filteredDict, visibleLimit) {
        filteredDict.take(visibleLimit)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = "শব্দভান্ডার ও অভিধান",
                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "${allVocabWords.size} যাচাইকৃত শব্দ • ৩০টি টপিক",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Surface(
                shape = RoundedCornerShape(50),
                color = SubtleVioletSoft
            ) {
                Text(
                    text = "সেভ ${state.savedWords.size}",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = SubtleViolet,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }
        }

        ScrollableTabRow(
            selectedTabIndex = selectedTab,
            edgePadding = 16.dp,
            containerColor = MaterialTheme.colorScheme.background
        ) {
            val labels = listOf(
                "ফ্ল্যাশকার্ড",
                "অভিধান (${allVocabWords.size})",
                "ব্যাকরণ",
                "নোট (${state.notes.size})"
            )
            labels.forEachIndexed { idx, label ->
                Tab(
                    selected = selectedTab == idx,
                    onClick = { selectedTab = idx },
                    text = {
                        Text(
                            text = label,
                            fontWeight = if (selectedTab == idx) FontWeight.Bold else FontWeight.Medium
                        )
                    },
                    modifier = Modifier.testTag("vocab_tab_$idx")
                )
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            when (selectedTab) {
                0 -> {
                    item {
                        FlashcardCategoryRow(
                            selected = flashCategory,
                            onSelect = { flashCategory = it }
                        )
                    }

                    item {
                        val activeDue = if (flashCategory == "All") state.dueWords.firstOrNull() else null
                        val activeVocab: VocabItem? = if (activeDue != null) {
                            VocabItem(
                                id = activeDue.wordId,
                                english = activeDue.english,
                                banglaMeaning = activeDue.banglaMeaning,
                                banglaPronunciation = activeDue.banglaPronunciation,
                                exampleEn = activeDue.exampleEn,
                                exampleBn = activeDue.exampleBn,
                                category = activeDue.category,
                                difficulty = "Review"
                            )
                        } else {
                            flashPool.getOrNull(if (flashPool.isEmpty()) 0 else deckIndex % flashPool.size)
                        }

                        if (activeVocab != null) {
                            val totalCount = if (activeDue != null) state.dueWords.size else flashPool.size
                            val progress = if (totalCount > 0) {
                                (learntCount.coerceAtMost(totalCount).toFloat() / totalCount.toFloat()).coerceIn(0.06f, 1f)
                            } else 0f

                            PurpleFlashcardDeck(
                                word = activeVocab,
                                isSaved = activeVocab.id in savedWordIds,
                                isDueReview = activeDue != null,
                                totalLabel = totalCount,
                                viewedCount = viewedCount,
                                learntCount = learntCount,
                                progress = progress,
                                showAnswer = showAnswer,
                                onToggleReveal = { showAnswer = !showAnswer },
                                onPlayAudio = onPlayAudio,
                                onToggleSave = { onToggleSaveWord(activeVocab) },
                                onMarkRepeat = {
                                    viewedCount += 1
                                    showAnswer = false
                                    if (activeDue != null) {
                                        onReviewWord(activeDue, 0)
                                    } else if (flashPool.isNotEmpty()) {
                                        deckIndex = (deckIndex + 1) % flashPool.size
                                    }
                                },
                                onMarkLearnt = {
                                    viewedCount += 1
                                    learntCount += 1
                                    showAnswer = false
                                    if (activeDue != null) {
                                        onReviewWord(activeDue, 2)
                                    } else if (flashPool.isNotEmpty()) {
                                        deckIndex = (deckIndex + 1) % flashPool.size
                                    }
                                },
                                onResetDeck = {
                                    deckIndex = 0
                                    viewedCount = 0
                                    learntCount = 0
                                    showAnswer = false
                                }
                            )
                        } else {
                            EmptyStateCard(
                                icon = Icons.Rounded.MenuBook,
                                title = "এই ক্যাটাগরিতে কোনো শব্দ নেই",
                                subtitle = "উপরে 'All' অথবা অন্য একটি ক্যাটাগরি নির্বাচন করো।"
                            )
                        }
                    }

                    if (state.savedWords.isNotEmpty()) {
                        item {
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = "সেভ করা শব্দসমূহ (${state.savedWords.size})",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        items(state.savedWords, key = { it.wordId }) { sw ->
                            SavedWordRow(
                                word = sw,
                                onPlay = { onPlayAudio("${sw.english}. ${sw.exampleEn}", false) },
                                onRemove = {
                                    onToggleSaveWord(
                                        VocabItem(
                                            sw.wordId, sw.english, sw.banglaMeaning,
                                            sw.banglaPronunciation, sw.exampleEn, sw.exampleBn, sw.category
                                        )
                                    )
                                }
                            )
                        }
                    }
                }

                1 -> {
                    item {
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = "Search") },
                            trailingIcon = {
                                if (searchQuery.isNotEmpty()) {
                                    IconButton(onClick = { searchQuery = "" }) {
                                        Icon(Icons.Rounded.Close, contentDescription = "Clear search")
                                    }
                                }
                            },
                            placeholder = { Text("ইংরেজি, বাংলা বা উচ্চারণ খুঁজো...") },
                            singleLine = true,
                            shape = RoundedCornerShape(18.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("dictionary_search_input")
                        )
                    }

                    item {
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            items(VocabDatabase.priorityCategories) { cat ->
                                val selected = selectedCategory == cat
                                FilterChip(
                                    selected = selected,
                                    onClick = { selectedCategory = cat },
                                    label = {
                                        Text(
                                            text = if (cat == "All") "সবগুলো" else cat,
                                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                                        )
                                    },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = SubtleViolet,
                                        selectedLabelColor = Color.White
                                    ),
                                    modifier = Modifier.testTag("dict_cat_${cat.lowercase().replace(" ", "_")}")
                                )
                            }
                        }
                    }

                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            LazyRow(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                val diffs = listOf(
                                    "All" to "সব লেভেল",
                                    "Beginner" to "সহজ",
                                    "Intermediate" to "মাঝারি",
                                    "Advanced" to "কঠিন"
                                )
                                items(diffs) { (key, label) ->
                                    val selected = selectedDifficulty == key
                                    FilterChip(
                                        selected = selected,
                                        onClick = { selectedDifficulty = key },
                                        label = { Text(label, maxLines = 1) },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = RoyalBlue,
                                            selectedLabelColor = Color.White
                                        )
                                    )
                                }
                            }
                        }
                    }

                    item {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "পাওয়া গেছে: ${filteredDict.size}টি শব্দ",
                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                    color = RoyalBlue
                                )
                                if (selectedCategory != "All" || selectedDifficulty != "All" || searchQuery.isNotBlank()) {
                                    TextButton(
                                        onClick = {
                                            searchQuery = ""
                                            selectedCategory = "All"
                                            selectedDifficulty = "All"
                                        }
                                    ) {
                                        Text("রিসেট")
                                    }
                                }
                            }
                        }
                    }

                    if (visibleDict.isEmpty()) {
                        item {
                            EmptyStateCard(
                                icon = Icons.Rounded.Search,
                                title = "কোনো শব্দ পাওয়া যায়নি",
                                subtitle = "অন্য বানান অথবা 'সবগুলো' ক্যাটাগরি দিয়ে চেষ্টা করো।"
                            )
                        }
                    } else {
                        items(visibleDict, key = { it.id }) { word ->
                            DictionaryWordCard(
                                word = word,
                                isSaved = word.id in savedWordIds,
                                onPlayAudio = onPlayAudio,
                                onToggleSave = { onToggleSaveWord(word) }
                            )
                        }

                        if (filteredDict.size > visibleDict.size) {
                            item {
                                val remaining = filteredDict.size - visibleDict.size
                                val nextStep = minOf(DICT_PAGE_SIZE, remaining)
                                OutlinedButton(
                                    onClick = { visibleLimit += DICT_PAGE_SIZE },
                                    shape = RoundedCornerShape(16.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(50.dp)
                                        .testTag("dict_load_more_button")
                                ) {
                                    Text("আরও ${nextStep}টি শব্দ দেখাও (বাকি $remaining)")
                                }
                            }
                        }
                    }
                }

                2 -> {
                    items(ReferenceCatalog.grammarRules, key = { it.id }) { rule ->
                        GrammarRuleCard(
                            rule = rule,
                            expanded = expandedGrammarId == rule.id,
                            onToggle = { expandedGrammarId = if (expandedGrammarId == rule.id) null else rule.id },
                            onPlayAudio = onPlayAudio
                        )
                    }
                }

                3 -> {
                    item {
                        Button(
                            onClick = {
                                editingNote = null
                                showNoteDialog = true
                            },
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("add_note_button")
                        ) {
                            Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("নতুন ব্যক্তিগত নোট লিখো")
                        }
                    }
                    if (state.notes.isEmpty()) {
                        item {
                            EmptyStateCard(
                                icon = Icons.Rounded.EditNote,
                                title = "এখনো কোনো নোট নেই",
                                subtitle = "ক্লাসে শেখা নিয়ম বা কঠিন শব্দ নিজের ভাষায় লিখে রাখো।"
                            )
                        }
                    } else {
                        items(state.notes, key = { it.id }) { note ->
                            Surface(
                                onClick = {
                                    editingNote = note
                                    showNoteDialog = true
                                },
                                shape = RoundedCornerShape(18.dp),
                                color = MaterialTheme.colorScheme.surface,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(14.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = note.title.ifBlank { "শিরোনামহীন নোট" },
                                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
                                        )
                                        Spacer(Modifier.height(4.dp))
                                        Text(
                                            text = note.content,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    IconButton(onClick = { onDeleteNote(note.id) }) {
                                        Icon(Icons.Rounded.Delete, contentDescription = "Delete note", tint = CoralHeart)
                                    }
                                }
                            }
                        }
                    }
                }
            }

            item { Spacer(Modifier.height(16.dp)) }
        }
    }

    if (showNoteDialog) {
        NoteEditorDialog(
            initial = editingNote,
            onDismiss = { showNoteDialog = false },
            onSave = { title, content ->
                onSaveNote(editingNote?.id ?: 0L, title, content)
                showNoteDialog = false
            }
        )
    }
}

@Composable
private fun FlashcardCategoryRow(
    selected: String,
    onSelect: (String) -> Unit
) {
    val quickCats = listOf(
        "All",
        "Petrol station",
        "Shop",
        "Customer service",
        "Everyday life",
        "Common verbs",
        "Middle East daily life",
        "Delivery",
        "Travel",
        "Health",
        "Safety"
    )
    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        items(quickCats) { cat ->
            val isSel = selected == cat
            FilterChip(
                selected = isSel,
                onClick = { onSelect(cat) },
                label = { Text(if (cat == "All") "সব শব্দ" else cat, maxLines = 1) },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = SubtleViolet,
                    selectedLabelColor = Color.White
                )
            )
        }
    }
}

@Composable
private fun PurpleFlashcardDeck(
    word: VocabItem,
    isSaved: Boolean,
    isDueReview: Boolean,
    totalLabel: Int,
    viewedCount: Int,
    learntCount: Int,
    progress: Float,
    showAnswer: Boolean,
    onToggleReveal: () -> Unit,
    onPlayAudio: (String, Boolean) -> Unit,
    onToggleSave: () -> Unit,
    onMarkRepeat: () -> Unit,
    onMarkLearnt: () -> Unit,
    onResetDeck: () -> Unit
) {
    val difficultyColor = when {
        word.difficulty.equals("Advanced", ignoreCase = true) -> CoralHeart
        word.difficulty.equals("Intermediate", ignoreCase = true) -> AmberStreak
        else -> EmeraldBright
    }
    val difficultyLabel = when {
        word.difficulty.equals("Advanced", ignoreCase = true) -> "কঠিন (Hard)"
        word.difficulty.equals("Intermediate", ignoreCase = true) -> "মাঝারি (Medium)"
        word.difficulty.equals("Review", ignoreCase = true) -> "রিভিউ"
        else -> "সহজ (Easy)"
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(30.dp))
            .background(
                Brush.verticalGradient(
                    listOf(BrandPurpleDark, SubtleViolet)
                )
            )
            .padding(20.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header row matching purple flashcard deck style
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = if (isDueReview) "রিভিউ কার্ড" else "English Level",
                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                    color = Color.White
                )
                IconButton(
                    onClick = onResetDeck,
                    modifier = Modifier
                        .background(Color.White.copy(alpha = 0.16f), CircleShape)
                        .testTag("flashcard_reset_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Refresh,
                        contentDescription = "Reset flashcard deck",
                        tint = Color.White
                    )
                }
            }

            // Bold bright green progress bar
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(14.dp)
                    .clip(RoundedCornerShape(50)),
                color = EmeraldBright,
                trackColor = Color.White.copy(alpha = 0.22f),
                strokeCap = StrokeCap.Round
            )

            // Stats pills: Vocabulary | Viewed | Learnt
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                DeckStatPill("Vocabulary", totalLabel, Modifier.weight(1f))
                DeckStatPill("Viewed", viewedCount, Modifier.weight(1f))
                DeckStatPill("Learnt", learntCount, Modifier.weight(1f))
            }

            // Stacked White Flashcard
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 6.dp, bottom = 6.dp),
                contentAlignment = Alignment.Center
            ) {
                // Backing card for depth
                Surface(
                    shape = RoundedCornerShape(28.dp),
                    color = Color.White.copy(alpha = 0.35f),
                    modifier = Modifier
                        .fillMaxWidth(0.92f)
                        .height(250.dp)
                        .offset(x = 12.dp, y = (-8).dp)
                        .rotate(3.5f)
                ) {}

                Surface(
                    onClick = onToggleReveal,
                    shape = RoundedCornerShape(28.dp),
                    color = Color.White,
                    shadowElevation = 6.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("flashcard_surface")
                ) {
                    AnimatedContent(
                        targetState = Pair(word.id, showAnswer),
                        transitionSpec = { fadeIn() togetherWith fadeOut() },
                        label = "flashcard_flip"
                    ) { (_, revealed) ->
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp, vertical = 22.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = SubtleVioletSoft
                                ) {
                                    Text(
                                        text = word.category,
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                        color = SubtleViolet,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                                IconButton(
                                    onClick = onToggleSave,
                                    modifier = Modifier.testTag("flashcard_save_button")
                                ) {
                                    Icon(
                                        imageVector = if (isSaved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                        contentDescription = "Save flashcard word",
                                        tint = if (isSaved) SubtleViolet else Color.Gray
                                    )
                                }
                            }

                            Text(
                                text = word.english,
                                style = MaterialTheme.typography.headlineMedium.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 28.sp
                                ),
                                color = Color(0xFF0F172A),
                                textAlign = TextAlign.Center,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 8.dp)
                            )

                            if (!revealed) {
                                Text(
                                    text = "বাংলা অর্থ দেখতে কার্ডে ট্যাপ করো",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color(0xFF64748B),
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            } else {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(16.dp))
                                        .background(SubtleVioletSoft)
                                        .padding(14.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Text(
                                        text = word.banglaMeaning,
                                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                                        color = BrandPurpleDark,
                                        textAlign = TextAlign.Center
                                    )
                                    Text(
                                        text = "উচ্চারণ: ${word.banglaPronunciation}",
                                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                                        color = SubtleViolet
                                    )
                                    Spacer(Modifier.height(4.dp))
                                    Text(
                                        text = word.exampleEn,
                                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                                        color = Color(0xFF0F172A),
                                        textAlign = TextAlign.Center
                                    )
                                    Text(
                                        text = word.exampleBn,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color(0xFF475569),
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }

                            // Audio buttons inside the white card
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                IconButton(
                                    onClick = { onPlayAudio("${word.english}. ${word.exampleEn}", false) },
                                    modifier = Modifier
                                        .background(SubtleVioletSoft, CircleShape)
                                        .testTag("flashcard_audio_normal")
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.VolumeUp,
                                        contentDescription = "Listen word",
                                        tint = SubtleViolet
                                    )
                                }
                                Spacer(Modifier.width(12.dp))
                                IconButton(
                                    onClick = { onPlayAudio(word.english, true) },
                                    modifier = Modifier
                                        .background(Color(0xFFEBF2FF), CircleShape)
                                        .testTag("flashcard_audio_slow")
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.SlowMotionVideo,
                                        contentDescription = "Listen slowly",
                                        tint = RoyalBlue
                                    )
                                }
                            }

                            // Bottom Difficulty + Status footer matching reference image
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "Difficulty",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color(0xFF64748B)
                                    )
                                    Text(
                                        text = difficultyLabel,
                                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                        color = Color(0xFF0F172A)
                                    )
                                    Spacer(Modifier.height(4.dp))
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth(0.7f)
                                            .height(3.dp)
                                            .clip(RoundedCornerShape(50))
                                            .background(difficultyColor)
                                    )
                                }
                                Column(
                                    modifier = Modifier.weight(1f),
                                    horizontalAlignment = Alignment.End
                                ) {
                                    Text(
                                        text = "Status",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color(0xFF64748B)
                                    )
                                    Text(
                                        text = if (isDueReview) "Review" else if (isSaved) "Saved" else "New",
                                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                        color = Color(0xFF0F172A)
                                    )
                                    Spacer(Modifier.height(4.dp))
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth(0.7f)
                                            .height(3.dp)
                                            .clip(RoundedCornerShape(50))
                                            .background(if (isSaved) SkyAccent else Color(0xFFCBD5E1))
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Big circular X / ✓ action buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Surface(
                        onClick = onMarkRepeat,
                        shape = CircleShape,
                        color = Color.White.copy(alpha = 0.2f),
                        modifier = Modifier
                            .size(64.dp)
                            .testTag("flashcard_repeat_button")
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Rounded.Close,
                                contentDescription = "Repeat word later",
                                tint = Color.White,
                                modifier = Modifier.size(30.dp)
                            )
                        }
                    }
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "আবার দেখবো",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                        color = Color.White.copy(alpha = 0.9f)
                    )
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Surface(
                        onClick = onMarkLearnt,
                        shape = CircleShape,
                        color = EmeraldBright,
                        shadowElevation = 4.dp,
                        modifier = Modifier
                            .size(64.dp)
                            .testTag("flashcard_learnt_button")
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Rounded.Check,
                                contentDescription = "Mark word learnt",
                                tint = Color.White,
                                modifier = Modifier.size(32.dp)
                            )
                        }
                    }
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "শিখেছি!",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = Color.White
                    )
                }
            }
        }
    }
}

@Composable
private fun DeckStatPill(
    label: String,
    value: Int,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(50),
        color = Color.White.copy(alpha = 0.16f),
        modifier = modifier
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = Color.White.copy(alpha = 0.9f),
                maxLines = 1
            )
            Spacer(Modifier.width(4.dp))
            Text(
                text = "$value",
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.ExtraBold),
                color = Color.White,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun SavedWordRow(
    word: SavedWordEntity,
    onPlay: () -> Unit,
    onRemove: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .clickable(onClick = onPlay)
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${word.english} — ${word.banglaMeaning}",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = RoyalBlue
                )
                Text(
                    text = "উচ্চারণ: ${word.banglaPronunciation} • স্টেজ ${word.reviewStage}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            IconButton(onClick = onRemove) {
                Icon(Icons.Rounded.Bookmark, contentDescription = "Remove saved word", tint = SubtleViolet)
            }
        }
    }
}

@Composable
private fun DictionaryWordCard(
    word: VocabItem,
    isSaved: Boolean,
    onPlayAudio: (String, Boolean) -> Unit,
    onToggleSave: () -> Unit
) {
    val diffBg = when {
        word.difficulty.equals("Advanced", ignoreCase = true) -> CoralSoft
        word.difficulty.equals("Intermediate", ignoreCase = true) -> AmberSoft
        else -> EmeraldSoft
    }
    val diffFg = when {
        word.difficulty.equals("Advanced", ignoreCase = true) -> CoralHeart
        word.difficulty.equals("Intermediate", ignoreCase = true) -> AmberDark
        else -> EmeraldDark
    }

    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = word.english,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = RoyalBlue
                    )
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = SubtleVioletSoft
                        ) {
                            Text(
                                text = word.category,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                color = SubtleViolet,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = diffBg
                        ) {
                            Text(
                                text = word.difficulty,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                color = diffFg,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                    }
                    Text(
                        text = "বাংলা: ${word.banglaMeaning} • উচ্চারণ: ${word.banglaPronunciation}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                IconButton(onClick = onToggleSave) {
                    Icon(
                        imageVector = if (isSaved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                        contentDescription = "Save word",
                        tint = if (isSaved) SubtleViolet else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Text(
                text = "${word.exampleEn} (${word.exampleBn})",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            AudioPlayRow(
                onPlayNormal = { onPlayAudio("${word.english}. ${word.exampleEn}", false) },
                onPlaySlow = { onPlayAudio("${word.english}. ${word.exampleEn}", true) }
            )
        }
    }
}

@Composable
private fun GrammarRuleCard(
    rule: GrammarRule,
    expanded: Boolean,
    onToggle: () -> Unit,
    onPlayAudio: (String, Boolean) -> Unit
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onToggle)
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(Icons.Rounded.MenuBook, contentDescription = null, tint = SubtleViolet)
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = rule.titleBn,
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
                    )
                    Text(
                        text = rule.formulaEn,
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = RoyalBlue
                    )
                }
                Icon(if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore, contentDescription = null)
            }
            AnimatedVisibility(visible = expanded) {
                Column(
                    modifier = Modifier.padding(start = 14.dp, end = 14.dp, bottom = 14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = rule.explanationBn,
                        style = MaterialTheme.typography.bodyMedium
                    )
                    rule.examples.forEach { (en, bn) ->
                        Surface(
                            onClick = { onPlayAudio(en, false) },
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Text(en, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold), color = RoyalBlue)
                                Text(bn, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = AmberSoft,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "${rule.commonMistake.first}\n${rule.commonMistake.second}",
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                            color = AmberDark,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun NoteEditorDialog(
    initial: NoteEntity?,
    onDismiss: () -> Unit,
    onSave: (String, String) -> Unit
) {
    var title by remember { mutableStateOf(initial?.title.orEmpty()) }
    var content by remember { mutableStateOf(initial?.content.orEmpty()) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (initial == null) "নতুন নোট" else "নোট সম্পাদনা") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("শিরোনাম") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = content,
                    onValueChange = { content = it },
                    label = { Text("বিস্তারিত নোট") },
                    minLines = 3,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(onClick = { onSave(title, content) }) {
                Text("সেভ করো")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("বাতিল")
            }
        }
    )
}
