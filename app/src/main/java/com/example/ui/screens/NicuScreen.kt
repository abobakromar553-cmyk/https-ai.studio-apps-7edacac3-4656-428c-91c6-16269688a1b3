package com.example.ui.screens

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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ChildCare
import androidx.compose.material.icons.rounded.DeviceThermostat
import androidx.compose.material.icons.rounded.Medication
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.WaterDrop
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.ClinicalReferenceData
import com.example.ui.components.AppFooterBadge
import com.example.ui.components.ExpandableClinicalCard
import com.example.ui.components.SectionHeader
import com.example.ui.theme.Amber200
import com.example.ui.theme.Amber50
import com.example.ui.theme.Amber500
import com.example.ui.theme.Amber700
import com.example.ui.theme.Amber800
import com.example.ui.theme.Emerald200
import com.example.ui.theme.Emerald50
import com.example.ui.theme.Emerald600
import com.example.ui.theme.Emerald700
import com.example.ui.theme.Emerald800
import com.example.ui.theme.Indigo100
import com.example.ui.theme.Indigo600
import com.example.ui.theme.Indigo800
import com.example.ui.theme.Medical100
import com.example.ui.theme.Medical200
import com.example.ui.theme.Medical50
import com.example.ui.theme.Medical600
import com.example.ui.theme.Medical700
import com.example.ui.theme.Medical900
import com.example.ui.theme.Rose200
import com.example.ui.theme.Rose50
import com.example.ui.theme.Rose600
import com.example.ui.theme.Rose700
import com.example.ui.theme.Rose800
import com.example.ui.theme.SkyCare600
import com.example.ui.theme.SkyCare700
import com.example.viewmodel.NursingUiState

@Composable
fun NicuScreen(
    uiState: NursingUiState,
    onSetApgar: (String, Int) -> Unit,
    onResetApgar: () -> Unit,
    modifier: Modifier = Modifier
) {
    val apgar = uiState.apgarState
    val total = apgar.total

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .widthIn(max = 960.dp),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            SectionHeader(
                title = "الحضانات والعناية المركزة لحديثي الولادة (NICU)",
                subtitle = "مقياس أبغار التفاعلي، دليل الأجهزة، جدول السوائل اليومية، وأشهر أدوية الحضانات.",
                icon = Icons.Rounded.ChildCare,
                iconTint = SkyCare600
            )
        }

        // Interactive Apgar Score Calculator
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                shadowElevation = 2.dp
            ) {
                Column {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(Indigo600, SkyCare600)
                                )
                            )
                            .padding(16.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "حاسبة مقياس أبغار التفاعلية (Apgar Score)",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = Color.White
                                )
                                Text(
                                    text = "يُقيّم المولود عند الدقيقة 1 و5 بعد الولادة.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Indigo100
                                )
                            }
                            Spacer(modifier = Modifier.size(8.dp))
                            Surface(
                                modifier = Modifier
                                    .heightIn(min = 48.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable(onClick = onResetApgar)
                                    .testTag("reset_apgar_button"),
                                shape = RoundedCornerShape(12.dp),
                                color = Color.White.copy(alpha = 0.2f)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Refresh,
                                        contentDescription = "إعادة تعيين",
                                        tint = Color.White,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(
                                        text = "إعادة",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = Color.White
                                    )
                                }
                            }
                        }
                    }

                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        ApgarRow(
                            title = "A - اللون (Appearance)",
                            options = listOf("أزرق أو شاحب بالكامل", "جسم وردي، أطراف زرقاء", "وردي بالكامل"),
                            selectedScore = apgar.appearance,
                            onSelect = { onSetApgar("appearance", it) }
                        )
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                        ApgarRow(
                            title = "P - النبض (Pulse)",
                            options = listOf("لا يوجد نبض", "أقل من 100/دقيقة", "≥ 100 نبضة/دقيقة"),
                            selectedScore = apgar.pulse,
                            onSelect = { onSetApgar("pulse", it) }
                        )
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                        ApgarRow(
                            title = "G - ردود الفعل (Grimace)",
                            options = listOf("لا توجد استجابة", "تكشيرة خفيفة", "بكاء أو سعال قوي"),
                            selectedScore = apgar.grimace,
                            onSelect = { onSetApgar("grimace", it) }
                        )
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                        ApgarRow(
                            title = "A - النشاط (Activity)",
                            options = listOf("ارتخاء كامل", "ثني بسيط للأطراف", "حركة نشطة وقوية"),
                            selectedScore = apgar.activity,
                            onSelect = { onSetApgar("activity", it) }
                        )
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                        ApgarRow(
                            title = "R - التنفس (Respiration)",
                            options = listOf("لا يوجد تنفس", "بطيء/غير منتظم", "منتظم وبكاء قوي"),
                            selectedScore = apgar.respiration,
                            onSelect = { onSetApgar("respiration", it) }
                        )

                        // Score Interpretation Box
                        val (boxBg, boxBorder, circleBg, titleColor, descColor, statusTitle, statusDesc) =
                            when {
                                total >= 7 -> ApgarStyle(
                                    Emerald50, Emerald200, Emerald600, Emerald800, Emerald700,
                                    "حالة ممتازة / طبيعي (Normal)",
                                    "الدرجة (7 - 10): المولود مستقر ويحتاج للرعاية الروتينية والتدفئة فقط."
                                )
                                total >= 4 -> ApgarStyle(
                                    Amber50, Amber200, Amber500, Amber800, Amber700,
                                    "يحتاج إنعاش متوسط (Moderately Depressed)",
                                    "الدرجة (4 - 6): تحفيز وتدفئة، تشفيط المجرى الهوائي، وأكسجين أو تهوية مساعدة."
                                )
                                else -> ApgarStyle(
                                    Rose50, Rose200, Rose600, Rose800, Rose700,
                                    "إنعاش فوري عاجل (Severely Depressed)",
                                    "الدرجة (0 - 3): بدء بروتوكول الإنعاش القلبي الرئوي لحديثي الولادة (NRP) فوراً."
                                )
                            }

                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 4.dp)
                                .testTag("apgar_result_box"),
                            shape = RoundedCornerShape(18.dp),
                            color = boxBg,
                            border = BorderStroke(1.dp, boxBorder)
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(56.dp)
                                        .clip(RoundedCornerShape(16.dp))
                                        .background(circleBg),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "$total",
                                        style = MaterialTheme.typography.headlineMedium,
                                        color = Color.White
                                    )
                                }
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = statusTitle,
                                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                                        color = titleColor
                                    )
                                    Text(
                                        text = statusDesc,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = descColor
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Daily Fluid Requirements
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                color = Medical50,
                border = BorderStroke(1.dp, Medical200)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.WaterDrop,
                            contentDescription = null,
                            tint = Medical600,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = "جدول السوائل اليومية لحديثي الولادة (Day 1 to 7+)",
                            style = MaterialTheme.typography.titleSmall,
                            color = Medical900
                        )
                    }
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        ClinicalReferenceData.dailyFluids.chunked(4).forEach { rowItems ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                rowItems.forEach { item ->
                                    Surface(
                                        modifier = Modifier.weight(1f),
                                        shape = RoundedCornerShape(12.dp),
                                        color = Color.White,
                                        border = BorderStroke(1.dp, Medical100)
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(vertical = 10.dp, horizontal = 4.dp),
                                            horizontalAlignment = Alignment.CenterHorizontally
                                        ) {
                                            Text(
                                                text = item.dayLabel,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = Color(0xFF64748B)
                                            )
                                            Text(
                                                text = item.amount,
                                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.ExtraBold),
                                                color = Medical700,
                                                textAlign = TextAlign.Center
                                            )
                                        }
                                    }
                                }
                                repeat(4 - rowItems.size) {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }
            }
        }

        // Collapsible NICU Equipment Guide
        item {
            ExpandableClinicalCard(
                title = "دليل أجهزة الحضانة (Incubator, Phototherapy, CPAP/Ventilator)",
                icon = Icons.Rounded.DeviceThermostat,
                iconTint = Medical600,
                initiallyExpanded = true
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    ClinicalReferenceData.nicuEquipment.forEach { eq ->
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            color = eq.containerColor,
                            border = BorderStroke(1.dp, eq.borderColor)
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = eq.title,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = eq.titleColor
                                )
                                Text(
                                    text = eq.description,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFF334155)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Collapsible Common NICU Medications
        item {
            ExpandableClinicalCard(
                title = "أشهر أدوية الحضانات (Common NICU Medications)",
                icon = Icons.Rounded.Medication,
                iconTint = Indigo600,
                initiallyExpanded = false
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    ClinicalReferenceData.nicuMedications.forEachIndexed { idx, med ->
                        Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = med.name,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = Indigo800
                                )
                                Text(
                                    text = med.category,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Text(
                                text = med.nursingNotes,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        if (idx < ClinicalReferenceData.nicuMedications.lastIndex) {
                            HorizontalDivider(
                                color = MaterialTheme.colorScheme.outlineVariant,
                                modifier = Modifier.padding(top = 6.dp)
                            )
                        }
                    }
                }
            }
        }

        item { AppFooterBadge(accentColor = SkyCare700) }
    }
}

private data class ApgarStyle(
    val bg: Color,
    val border: Color,
    val circle: Color,
    val titleColor: Color,
    val descColor: Color,
    val title: String,
    val desc: String
)

@Composable
private fun ApgarRow(
    title: String,
    options: List<String>,
    selectedScore: Int,
    onSelect: (Int) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurface
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            options.forEachIndexed { score, desc ->
                val isSelected = selectedScore == score
                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 68.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .clickable { onSelect(score) },
                    shape = RoundedCornerShape(14.dp),
                    color = if (isSelected) Medical600 else MaterialTheme.colorScheme.surfaceVariant,
                    border = BorderStroke(1.dp, if (isSelected) Medical600 else MaterialTheme.colorScheme.outline),
                    shadowElevation = if (isSelected) 3.dp else 0.dp
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 10.dp),
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Text(
                            text = "$score",
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                            color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = desc,
                            style = MaterialTheme.typography.labelSmall,
                            color = if (isSelected) Color.White.copy(alpha = 0.94f) else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}
