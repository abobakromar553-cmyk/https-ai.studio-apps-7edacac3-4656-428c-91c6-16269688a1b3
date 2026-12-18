package com.example.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.FormatListBulleted
import androidx.compose.material.icons.rounded.MedicalInformation
import androidx.compose.material.icons.rounded.Print
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.NandaData
import com.example.data.NandaDiagnosis
import com.example.ui.components.AppFooterBadge
import com.example.ui.components.CarePlanActionsHelper
import com.example.ui.components.SectionHeader
import com.example.ui.components.SmallTagBadge
import com.example.ui.theme.Emerald100
import com.example.ui.theme.Emerald200
import com.example.ui.theme.Emerald50
import com.example.ui.theme.Emerald600
import com.example.ui.theme.Emerald700
import com.example.ui.theme.Emerald800
import com.example.ui.theme.Indigo100
import com.example.ui.theme.Indigo50
import com.example.ui.theme.Indigo800
import com.example.ui.theme.Medical100
import com.example.ui.theme.Medical50
import com.example.ui.theme.Medical600
import com.example.ui.theme.Medical800
import com.example.ui.theme.SkyCare100
import com.example.ui.theme.SkyCare50
import com.example.ui.theme.SkyCare800
import com.example.viewmodel.NursingUiState
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NandaGeneratorScreen(
    uiState: NursingUiState,
    onSearchChange: (String) -> Unit,
    onSelectSpecialty: (String) -> Unit,
    onSelectDiagnosis: (NandaDiagnosis) -> Unit,
    onGenerateCustom: () -> Boolean,
    onPatientNameChange: (String) -> Unit,
    onPatientBedChange: (String) -> Unit,
    onPatientNotesChange: (String) -> Unit,
    formatPlanText: () -> String,
    onShowMessage: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current
    val scope = rememberCoroutineScope()
    val filteredList = uiState.filteredNandaList
    var dropdownExpanded by remember { mutableStateOf(false) }
    var isExportingPdf by remember { mutableStateOf(false) }

    val msgCopied = stringResource(R.string.toast_plan_copied)
    val msgGenerated = stringResource(R.string.toast_plan_generated)
    val msgEnterCond = stringResource(R.string.toast_enter_condition)
    val msgCopyFailed = stringResource(R.string.toast_copy_failed)
    val msgPrintFailed = stringResource(R.string.toast_print_unavailable)
    val msgPdfSaved = stringResource(R.string.toast_pdf_saved)
    val msgPdfFailed = stringResource(R.string.toast_pdf_failed)

    val pdfCreateLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/pdf")
    ) { uri ->
        if (uri != null) {
            isExportingPdf = true
            scope.launch {
                val result = CarePlanActionsHelper.exportCarePlanToPdf(
                    context = context,
                    outputUri = uri,
                    plan = uiState.activeCarePlan,
                    patientName = uiState.patientName,
                    patientBed = uiState.patientBed,
                    patientNotes = uiState.patientNotes
                )
                isExportingPdf = false
                if (result.isSuccess) {
                    onShowMessage(msgPdfSaved)
                } else {
                    onShowMessage(msgPdfFailed)
                }
            }
        }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .widthIn(max = 960.dp),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                SectionHeader(
                    title = "مولّد الخطط التمريضية الذكي (NANDA)",
                    subtitle = "اختر من ${NandaData.diagnoses.size} تشخيص تمريضي أو اكتب أي مرض مخصص لتوليد خطة كاملة فوراً.",
                    icon = Icons.Rounded.AutoAwesome,
                    iconTint = Emerald600
                )
                SmallTagBadge(
                    text = "قاعدة البيانات: ${NandaData.diagnoses.size} تشخيص",
                    containerColor = Emerald50,
                    contentColor = Emerald700,
                    borderColor = Emerald200
                )
            }
        }

        // Search, Specialty Filters, Custom Generate, Dropdown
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
                    OutlinedTextField(
                        value = uiState.nandaSearchQuery,
                        onValueChange = onSearchChange,
                        placeholder = {
                            Text(
                                "ابحث باسم التشخيص أو المرض بالعربي أو الإنجليزي، أو اكتب حالة مخصصة...",
                                style = MaterialTheme.typography.bodySmall
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Rounded.Search,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Emerald600,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outline
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("ncp_search_input")
                    )

                    Button(
                        onClick = {
                            val ok = onGenerateCustom()
                            onShowMessage(if (ok) msgGenerated else msgEnterCond)
                        },
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Emerald600,
                            contentColor = Color.White
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp)
                            .testTag("generate_custom_ncp_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Bolt,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.size(6.dp))
                        Text(
                            text = "توليد خطة للحالة المكتوبة",
                            style = MaterialTheme.typography.labelLarge
                        )
                    }

                    // Specialty Filter Chips
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(NandaData.specialties) { spec ->
                            val selected = uiState.selectedNandaSpecialty == spec
                            FilterChip(
                                selected = selected,
                                onClick = { onSelectSpecialty(spec) },
                                label = {
                                    Text(
                                        text = spec,
                                        style = MaterialTheme.typography.labelMedium
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = Emerald600,
                                    selectedLabelColor = Color.White
                                ),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.heightIn(min = 48.dp)
                            )
                        }
                    }

                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                    Text(
                        text = "أو اختر مباشرة من قائمة التشخيصات (NANDA):",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    ExposedDropdownMenuBox(
                        expanded = dropdownExpanded,
                        onExpandedChange = { dropdownExpanded = it }
                    ) {
                        OutlinedTextField(
                            value = "-- اختر تشخيصاً (${filteredList.size} متاح) --",
                            onValueChange = {},
                            readOnly = true,
                            trailingIcon = {
                                ExposedDropdownMenuDefaults.TrailingIcon(expanded = dropdownExpanded)
                            },
                            shape = RoundedCornerShape(14.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Emerald600,
                                unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                                unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                        )
                        ExposedDropdownMenu(
                            expanded = dropdownExpanded,
                            onDismissRequest = { dropdownExpanded = false }
                        ) {
                            filteredList.take(40).forEach { item ->
                                DropdownMenuItem(
                                    text = {
                                        Column {
                                            Text(
                                                text = item.arTitle,
                                                style = MaterialTheme.typography.labelLarge
                                            )
                                            Text(
                                                text = "${item.enTitle} (${item.specialty})",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    },
                                    onClick = {
                                        onSelectDiagnosis(item)
                                        dropdownExpanded = false
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }

        // Active Generated Care Plan Card
        item {
            val plan = uiState.activeCarePlan
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, Emerald200),
                shadowElevation = 2.dp
            ) {
                Column {
                    // Header Banner
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(Emerald700, Medical600)
                                )
                            )
                            .padding(16.dp)
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.Top,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Text(
                                        text = plan.specialty,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = Emerald100
                                    )
                                    Text(
                                        text = "${plan.arTitle} (${plan.enTitle})",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = Color.White
                                    )
                                }
                                IconButton(
                                    onClick = {
                                        CarePlanActionsHelper.shareCarePlan(
                                            context = context,
                                            text = formatPlanText()
                                        )
                                    },
                                    modifier = Modifier.testTag("share_ncp_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Share,
                                        contentDescription = stringResource(R.string.cd_share_plan),
                                        tint = Color.White,
                                        modifier = Modifier.size(22.dp)
                                    )
                                }
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                PlanActionChip(
                                    label = stringResource(R.string.action_copy_short),
                                    icon = Icons.Rounded.ContentCopy,
                                    containerColor = Color.White.copy(alpha = 0.22f),
                                    contentColor = Color.White,
                                    onClick = {
                                        try {
                                            clipboard.setText(AnnotatedString(formatPlanText()))
                                            onShowMessage(msgCopied)
                                        } catch (_: Exception) {
                                            onShowMessage(msgCopyFailed)
                                        }
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("copy_ncp_button")
                                )
                                PlanActionChip(
                                    label = stringResource(R.string.action_print_short),
                                    icon = Icons.Rounded.Print,
                                    containerColor = Color.White.copy(alpha = 0.22f),
                                    contentColor = Color.White,
                                    onClick = {
                                        CarePlanActionsHelper.printCarePlan(
                                            context = context,
                                            plan = plan,
                                            patientName = uiState.patientName,
                                            patientBed = uiState.patientBed,
                                            patientNotes = uiState.patientNotes,
                                            onError = { onShowMessage(msgPrintFailed) }
                                        )
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("print_ncp_button")
                                )
                                PlanActionChip(
                                    label = stringResource(R.string.action_download_pdf),
                                    icon = Icons.Rounded.Download,
                                    containerColor = Color.White,
                                    contentColor = Emerald800,
                                    isLoading = isExportingPdf,
                                    onClick = {
                                        if (!isExportingPdf) {
                                            pdfCreateLauncher.launch(
                                                CarePlanActionsHelper.suggestedPdfFileName(plan)
                                            )
                                        }
                                    },
                                    modifier = Modifier
                                        .weight(1.2f)
                                        .testTag("download_pdf_button")
                                )
                            }
                        }
                    }

                    // Patient Info Fields
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(MaterialTheme.colorScheme.surfaceVariant)
                            .padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedTextField(
                                value = uiState.patientName,
                                onValueChange = onPatientNameChange,
                                label = { Text("اسم المريض", style = MaterialTheme.typography.labelSmall) },
                                singleLine = true,
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.weight(1f)
                            )
                            OutlinedTextField(
                                value = uiState.patientBed,
                                onValueChange = onPatientBedChange,
                                label = { Text("العمر / رقم السرير", style = MaterialTheme.typography.labelSmall) },
                                singleLine = true,
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.weight(1f)
                            )
                        }
                        OutlinedTextField(
                            value = uiState.patientNotes,
                            onValueChange = onPatientNotesChange,
                            label = { Text("ملاحظات إضافية", style = MaterialTheme.typography.labelSmall) },
                            singleLine = true,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                    // Plan Body
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // NANDA Diagnosis statement
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.MedicalInformation,
                                        contentDescription = null,
                                        tint = Emerald600,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(
                                        text = "التشخيص التمريضي (NANDA Diagnosis)",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                                    Text(
                                        text = plan.nandaStatement,
                                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                                        color = MaterialTheme.colorScheme.onSurface,
                                        textAlign = TextAlign.Start,
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                }
                            }
                        }

                        PlanSectionCard(
                            title = "1. التقييم (Assessment)",
                            body = plan.assessment,
                            containerColor = SkyCare50,
                            borderColor = SkyCare100,
                            titleColor = SkyCare800
                        )
                        PlanSectionCard(
                            title = "2. الأهداف المتوقعة (Expected Outcomes / Goals)",
                            body = plan.goals,
                            containerColor = Indigo50,
                            borderColor = Indigo100,
                            titleColor = Indigo800
                        )
                        PlanSectionCard(
                            title = "3. التدخلات التمريضية (Nursing Interventions)",
                            body = plan.interventions,
                            containerColor = Medical50,
                            borderColor = Medical100,
                            titleColor = Medical800
                        )
                        PlanSectionCard(
                            title = "4. التقييم النهائي (Evaluation)",
                            body = plan.evaluation,
                            containerColor = Emerald50,
                            borderColor = Emerald100,
                            titleColor = Emerald800
                        )
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(MaterialTheme.colorScheme.surfaceVariant)
                            .padding(vertical = 10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = stringResource(R.string.brand_footer),
                            style = MaterialTheme.typography.labelMedium,
                            color = Emerald700
                        )
                    }
                }
            }
        }

        // Available Diagnoses List
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surfaceVariant,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.FormatListBulleted,
                            contentDescription = null,
                            tint = Emerald600,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = "التشخيصات المتاحة",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    SmallTagBadge(
                        text = "${filteredList.size}",
                        containerColor = Emerald50,
                        contentColor = Emerald700,
                        borderColor = Emerald200
                    )
                }
            }
        }

        if (filteredList.isEmpty()) {
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Text(
                        text = "لا توجد نتائج مطابقة. اضغط زر \"توليد خطة للحالة المكتوبة\" بالأعلى لإنشاء خطة مخصصة فوراً!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(20.dp)
                    )
                }
            }
        } else {
            items(filteredList, key = { it.id }) { item ->
                val isSelected = uiState.activeCarePlan.id == item.id
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .clickable { onSelectDiagnosis(item) },
                    shape = RoundedCornerShape(16.dp),
                    color = if (isSelected) Emerald50 else MaterialTheme.colorScheme.surface,
                    border = BorderStroke(
                        width = if (isSelected) 1.5.dp else 1.dp,
                        color = if (isSelected) Emerald600 else MaterialTheme.colorScheme.outline
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = item.arTitle,
                            style = MaterialTheme.typography.titleSmall,
                            color = if (isSelected) Emerald800 else MaterialTheme.colorScheme.onSurface
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                                Text(
                                    text = item.enTitle,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            Spacer(modifier = Modifier.size(8.dp))
                            SmallTagBadge(
                                text = item.specialty,
                                containerColor = if (isSelected) Emerald100 else MaterialTheme.colorScheme.surfaceVariant,
                                contentColor = Emerald700
                            )
                        }
                    }
                }
            }
        }

        item { AppFooterBadge(accentColor = Emerald700) }
    }
}

@Composable
private fun PlanActionChip(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    containerColor: Color,
    contentColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    isLoading: Boolean = false
) {
    Surface(
        modifier = modifier
            .heightIn(min = 48.dp)
            .clip(RoundedCornerShape(12.dp))
            .clickable(enabled = !isLoading, onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        color = containerColor
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    color = contentColor,
                    strokeWidth = 2.dp,
                    modifier = Modifier.size(16.dp)
                )
            } else {
                Icon(
                    imageVector = icon,
                    contentDescription = label,
                    tint = contentColor,
                    modifier = Modifier.size(16.dp)
                )
            }
            Spacer(modifier = Modifier.size(5.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = contentColor,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun PlanSectionCard(
    title: String,
    body: String,
    containerColor: Color,
    borderColor: Color,
    titleColor: Color
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = containerColor,
        border = BorderStroke(1.dp, borderColor)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                color = titleColor
            )
            Text(
                text = body,
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFF1E293B)
            )
        }
    }
}
