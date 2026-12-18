package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Calculate
import androidx.compose.material.icons.outlined.ChildCare
import androidx.compose.material.icons.outlined.EscalatorWarning
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MedicalServices
import androidx.compose.material.icons.outlined.MonitorHeart
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.ChildCare
import androidx.compose.material.icons.rounded.EscalatorWarning
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.MedicalServices
import androidx.compose.material.icons.rounded.MonitorHeart
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.R
import com.example.data.AppTab
import com.example.ui.screens.CalculatorsScreen
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.GeneralNursingScreen
import com.example.ui.screens.NandaGeneratorScreen
import com.example.ui.screens.NicuScreen
import com.example.ui.screens.PediatricsScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.screens.SurgeryScreen
import com.example.ui.theme.Emerald100
import com.example.ui.theme.Emerald50
import com.example.ui.theme.Emerald700
import com.example.ui.theme.Medical50
import com.example.ui.theme.Medical600
import com.example.ui.theme.Medical700
import com.example.ui.theme.SkyCare600
import com.example.ui.theme.Slate900
import com.example.viewmodel.MainViewModel
import kotlinx.coroutines.launch

@Composable
fun AlMajdApp(
    viewModel: MainViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val showToast: (String) -> Unit = { msg ->
        scope.launch {
            snackbarHostState.currentSnackbarData?.dismiss()
            snackbarHostState.showSnackbar(msg)
        }
    }

    // Return to Dashboard when pressing back from any secondary tab
    BackHandler(enabled = uiState.activeTab != AppTab.DASHBOARD) {
        viewModel.selectTab(AppTab.DASHBOARD)
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isExpandedScreen = maxWidth >= 840.dp
        val primaryBottomTabs = remember {
            listOf(AppTab.DASHBOARD, AppTab.NCP, AppTab.SURGERY, AppTab.NICU, AppTab.CALCULATORS)
        }

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = MaterialTheme.colorScheme.background,
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = {
                SnackbarHost(hostState = snackbarHostState) { data ->
                    Snackbar(
                        snackbarData = data,
                        containerColor = Slate900,
                        contentColor = Color.White,
                        shape = RoundedCornerShape(14.dp)
                    )
                }
            },
            topBar = {
                AlMajdTopHeader(
                    activeTab = uiState.activeTab,
                    showCompactStrip = !isExpandedScreen,
                    onSelectTab = viewModel::selectTab
                )
            },
            bottomBar = {
                if (!isExpandedScreen) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface,
                        tonalElevation = 4.dp,
                        windowInsets = WindowInsets.navigationBars
                    ) {
                        primaryBottomTabs.forEach { tab ->
                            val selected = uiState.activeTab == tab
                            NavigationBarItem(
                                selected = selected,
                                onClick = { viewModel.selectTab(tab) },
                                icon = {
                                    Icon(
                                        imageVector = tabIcon(tab, selected),
                                        contentDescription = tab.fullLabel
                                    )
                                },
                                label = {
                                    Text(
                                        text = tab.shortLabel,
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                                        ),
                                        maxLines = 1
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = Medical700,
                                    selectedTextColor = Medical700,
                                    indicatorColor = Medical50,
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                ),
                                modifier = Modifier.testTag("bottom_nav_${tab.name.lowercase()}")
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (isExpandedScreen) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface,
                        modifier = Modifier.fillMaxHeight()
                    ) {
                        Spacer(modifier = Modifier.size(8.dp))
                        AppTab.entries.forEach { tab ->
                            val selected = uiState.activeTab == tab
                            NavigationRailItem(
                                selected = selected,
                                onClick = { viewModel.selectTab(tab) },
                                icon = {
                                    Icon(
                                        imageVector = tabIcon(tab, selected),
                                        contentDescription = tab.fullLabel
                                    )
                                },
                                label = {
                                    Text(
                                        text = tab.shortLabel,
                                        style = MaterialTheme.typography.labelSmall,
                                        maxLines = 1
                                    )
                                },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = Medical700,
                                    selectedTextColor = Medical700,
                                    indicatorColor = Medical50
                                )
                            )
                        }
                    }
                    VerticalDivider(color = MaterialTheme.colorScheme.outline)
                }

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    contentAlignment = Alignment.TopCenter
                ) {
                    Crossfade(
                        targetState = uiState.activeTab,
                        animationSpec = tween(durationMillis = 220),
                        label = "tab_crossfade"
                    ) { tab ->
                        when (tab) {
                            AppTab.DASHBOARD -> DashboardScreen(
                                uiState = uiState,
                                onNavigate = viewModel::selectTab,
                                onSelectVitalGroup = viewModel::selectVitalGroup
                            )
                            AppTab.NCP -> NandaGeneratorScreen(
                                uiState = uiState,
                                onSearchChange = viewModel::updateNandaSearch,
                                onSelectSpecialty = viewModel::selectNandaSpecialty,
                                onSelectDiagnosis = viewModel::selectNandaDiagnosis,
                                onGenerateCustom = viewModel::generateCustomCarePlan,
                                onPatientNameChange = viewModel::updatePatientName,
                                onPatientBedChange = viewModel::updatePatientBed,
                                onPatientNotesChange = viewModel::updatePatientNotes,
                                formatPlanText = viewModel::formatCurrentPlanText,
                                onShowMessage = showToast
                            )
                            AppTab.SURGERY -> SurgeryScreen(
                                uiState = uiState,
                                onSearchChange = viewModel::updateSurgerySearch
                            )
                            AppTab.NICU -> NicuScreen(
                                uiState = uiState,
                                onSetApgar = viewModel::setApgarScore,
                                onResetApgar = viewModel::resetApgar
                            )
                            AppTab.PEDIATRICS -> PediatricsScreen(
                                uiState = uiState,
                                onToggleMilestone = viewModel::toggleMilestone
                            )
                            AppTab.GENERAL -> GeneralNursingScreen()
                            AppTab.CALCULATORS -> CalculatorsScreen(
                                uiState = uiState,
                                onDoseWeightChange = viewModel::updateDoseWeight,
                                onDoseMgKgChange = viewModel::updateDoseMgKg,
                                onDoseConcMgChange = viewModel::updateDoseConcMg,
                                onDoseConcMlChange = viewModel::updateDoseConcMl,
                                onIvVolumeChange = viewModel::updateIvVolume,
                                onIvHoursChange = viewModel::updateIvHours,
                                onIvDropFactorChange = viewModel::updateIvDropFactor,
                                onBmiWeightChange = viewModel::updateBmiWeight,
                                onBmiHeightChange = viewModel::updateBmiHeight,
                                onSelectKramerZone = viewModel::selectKramerZone
                            )
                            AppTab.QUIZ -> QuizScreen(
                                uiState = uiState,
                                onSelectAnswer = viewModel::selectQuizAnswer,
                                onResetQuiz = viewModel::resetQuiz
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AlMajdTopHeader(
    activeTab: AppTab,
    showCompactStrip: Boolean,
    onSelectTab: (AppTab) -> Unit
) {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 2.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .windowInsetsPadding(WindowInsets.statusBars)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onSelectTab(AppTab.DASHBOARD) }
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(RoundedCornerShape(13.dp))
                        .background(
                            Brush.linearGradient(colors = listOf(Medical600, SkyCare600))
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.MonitorHeart,
                        contentDescription = stringResource(R.string.cd_brand_logo),
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(R.string.app_name),
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = stringResource(R.string.app_subtitle),
                        style = MaterialTheme.typography.labelSmall,
                        color = Medical700,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            // Scrollable quick tab strip exposing ALL 8 sections on phones
            if (showCompactStrip) {
                LazyRow(
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 10.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(AppTab.entries) { tab ->
                        val isActive = activeTab == tab
                        val isNcpHighlight = tab == AppTab.NCP && !isActive
                        Surface(
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .clickable { onSelectTab(tab) }
                                .testTag("top_tab_${tab.name.lowercase()}"),
                            shape = RoundedCornerShape(12.dp),
                            color = when {
                                isActive -> Medical600
                                isNcpHighlight -> Emerald50
                                else -> MaterialTheme.colorScheme.surfaceVariant
                            },
                            border = if (isNcpHighlight) BorderStroke(1.dp, Emerald100) else null
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = tabIcon(tab, isActive),
                                    contentDescription = null,
                                    tint = when {
                                        isActive -> Color.White
                                        isNcpHighlight -> Emerald700
                                        else -> MaterialTheme.colorScheme.onSurfaceVariant
                                    },
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = tab.fullLabel,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = when {
                                        isActive -> Color.White
                                        isNcpHighlight -> Emerald700
                                        else -> MaterialTheme.colorScheme.onSurfaceVariant
                                    },
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }
            }
            HorizontalDivider(color = MaterialTheme.colorScheme.outline)
        }
    }
}

private fun tabIcon(tab: AppTab, selected: Boolean): ImageVector = when (tab) {
    AppTab.DASHBOARD -> if (selected) Icons.Rounded.Home else Icons.Outlined.Home
    AppTab.NCP -> if (selected) Icons.Rounded.AutoAwesome else Icons.Outlined.AutoAwesome
    AppTab.SURGERY -> if (selected) Icons.Rounded.MedicalServices else Icons.Outlined.MedicalServices
    AppTab.NICU -> if (selected) Icons.Rounded.ChildCare else Icons.Outlined.ChildCare
    AppTab.PEDIATRICS -> if (selected) Icons.Rounded.EscalatorWarning else Icons.Outlined.EscalatorWarning
    AppTab.GENERAL -> if (selected) Icons.Rounded.MonitorHeart else Icons.Outlined.MonitorHeart
    AppTab.CALCULATORS -> if (selected) Icons.Rounded.Calculate else Icons.Outlined.Calculate
    AppTab.QUIZ -> if (selected) Icons.Rounded.School else Icons.Outlined.School
}
