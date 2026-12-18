package com.example.ui.screens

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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Air
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.ChildCare
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.EscalatorWarning
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Layers
import androidx.compose.material.icons.rounded.MedicalServices
import androidx.compose.material.icons.rounded.MonitorHeart
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.Thermostat
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.AppTab
import com.example.data.ClinicalReferenceData
import com.example.data.VitalGroup
import com.example.data.VitalIconType
import com.example.data.VitalItem
import com.example.ui.components.AppFooterBadge
import com.example.ui.theme.Amber50
import com.example.ui.theme.Amber600
import com.example.ui.theme.Emerald50
import com.example.ui.theme.Emerald600
import com.example.ui.theme.Indigo50
import com.example.ui.theme.Indigo600
import com.example.ui.theme.Medical50
import com.example.ui.theme.Medical600
import com.example.ui.theme.Medical700
import com.example.ui.theme.Medical800
import com.example.ui.theme.Rose50
import com.example.ui.theme.Rose600
import com.example.ui.theme.SkyCare50
import com.example.ui.theme.SkyCare600
import com.example.viewmodel.NursingUiState

@Composable
fun DashboardScreen(
    uiState: NursingUiState,
    onNavigate: (AppTab) -> Unit,
    onSelectVitalGroup: (VitalGroup) -> Unit,
    modifier: Modifier = Modifier
) {
    val vitals = ClinicalReferenceData.quickVitals[uiState.selectedVitalGroup].orEmpty()

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .widthIn(max = 960.dp),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Hero Banner with generated artwork
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(26.dp),
                shadowElevation = 6.dp
            ) {
                Box(modifier = Modifier.fillMaxWidth()) {
                    Image(
                        painter = painterResource(id = R.drawable.img_hero_nursing_banner_1797619175623),
                        contentDescription = stringResource(R.string.cd_hero_banner),
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.matchParentSize()
                    )
                    Box(
                        modifier = Modifier
                            .matchParentSize()
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(
                                        Medical800.copy(alpha = 0.72f),
                                        Medical700.copy(alpha = 0.62f),
                                        SkyCare600.copy(alpha = 0.58f)
                                    )
                                )
                            )
                    )
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = Color.White.copy(alpha = 0.2f),
                            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.28f))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Shield,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(15.dp)
                                )
                                Text(
                                    text = "دليلك العملي في الميدان الطبي",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = Color.White
                                )
                            }
                        }

                        Text(
                            text = "مرحباً بك في تمريض المجد",
                            style = MaterialTheme.typography.headlineMedium,
                            color = Color.White
                        )
                        Text(
                            text = "منصة تمريضية متكاملة تجمع بين مولّد الخطط التمريضية الذكي (105 تشخيص NANDA)، موسوعة جراحة المواليد المصورة (24 مرضاً)، قسم الحضانات (NICU)، رعاية الأطفال، التمريض العام، والحاسبات الطبية السريعة.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.94f)
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Button(
                                onClick = { onNavigate(AppTab.NCP) },
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color.White,
                                    contentColor = Medical800
                                ),
                                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 12.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp)
                                    .testTag("hero_ncp_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.AutoAwesome,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.size(6.dp))
                                Text(
                                    text = "مولّد الخطط",
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }
                            OutlinedButton(
                                onClick = { onNavigate(AppTab.SURGERY) },
                                shape = RoundedCornerShape(14.dp),
                                border = BorderStroke(1.dp, Color.White.copy(alpha = 0.45f)),
                                colors = ButtonDefaults.outlinedButtonColors(
                                    containerColor = Color.Black.copy(alpha = 0.18f),
                                    contentColor = Color.White
                                ),
                                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 12.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp)
                                    .testTag("hero_surgery_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.MedicalServices,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.size(6.dp))
                                Text(
                                    text = "جراحة المواليد",
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }
                        }
                    }
                }
            }
        }

        // Quick Stats (2x2 grid)
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    QuickStatCard(
                        value = "105+",
                        label = "خطة تمريضية (NANDA)",
                        icon = Icons.Rounded.Description,
                        iconTint = Emerald600,
                        iconBg = Emerald50,
                        onClick = { onNavigate(AppTab.NCP) },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("stat_ncp_card")
                    )
                    QuickStatCard(
                        value = "24",
                        label = "مرض جراحي مصوّر",
                        icon = Icons.Rounded.ChildCare,
                        iconTint = Indigo600,
                        iconBg = Indigo50,
                        onClick = { onNavigate(AppTab.SURGERY) },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("stat_surgery_card")
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    QuickStatCard(
                        value = "5",
                        label = "حاسبات ومقاييس طبية",
                        icon = Icons.Rounded.Calculate,
                        iconTint = SkyCare600,
                        iconBg = SkyCare50,
                        onClick = { onNavigate(AppTab.CALCULATORS) },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("stat_calc_card")
                    )
                    QuickStatCard(
                        value = "10",
                        label = "أسئلة تدريبية",
                        icon = Icons.Rounded.School,
                        iconTint = Amber600,
                        iconBg = Amber50,
                        onClick = { onNavigate(AppTab.QUIZ) },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("stat_quiz_card")
                    )
                }
            }
        }

        // Interactive Quick Vital Signs Strip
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
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(Rose50),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Bolt,
                                contentDescription = null,
                                tint = Rose600,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Text(
                            text = "شريط المرجع السريع للعلامات الحيوية الطبيعية",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    // Segmented group picker
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(4.dp),
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            VitalGroup.entries.forEach { group ->
                                val selected = uiState.selectedVitalGroup == group
                                Surface(
                                    modifier = Modifier
                                        .weight(1f)
                                        .heightIn(min = 44.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .clickable { onSelectVitalGroup(group) }
                                        .testTag("vital_group_${group.name.lowercase()}"),
                                    shape = RoundedCornerShape(10.dp),
                                    color = if (selected) MaterialTheme.colorScheme.surface else Color.Transparent,
                                    shadowElevation = if (selected) 2.dp else 0.dp
                                ) {
                                    Box(
                                        contentAlignment = Alignment.Center,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 10.dp)
                                    ) {
                                        Text(
                                            text = group.label,
                                            style = MaterialTheme.typography.labelMedium,
                                            color = if (selected) Medical700 else MaterialTheme.colorScheme.onSurfaceVariant,
                                            maxLines = 1
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // 2x2 Vitals grid
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        vitals.chunked(2).forEach { rowItems ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                rowItems.forEach { item ->
                                    VitalQuickTile(
                                        item = item,
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Quick Access Modules Section
        item {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(top = 4.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Layers,
                    contentDescription = null,
                    tint = Medical600,
                    modifier = Modifier.size(20.dp)
                )
                Text(
                    text = "الوصول السريع لجميع الأقسام",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        item {
            val cards = listOf(
                QuickAccessSpec(
                    title = "مولّد الخطط التمريضية الذكي",
                    description = "ابحث عن أي مرض أو اختر من 105 تشخيص NANDA لتوليد خطة تمريضية كاملة قابلة للنسخ والطباعة.",
                    icon = Icons.Rounded.AutoAwesome,
                    tint = Emerald600,
                    bg = Emerald50,
                    target = AppTab.NCP
                ),
                QuickAccessSpec(
                    title = "موسوعة جراحة المواليد",
                    description = "24 مرضاً وحالة جراحية لحديثي الولادة مع رسوم توضيحية طبية، الرعاية قبل وبعد العملية، وعلامات الخطر.",
                    icon = Icons.Rounded.MedicalServices,
                    tint = Indigo600,
                    bg = Indigo50,
                    target = AppTab.SURGERY
                ),
                QuickAccessSpec(
                    title = "الحضانات (NICU)",
                    description = "حاسبة مقياس أبغار، أجهزة الحضانة، السوائل اليومية، وأدوية الحضانات الشائعة.",
                    icon = Icons.Rounded.ChildCare,
                    tint = SkyCare600,
                    bg = SkyCare50,
                    target = AppTab.NICU
                ),
                QuickAccessSpec(
                    title = "رعاية الأطفال",
                    description = "علامات الخطر (Red Flags)، جدول التطعيمات الأساسية، وقائمة تفاعلية لمراحل التطور الحركي.",
                    icon = Icons.Rounded.EscalatorWarning,
                    tint = Amber600,
                    bg = Amber50,
                    target = AppTab.PEDIATRICS
                ),
                QuickAccessSpec(
                    title = "التمريض العام",
                    description = "تركيب الكانيولا، مكافحة العدوى، سحب العينات، غازات الدم (ABG)، المحاليل، وملاحظات SOAP/DAR.",
                    icon = Icons.Rounded.MonitorHeart,
                    tint = Medical600,
                    bg = Medical50,
                    target = AppTab.GENERAL
                ),
                QuickAccessSpec(
                    title = "الحاسبات الطبية والاختبارات",
                    description = "حاسبة الجرعات، معدل المحاليل (Drip Rate)، BMI، تقييم الصفراء (Kramer)، و10 أسئلة تدريبية.",
                    icon = Icons.Rounded.Calculate,
                    tint = Rose600,
                    bg = Rose50,
                    target = AppTab.CALCULATORS
                )
            )
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                cards.forEach { card ->
                    QuickAccessCard(
                        spec = card,
                        onClick = { onNavigate(card.target) }
                    )
                }
            }
        }

        item { AppFooterBadge(accentColor = Medical700) }
    }
}

private data class QuickAccessSpec(
    val title: String,
    val description: String,
    val icon: ImageVector,
    val tint: Color,
    val bg: Color,
    val target: AppTab
)

@Composable
private fun QuickStatCard(
    value: String,
    label: String,
    icon: ImageVector,
    iconTint: Color,
    iconBg: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .heightIn(min = 78.dp)
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        tonalElevation = 1.dp
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(iconBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconTint,
                    modifier = Modifier.size(22.dp)
                )
            }
            Column {
                Text(
                    text = value,
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2
                )
            }
        }
    }
}

@Composable
private fun VitalQuickTile(item: VitalItem, modifier: Modifier = Modifier) {
    val icon = when (item.iconType) {
        VitalIconType.HEART -> Icons.Rounded.Favorite
        VitalIconType.LUNGS -> Icons.Rounded.Air
        VitalIconType.PRESSURE -> Icons.Rounded.Speed
        VitalIconType.TEMP -> Icons.Rounded.Thermostat
    }
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surfaceVariant,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Row(
            modifier = Modifier.padding(10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(item.containerColor),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = item.accentColor,
                    modifier = Modifier.size(19.dp)
                )
            }
            Column {
                Text(
                    text = item.label,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1
                )
                Text(
                    text = item.value,
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1
                )
                Text(
                    text = item.unit,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.78f),
                    maxLines = 1
                )
            }
        }
    }
}

@Composable
private fun QuickAccessCard(
    spec: QuickAccessSpec,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onClick)
            .testTag("quick_access_${spec.target.name.lowercase()}"),
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        tonalElevation = 1.dp
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(spec.bg),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = spec.icon,
                    contentDescription = null,
                    tint = spec.tint,
                    modifier = Modifier.size(24.dp)
                )
            }
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = spec.title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = spec.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
