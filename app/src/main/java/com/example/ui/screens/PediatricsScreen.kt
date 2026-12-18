package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Air
import androidx.compose.material.icons.rounded.Checklist
import androidx.compose.material.icons.rounded.EscalatorWarning
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.Thermostat
import androidx.compose.material.icons.rounded.Vaccines
import androidx.compose.material.icons.rounded.WaterDrop
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.example.data.ClinicalReferenceData
import com.example.data.RedFlagIconType
import com.example.data.RedFlagItem
import com.example.ui.components.AppFooterBadge
import com.example.ui.components.SectionHeader
import com.example.ui.components.SmallTagBadge
import com.example.ui.theme.Amber600
import com.example.ui.theme.Amber700
import com.example.ui.theme.Emerald50
import com.example.ui.theme.Emerald600
import com.example.ui.theme.Emerald700
import com.example.ui.theme.SkyCare50
import com.example.ui.theme.SkyCare600
import com.example.ui.theme.SkyCare800
import com.example.viewmodel.NursingUiState

@Composable
fun PediatricsScreen(
    uiState: NursingUiState,
    onToggleMilestone: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val milestones = ClinicalReferenceData.developmentalMilestones
    val checkedCount = uiState.checkedMilestones.size

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .widthIn(max = 960.dp),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            SectionHeader(
                title = "رعاية الأطفال (Pediatrics)",
                subtitle = "علامات الخطر (Red Flags)، جدول التطعيمات الأساسية، وقائمة مراحل التطور الحركي.",
                icon = Icons.Rounded.EscalatorWarning,
                iconTint = Amber600
            )
        }

        // Red Flags 2x2 Grid
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                ClinicalReferenceData.pediatricRedFlags.chunked(2).forEach { rowItems ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        rowItems.forEach { flag ->
                            RedFlagCard(
                                item = flag,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }
        }

        // Immunization Schedule Table
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                tonalElevation = 1.dp
            ) {
                Column {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(SkyCare50)
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Vaccines,
                            contentDescription = null,
                            tint = SkyCare600,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = "جدول التطعيمات الأساسية المرجعي",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
                        ClinicalReferenceData.vaccineSchedule.forEachIndexed { idx, row ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 10.dp),
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Text(
                                    text = row.age,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = SkyCare800,
                                    modifier = Modifier.weight(0.35f)
                                )
                                Text(
                                    text = row.vaccines,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.weight(0.65f)
                                )
                            }
                            if (idx < ClinicalReferenceData.vaccineSchedule.lastIndex) {
                                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                            }
                        }
                    }
                }
            }
        }

        // Interactive Developmental Milestones Checklist
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                tonalElevation = 1.dp
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Checklist,
                                contentDescription = null,
                                tint = Emerald600,
                                modifier = Modifier.size(20.dp)
                            )
                            Text(
                                text = "قائمة تفاعلية لمراحل التطور الحركي والاجتماعي",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        SmallTagBadge(
                            text = "$checkedCount / ${milestones.size}",
                            containerColor = Emerald50,
                            contentColor = Emerald700
                        )
                    }

                    LinearProgressIndicator(
                        progress = { if (milestones.isEmpty()) 0f else checkedCount.toFloat() / milestones.size },
                        color = Emerald600,
                        trackColor = Emerald50,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(99.dp))
                    )

                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        milestones.forEach { item ->
                            val isChecked = uiState.checkedMilestones.contains(item.id)
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(min = 52.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .clickable { onToggleMilestone(item.id) },
                                shape = RoundedCornerShape(14.dp),
                                color = if (isChecked) Emerald50 else MaterialTheme.colorScheme.surfaceVariant,
                                border = BorderStroke(
                                    1.dp,
                                    if (isChecked) Emerald600.copy(alpha = 0.5f) else MaterialTheme.colorScheme.outline
                                )
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Checkbox(
                                        checked = isChecked,
                                        onCheckedChange = { onToggleMilestone(item.id) },
                                        colors = CheckboxDefaults.colors(checkedColor = Emerald600)
                                    )
                                    Text(
                                        text = buildAnnotatedString {
                                            withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)) {
                                                append("${item.ageLabel} ")
                                            }
                                            withStyle(SpanStyle(color = MaterialTheme.colorScheme.onSurfaceVariant)) {
                                                append(item.description)
                                            }
                                        },
                                        style = MaterialTheme.typography.bodySmall,
                                        modifier = Modifier
                                            .weight(1f)
                                            .padding(end = 6.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        item { AppFooterBadge(accentColor = Amber700) }
    }
}

@Composable
private fun RedFlagCard(item: RedFlagItem, modifier: Modifier = Modifier) {
    val icon = when (item.iconType) {
        RedFlagIconType.LUNGS -> Icons.Rounded.Air
        RedFlagIconType.FEVER -> Icons.Rounded.Thermostat
        RedFlagIconType.DEHYDRATION -> Icons.Rounded.WaterDrop
        RedFlagIconType.CONSCIOUSNESS -> Icons.Rounded.Psychology
    }
    Surface(
        modifier = modifier.heightIn(min = 132.dp),
        shape = RoundedCornerShape(18.dp),
        color = item.containerColor,
        border = BorderStroke(1.dp, item.borderColor)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(item.iconColor.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = item.iconColor,
                    modifier = Modifier.size(20.dp)
                )
            }
            Text(
                text = item.title,
                style = MaterialTheme.typography.titleSmall,
                color = item.titleColor
            )
            Text(
                text = item.description,
                style = MaterialTheme.typography.bodySmall,
                color = item.textColor
            )
        }
    }
}
