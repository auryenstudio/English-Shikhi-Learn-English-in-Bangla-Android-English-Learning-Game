package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.LocalGasStation
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.Storefront
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.LessonInfo
import com.example.data.model.ModuleInfo
import com.example.ui.MainUiState
import com.example.ui.theme.BrandOrange
import com.example.ui.theme.EmeraldDark
import com.example.ui.theme.EmeraldSoft
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.SkyAccent
import com.example.ui.theme.SubtleViolet

/**
 * AR.6.0.6 Vertical Connected Learning Path with game colors.
 * Includes Module 16 (Petrol & Gas Station) and Module 17 (Shop & Customer Service).
 */
@Composable
fun LearnPathScreen(
    state: MainUiState,
    initialFilter: Int = 0,
    onFilterChange: (Int) -> Unit = {},
    onStartLesson: (LessonInfo) -> Unit
) {
    var selectedFilter by remember { mutableStateOf(initialFilter) } // 0=All, 1=Petrol, 2=Shop, 3=Pending
    var expandedModuleId by remember { mutableStateOf<Int?>(null) }

    LaunchedEffect(initialFilter) {
        selectedFilter = initialFilter
        when (initialFilter) {
            1 -> expandedModuleId = 16
            2 -> expandedModuleId = 17
            else -> if (expandedModuleId == null) expandedModuleId = state.preferences.recommendedModuleId
        }
    }

    val filteredModules = remember(state.modules, state.lessonProgress, selectedFilter) {
        state.modules.filter { mod ->
            val allDone = mod.lessons.isNotEmpty() && mod.lessons.all { state.lessonProgress[it.id]?.completed == true }
            when (selectedFilter) {
                1 -> mod.id == 16
                2 -> mod.id == 17
                3 -> !allDone
                else -> true
            }
        }
    }

    val overallPct = if (state.totalLessonsCount == 0) 0
    else ((state.completedLessonsCount.toFloat() / state.totalLessonsCount) * 100).toInt()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "শেখার পথ (${state.modules.size} মডিউল)",
                    style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onBackground
                )
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(shape = RoundedCornerShape(50), color = EmeraldSuccess) {
                                Text(
                                    text = "$overallPct%",
                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                    color = Color.White,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 3.dp)
                                )
                            }
                            Text(
                                text = "${state.completedLessonsCount}/${state.totalLessonsCount} পাঠ সম্পন্ন • ১৫ প্রশ্ন/পাঠ",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        LinearProgressIndicator(
                            progress = { overallPct / 100f },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(10.dp)
                                .clip(RoundedCornerShape(50)),
                            color = EmeraldSuccess,
                            trackColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                            strokeCap = StrokeCap.Round
                        )
                    }
                }

                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    val chips = listOf("সবগুলো (${state.modules.size})", "পেট্রল পাম্প", "শপ ইংরেজি", "বাকি আছে")
                    itemsIndexed(chips) { idx, label ->
                        FilterChip(
                            selected = selectedFilter == idx,
                            onClick = {
                                selectedFilter = idx
                                onFilterChange(idx)
                                if (idx == 1) expandedModuleId = 16
                                if (idx == 2) expandedModuleId = 17
                            },
                            label = { Text(label) },
                            modifier = Modifier.testTag("learn_filter_$idx")
                        )
                    }
                }
                Spacer(Modifier.height(4.dp))
            }
        }

        itemsIndexed(filteredModules, key = { _, m -> m.id }) { index, module ->
            val completedCount = module.lessons.count { state.lessonProgress[it.id]?.completed == true }
            val isLast = index == filteredModules.lastIndex
            PathModuleRow(
                module = module,
                completedCount = completedCount,
                isExpanded = expandedModuleId == module.id,
                showConnector = !isLast,
                lessonCompletedMap = state.lessonProgress.mapValues { it.value.completed },
                onToggle = {
                    expandedModuleId = if (expandedModuleId == module.id) null else module.id
                },
                onStartLesson = onStartLesson
            )
        }

        item { Spacer(Modifier.height(16.dp)) }
    }
}

@Composable
private fun PathModuleRow(
    module: ModuleInfo,
    completedCount: Int,
    isExpanded: Boolean,
    showConnector: Boolean,
    lessonCompletedMap: Map<String, Boolean>,
    onToggle: () -> Unit,
    onStartLesson: (LessonInfo) -> Unit
) {
    val allDone = module.lessons.isNotEmpty() && completedCount == module.lessons.size
    val accent = when {
        allDone -> EmeraldSuccess
        module.id == 16 -> BrandOrange
        module.id == 17 -> EmeraldSuccess
        module.id >= 13 -> SubtleViolet
        module.id % 2 == 0 -> SkyAccent
        else -> RoyalBlue
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        // Vertical Path Node + Line (Inspired by attached clean path design!)
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.width(62.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(54.dp)
                    .clip(CircleShape)
                    .background(accent.copy(alpha = 0.16f))
                    .clickable(onClick = onToggle),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(CircleShape)
                        .background(accent),
                    contentAlignment = Alignment.Center
                ) {
                    when {
                        allDone -> Icon(Icons.Rounded.CheckCircle, contentDescription = "Done", tint = Color.White, modifier = Modifier.size(24.dp))
                        module.id == 16 -> Icon(Icons.Rounded.LocalGasStation, contentDescription = "Petrol Station", tint = Color.White, modifier = Modifier.size(22.dp))
                        module.id == 17 -> Icon(Icons.Rounded.Storefront, contentDescription = "Shop", tint = Color.White, modifier = Modifier.size(22.dp))
                        else -> Text(
                            text = "${module.id}",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = Color.White
                        )
                    }
                }
            }
            if (showConnector) {
                Box(
                    modifier = Modifier
                        .width(4.dp)
                        .height(if (isExpanded) 180.dp else 30.dp)
                        .clip(RoundedCornerShape(50))
                        .background(if (allDone) EmeraldSuccess else MaterialTheme.colorScheme.outlineVariant)
                )
            }
        }

        Spacer(Modifier.width(8.dp))

        // Module Card
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = if (isExpanded) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)
            else MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, if (isExpanded) accent.copy(alpha = 0.55f) else MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier
                .weight(1f)
                .padding(bottom = 8.dp)
                .testTag("module_card_${module.id}")
        ) {
            Column {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(onClick = onToggle)
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = module.titleBn,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "${module.titleEn} • $completedCount/${module.lessons.size} পাঠ",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Icon(
                        imageVector = if (isExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                        contentDescription = null,
                        tint = accent
                    )
                }

                AnimatedVisibility(visible = isExpanded) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 12.dp, end = 12.dp, bottom = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        module.lessons.forEach { lesson ->
                            val isDone = lessonCompletedMap[lesson.id] == true
                            Surface(
                                onClick = { onStartLesson(lesson) },
                                shape = RoundedCornerShape(14.dp),
                                color = if (isDone) EmeraldSoft else MaterialTheme.colorScheme.surface,
                                border = BorderStroke(1.dp, if (isDone) EmeraldSuccess.copy(alpha = 0.35f) else MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier.fillMaxWidth().testTag("lesson_item_${lesson.id}")
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Icon(
                                        imageVector = if (isDone) Icons.Rounded.CheckCircle else Icons.Rounded.PlayArrow,
                                        contentDescription = null,
                                        tint = if (isDone) EmeraldDark else accent,
                                        modifier = Modifier.size(22.dp)
                                    )
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = lesson.titleBn,
                                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Text(
                                            text = "১৫টি অনুশীলন • +${lesson.xpReward} XP",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (isDone) EmeraldDark else MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    if (isDone) {
                                        Icon(Icons.Rounded.Replay, contentDescription = "Retry", tint = EmeraldDark, modifier = Modifier.size(18.dp))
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
