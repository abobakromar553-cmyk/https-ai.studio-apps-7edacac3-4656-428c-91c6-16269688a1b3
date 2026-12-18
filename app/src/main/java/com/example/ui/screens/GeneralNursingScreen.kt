package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Air
import androidx.compose.material.icons.rounded.CleanHands
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.MonitorHeart
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.Vaccines
import androidx.compose.material.icons.rounded.WaterDrop
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.example.data.ClinicalReferenceData
import com.example.ui.components.AppFooterBadge
import com.example.ui.components.ExpandableClinicalCard
import com.example.ui.components.SectionHeader
import com.example.ui.theme.Indigo800
import com.example.ui.theme.Medical50
import com.example.ui.theme.Medical600
import com.example.ui.theme.Medical700
import com.example.ui.theme.Rose600
import com.example.ui.theme.SkyCare50
import com.example.ui.theme.SkyCare600
import com.example.ui.theme.SkyCare800

@Composable
fun GeneralNursingScreen(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .widthIn(max = 960.dp),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            SectionHeader(
                title = "التمريض العام (General Nursing)",
                subtitle = "المهارات السريرية الأساسية، جدول العلامات الحيوية، غازات الدم (ABG)، المحاليل الوريدية، والملاحظات التمريضية.",
                icon = Icons.Rounded.MonitorHeart,
                iconTint = Medical600
            )
        }

        // Vital Signs Comparison Table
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
                            .background(Medical50)
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Favorite,
                            contentDescription = null,
                            tint = Medical600,
                            modifier = Modifier.size(19.dp)
                        )
                        Text(
                            text = "مقارنة العلامات الحيوية الطبيعية",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(MaterialTheme.colorScheme.surfaceVariant)
                            .padding(horizontal = 10.dp, vertical = 8.dp)
                    ) {
                        TableHeaderCell("الفئة", Modifier.weight(1.25f))
                        TableHeaderCell("النبض", Modifier.weight(0.95f))
                        TableHeaderCell("التنفس", Modifier.weight(0.85f))
                        TableHeaderCell("الضغط", Modifier.weight(1.2f))
                        TableHeaderCell("الحرارة", Modifier.weight(1.0f))
                    }
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    ClinicalReferenceData.vitalComparison.forEachIndexed { idx, row ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 10.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = row.group,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = row.labelColor,
                                modifier = Modifier.weight(1.25f)
                            )
                            TableBodyCell(row.pulse, Modifier.weight(0.95f))
                            TableBodyCell(row.respRate, Modifier.weight(0.85f))
                            TableBodyCell(row.bloodPressure, Modifier.weight(1.2f))
                            TableBodyCell(row.temp, Modifier.weight(1.0f))
                        }
                        if (idx < ClinicalReferenceData.vitalComparison.lastIndex) {
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                        }
                    }
                }
            }
        }

        // Clinical Skills Accordions
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                ClinicalReferenceData.clinicalSkills.forEachIndexed { index, skill ->
                    val icon = when (skill.id) {
                        "iv_cannula" -> Icons.Rounded.Vaccines
                        "hand_hygiene" -> Icons.Rounded.CleanHands
                        else -> Icons.Rounded.Science
                    }
                    ExpandableClinicalCard(
                        title = skill.title,
                        icon = icon,
                        iconTint = skill.accentColor,
                        initiallyExpanded = index == 0
                    ) {
                        if (skill.isGrid) {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                skill.steps.forEach { step ->
                                    Surface(
                                        modifier = Modifier.fillMaxWidth(),
                                        shape = RoundedCornerShape(12.dp),
                                        color = SkyCare50
                                    ) {
                                        Text(
                                            text = step,
                                            style = MaterialTheme.typography.labelMedium,
                                            color = SkyCare800,
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
                                        )
                                    }
                                }
                            }
                        } else {
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                skill.steps.forEach { step ->
                                    Text(
                                        text = "• $step",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // ABG Interpretation Card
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
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Air,
                            contentDescription = null,
                            tint = Indigo800,
                            modifier = Modifier.size(19.dp)
                        )
                        Text(
                            text = "قراءة غازات الدم (ABG)",
                            style = MaterialTheme.typography.titleSmall,
                            color = Indigo800
                        )
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(8.dp))
                            .padding(horizontal = 8.dp, vertical = 7.dp)
                    ) {
                        TableHeaderCell("الحالة", Modifier.weight(1.3f))
                        TableHeaderCell("pH\n7.35-7.45", Modifier.weight(1f))
                        TableHeaderCell("PaCO2\n35-45", Modifier.weight(1f))
                        TableHeaderCell("HCO3\n22-26", Modifier.weight(1f))
                    }
                    ClinicalReferenceData.abgTable.forEachIndexed { idx, row ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 8.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = row.condition,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = row.labelColor,
                                modifier = Modifier.weight(1.3f)
                            )
                            TableBodyCell(row.ph, Modifier.weight(1f))
                            TableBodyCell(row.paco2, Modifier.weight(1f))
                            TableBodyCell(row.hco3, Modifier.weight(1f))
                        }
                        if (idx < ClinicalReferenceData.abgTable.lastIndex) {
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                        }
                    }
                }
            }
        }

        // Common IV Fluids Card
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
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.WaterDrop,
                            contentDescription = null,
                            tint = SkyCare800,
                            modifier = Modifier.size(19.dp)
                        )
                        Text(
                            text = "المحاليل الوريدية الشائعة",
                            style = MaterialTheme.typography.titleSmall,
                            color = SkyCare800
                        )
                    }
                    ClinicalReferenceData.ivFluids.forEachIndexed { idx, row ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 6.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(
                                text = row.fluid,
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.weight(0.32f)
                            )
                            Text(
                                text = row.usage,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.weight(0.68f)
                            )
                        }
                        if (idx < ClinicalReferenceData.ivFluids.lastIndex) {
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                        }
                    }
                }
            }
        }

        // SOAP & DAR Documentation Notes
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                ClinicalReferenceData.docFormats.forEach { card ->
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        tonalElevation = 1.dp
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = card.title,
                                style = MaterialTheme.typography.titleSmall,
                                color = card.accentColor
                            )
                            card.items.forEach { (key, value) ->
                                Text(
                                    text = buildAnnotatedString {
                                        withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)) {
                                            append("$key ")
                                        }
                                        withStyle(SpanStyle(color = MaterialTheme.colorScheme.onSurfaceVariant)) {
                                            append(value)
                                        }
                                    },
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }
                    }
                }
            }
        }

        item { AppFooterBadge(accentColor = Medical700) }
    }
}

@Composable
private fun TableHeaderCell(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
        color = MaterialTheme.colorScheme.onSurface,
        textAlign = TextAlign.Center,
        modifier = modifier
    )
}

@Composable
private fun TableBodyCell(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        textAlign = TextAlign.Center,
        modifier = modifier
    )
}
