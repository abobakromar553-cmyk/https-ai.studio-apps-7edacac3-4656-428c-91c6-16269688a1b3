package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.Medication
import androidx.compose.material.icons.rounded.MonitorWeight
import androidx.compose.material.icons.rounded.WaterDrop
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.example.data.ClinicalReferenceData
import com.example.ui.components.AppFooterBadge
import com.example.ui.components.SectionHeader
import com.example.ui.theme.Amber200
import com.example.ui.theme.Amber50
import com.example.ui.theme.Amber500
import com.example.ui.theme.Amber700
import com.example.ui.theme.Amber800
import com.example.ui.theme.Amber900
import com.example.ui.theme.Emerald200
import com.example.ui.theme.Emerald50
import com.example.ui.theme.Emerald700
import com.example.ui.theme.Emerald800
import com.example.ui.theme.Medical200
import com.example.ui.theme.Medical50
import com.example.ui.theme.Medical700
import com.example.ui.theme.Medical800
import com.example.ui.theme.Medical900
import com.example.ui.theme.Rose200
import com.example.ui.theme.Rose50
import com.example.ui.theme.Rose600
import com.example.ui.theme.Rose700
import com.example.ui.theme.Rose800
import com.example.ui.theme.SkyCare200
import com.example.ui.theme.SkyCare50
import com.example.ui.theme.SkyCare700
import com.example.ui.theme.SkyCare800
import com.example.ui.theme.SkyCare900
import com.example.viewmodel.NursingUiState
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalculatorsScreen(
    uiState: NursingUiState,
    onDoseWeightChange: (String) -> Unit,
    onDoseMgKgChange: (String) -> Unit,
    onDoseConcMgChange: (String) -> Unit,
    onDoseConcMlChange: (String) -> Unit,
    onIvVolumeChange: (String) -> Unit,
    onIvHoursChange: (String) -> Unit,
    onIvDropFactorChange: (Int) -> Unit,
    onBmiWeightChange: (String) -> Unit,
    onBmiHeightChange: (String) -> Unit,
    onSelectKramerZone: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val dropFactors = listOf(
        20 to "جهاز محاليل عادي (20 gtt/ml)",
        60 to "مايكرودريب أطفال (60 gtt/ml)",
        15 to "جهاز نقل دم (15 gtt/ml)"
    )
    var dropMenuOpen by remember { mutableStateOf(false) }
    var kramerMenuOpen by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .widthIn(max = 960.dp),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            SectionHeader(
                title = "الأدوات والحاسبات الطبية",
                subtitle = "حاسبة الجرعات بالوزن، معدل تقطير المحاليل (Drip Rate)، مؤشر كتلة الجسم (BMI)، وتقييم الصفراء (Kramer's Rule).",
                icon = Icons.Rounded.Calculate,
                iconTint = Rose600
            )
        }

        // 1. Pediatric Drug Dose Calculator
        item {
            CalculatorCard(
                title = "حاسبة جرعات الأطفال (بالوزن)",
                icon = Icons.Rounded.Medication,
                tint = Medical800
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    NumberField("الوزن (kg)", uiState.doseWeight, onDoseWeightChange, Modifier.weight(1f).testTag("dose_weight_input"))
                    NumberField("الجرعة (mg/kg)", uiState.doseMgKg, onDoseMgKgChange, Modifier.weight(1f).testTag("dose_mgkg_input"))
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    NumberField("التركيز (mg)", uiState.doseConcMg, onDoseConcMgChange, Modifier.weight(1f))
                    NumberField("في حجم (ml)", uiState.doseConcMl, onDoseConcMlChange, Modifier.weight(1f))
                }
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    color = Medical50,
                    border = BorderStroke(1.dp, Medical200)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        CalcResultColumn(
                            label = "بالمليغرام",
                            value = String.format(Locale.US, "%.1f mg", uiState.dosageTotalMg),
                            labelColor = Medical700,
                            valueColor = Medical900
                        )
                        CalcResultColumn(
                            label = "بالسم / مل",
                            value = String.format(Locale.US, "%.2f ml", uiState.dosageTotalMl),
                            labelColor = Medical700,
                            valueColor = Medical900
                        )
                    }
                }
            }
        }

        // 2. IV Drip Rate Calculator
        item {
            CalculatorCard(
                title = "حاسبة معدل المحاليل (IV Drip Rate)",
                icon = Icons.Rounded.WaterDrop,
                tint = SkyCare800
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    NumberField("الحجم (ml)", uiState.ivVolume, onIvVolumeChange, Modifier.weight(1f).testTag("iv_volume_input"))
                    NumberField("المدة (ساعات)", uiState.ivHours, onIvHoursChange, Modifier.weight(1f).testTag("iv_hours_input"))
                }
                ExposedDropdownMenuBox(
                    expanded = dropMenuOpen,
                    onExpandedChange = { dropMenuOpen = it }
                ) {
                    val selectedText = dropFactors.firstOrNull { it.first == uiState.ivDropFactor }?.second ?: dropFactors.first().second
                    OutlinedTextField(
                        value = selectedText,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("معامل التقطير (Drop Factor)", style = MaterialTheme.typography.labelSmall) },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = dropMenuOpen) },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                    )
                    ExposedDropdownMenu(
                        expanded = dropMenuOpen,
                        onDismissRequest = { dropMenuOpen = false }
                    ) {
                        dropFactors.forEach { (value, label) ->
                            DropdownMenuItem(
                                text = { Text(label, style = MaterialTheme.typography.bodySmall) },
                                onClick = {
                                    onIvDropFactorChange(value)
                                    dropMenuOpen = false
                                }
                            )
                        }
                    }
                }
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    color = SkyCare50,
                    border = BorderStroke(1.dp, SkyCare200)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        CalcResultColumn(
                            label = "نقطة / دقيقة",
                            value = uiState.ivGttPerMin?.let { "$it gtt/min" } ?: "---",
                            labelColor = SkyCare700,
                            valueColor = SkyCare900
                        )
                        CalcResultColumn(
                            label = "مل / ساعة",
                            value = uiState.ivMlPerHr?.let { String.format(Locale.US, "%.1f ml/hr", it) } ?: "---",
                            labelColor = SkyCare700,
                            valueColor = SkyCare900
                        )
                    }
                }
            }
        }

        // 3. BMI Calculator
        item {
            CalculatorCard(
                title = "حاسبة مؤشر كتلة الجسم (BMI)",
                icon = Icons.Rounded.MonitorWeight,
                tint = Emerald800
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    NumberField("الوزن (kg)", uiState.bmiWeight, onBmiWeightChange, Modifier.weight(1f).testTag("bmi_weight_input"))
                    NumberField("الطول (cm)", uiState.bmiHeight, onBmiHeightChange, Modifier.weight(1f).testTag("bmi_height_input"))
                }
                val bmi = uiState.bmiValue
                val (bg, border, textColor, category) = when {
                    bmi == null -> BmiVisual(Emerald50, Emerald200, Emerald800, "أدخل الوزن والطول")
                    bmi < 18.5 -> BmiVisual(SkyCare50, SkyCare200, SkyCare800, "نقص في الوزن (Underweight)")
                    bmi < 25.0 -> BmiVisual(Emerald50, Emerald200, Emerald800, "وزن طبيعي (Normal Weight)")
                    bmi < 30.0 -> BmiVisual(Amber50, Amber200, Amber800, "زيادة في الوزن (Overweight)")
                    else -> BmiVisual(Rose50, Rose200, Rose800, "سمنة (Obese)")
                }
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    color = bg,
                    border = BorderStroke(1.dp, border)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "مؤشر كتلة الجسم",
                            style = MaterialTheme.typography.labelMedium,
                            color = textColor
                        )
                        Text(
                            text = bmi?.let { String.format(Locale.US, "%.1f", it) } ?: "---",
                            style = MaterialTheme.typography.displayLarge,
                            color = textColor
                        )
                        Text(
                            text = category,
                            style = MaterialTheme.typography.labelLarge,
                            color = textColor
                        )
                    }
                }
            }
        }

        // 4. Kramer's Rule Bilirubin Estimator
        item {
            val activeZone = uiState.activeKramerZone
            CalculatorCard(
                title = "تقدير الصفراء لحديثي الولادة (Kramer's Rule)",
                icon = Icons.Rounded.WbSunny,
                tint = Amber800,
                iconTint = Amber500
            ) {
                Text(
                    text = "اختر أقصى منطقة وصل إليها الاصفرار على جسم المولود:",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                ExposedDropdownMenuBox(
                    expanded = kramerMenuOpen,
                    onExpandedChange = { kramerMenuOpen = it }
                ) {
                    OutlinedTextField(
                        value = activeZone.label,
                        onValueChange = {},
                        readOnly = true,
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = kramerMenuOpen) },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                    )
                    ExposedDropdownMenu(
                        expanded = kramerMenuOpen,
                        onDismissRequest = { kramerMenuOpen = false }
                    ) {
                        ClinicalReferenceData.kramerZones.forEach { z ->
                            DropdownMenuItem(
                                text = { Text(z.label, style = MaterialTheme.typography.bodySmall) },
                                onClick = {
                                    onSelectKramerZone(z.zone)
                                    kramerMenuOpen = false
                                }
                            )
                        }
                    }
                }
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    color = Amber50,
                    border = BorderStroke(1.dp, Amber200)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "التقدير التقريبي للبيليروبين (TSB)",
                            style = MaterialTheme.typography.labelMedium,
                            color = Amber700
                        )
                        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                            Text(
                                text = activeZone.range,
                                style = MaterialTheme.typography.headlineMedium,
                                color = Amber900
                            )
                        }
                        Text(
                            text = activeZone.note,
                            style = MaterialTheme.typography.bodySmall,
                            color = Amber800,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }

        item { AppFooterBadge(accentColor = Rose700) }
    }
}

private data class BmiVisual(
    val bg: Color,
    val border: Color,
    val textColor: Color,
    val category: String
)

@Composable
private fun CalculatorCard(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    tint: Color,
    iconTint: Color = tint,
    content: @Composable androidx.compose.foundation.layout.ColumnScope.() -> Unit
) {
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
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconTint,
                    modifier = Modifier.size(20.dp)
                )
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = tint
                )
            }
            content()
        }
    }
}

@Composable
private fun NumberField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = { next ->
            if (next.isEmpty() || next.matches(Regex("^\\d*\\.?\\d*$"))) {
                onValueChange(next)
            }
        },
        label = { Text(label, style = MaterialTheme.typography.labelSmall) },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
        shape = RoundedCornerShape(12.dp),
        modifier = modifier
    )
}

@Composable
private fun CalcResultColumn(
    label: String,
    value: String,
    labelColor: Color,
    valueColor: Color
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = labelColor
        )
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                color = valueColor
            )
        }
    }
}
