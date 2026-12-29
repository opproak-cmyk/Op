package com.example

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.Crossfade
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Build
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.Public
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.AppTab
import com.example.model.DetailSheetContent
import com.example.model.SearchResultItem
import com.example.model.TipsSubTab
import com.example.ui.MainViewModel
import com.example.ui.screens.AddChecklistTaskDialog
import com.example.ui.screens.DetailModalSheet
import com.example.ui.screens.EssentialsScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.OnlineWorksScreen
import com.example.ui.screens.SearchOverlay
import com.example.ui.screens.TipsAndChecklistScreen
import com.example.ui.theme.GharNirmanTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GharNirmanTheme {
                GharNirmanApp()
            }
        }
    }
}

private data class NavItemSpec(
    val tab: AppTab,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val navItems = listOf(
    NavItemSpec(AppTab.HOME, R.string.nav_home, Icons.Rounded.Home, Icons.Outlined.Home),
    NavItemSpec(AppTab.ESSENTIALS, R.string.nav_essentials, Icons.Rounded.Build, Icons.Outlined.Build),
    NavItemSpec(AppTab.ONLINE, R.string.nav_online, Icons.Rounded.Public, Icons.Outlined.Public),
    NavItemSpec(AppTab.TIPS, R.string.nav_tips, Icons.Rounded.Lightbulb, Icons.Outlined.Lightbulb)
)

@Composable
fun GharNirmanApp(
    viewModel: MainViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    val openExternalUrl: (String) -> Unit = { url ->
        runCatching {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            context.startActivity(intent)
        }.onFailure {
            Toast.makeText(context, "वेबसाइट खोल्न सकिएन।", Toast.LENGTH_SHORT).show()
        }
    }

    // Back press on non-home tab returns cleanly to Home
    BackHandler(enabled = !uiState.isSearchOpen && uiState.activeDetailSheet == null && uiState.currentTab != AppTab.HOME) {
        viewModel.selectTab(AppTab.HOME)
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 600.dp

        Scaffold(
            containerColor = MaterialTheme.colorScheme.background,
            contentWindowInsets = WindowInsets.safeDrawing,
            bottomBar = {
                if (!useRail && !uiState.isSearchOpen) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface,
                        tonalElevation = 3.dp,
                        windowInsets = WindowInsets.navigationBars
                    ) {
                        navItems.forEach { item ->
                            val selected = uiState.currentTab == item.tab
                            val label = stringResource(item.labelRes)
                            NavigationBarItem(
                                selected = selected,
                                onClick = { viewModel.selectTab(item.tab) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                        contentDescription = label
                                    )
                                },
                                label = { Text(label, maxLines = 1) },
                                modifier = Modifier.testTag("nav_${item.tab.route}")
                            )
                        }
                    }
                }
            },
            floatingActionButton = {
                AnimatedVisibility(
                    visible = !uiState.isSearchOpen &&
                        uiState.currentTab == AppTab.TIPS &&
                        uiState.tipsSubTab == TipsSubTab.CHECKLIST,
                    enter = fadeIn(),
                    exit = fadeOut()
                ) {
                    FloatingActionButton(
                        onClick = { viewModel.setAddTaskDialogVisible(true) },
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.testTag("fab_add_task")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Add,
                            contentDescription = stringResource(R.string.cd_add_task)
                        )
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useRail && !uiState.isSearchOpen) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface,
                        modifier = Modifier.fillMaxHeight()
                    ) {
                        navItems.forEach { item ->
                            val selected = uiState.currentTab == item.tab
                            val label = stringResource(item.labelRes)
                            NavigationRailItem(
                                selected = selected,
                                onClick = { viewModel.selectTab(item.tab) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                        contentDescription = label
                                    )
                                },
                                label = { Text(label, maxLines = 1) },
                                modifier = Modifier.testTag("rail_${item.tab.route}")
                            )
                        }
                    }
                }

                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.TopCenter
                ) {
                    Crossfade(
                        targetState = uiState.currentTab,
                        modifier = Modifier
                            .fillMaxSize()
                            .widthIn(max = 720.dp),
                        label = "tab_crossfade"
                    ) { tab ->
                        when (tab) {
                            AppTab.HOME -> HomeScreen(
                                uiState = uiState,
                                onOpenSearch = viewModel::openSearch,
                                onOpenEssentials = viewModel::openEssentials,
                                onOpenTab = viewModel::selectTab,
                                onOpenTips = viewModel::openTips,
                                onTipClick = { viewModel.showDetail(DetailSheetContent.Tip(it)) }
                            )

                            AppTab.ESSENTIALS -> EssentialsScreen(
                                uiState = uiState,
                                onSelectSubTab = viewModel::selectEssentialsSubTab,
                                onMaterialClick = { viewModel.showDetail(DetailSheetContent.Material(it)) },
                                onDocumentClick = { viewModel.showDetail(DetailSheetContent.Document(it)) },
                                onToggleBookmark = viewModel::toggleBookmark,
                                onUpdateCalculator = { area, unit, floors, tier ->
                                    viewModel.updateCalculator(area, unit, floors, tier)
                                }
                            )

                            AppTab.ONLINE -> OnlineWorksScreen(
                                uiState = uiState,
                                onStepClick = { viewModel.showDetail(DetailSheetContent.Step(it)) },
                                onServiceClick = { viewModel.showDetail(DetailSheetContent.OnlineService(it)) },
                                onOpenUrl = openExternalUrl
                            )

                            AppTab.TIPS -> TipsAndChecklistScreen(
                                uiState = uiState,
                                onSelectSubTab = viewModel::selectTipsSubTab,
                                onSelectCategory = viewModel::selectTipCategory,
                                onToggleBookmarkedFilter = viewModel::toggleBookmarkedTipsFilter,
                                onToggleBookmark = viewModel::toggleBookmark,
                                onTipClick = { viewModel.showDetail(DetailSheetContent.Tip(it)) },
                                onToggleTask = viewModel::toggleTask,
                                onDeleteCustomTask = viewModel::deleteCustomTask,
                                onResetChecklist = viewModel::resetChecklist,
                                onOpenAddTaskDialog = { viewModel.setAddTaskDialogVisible(true) }
                            )
                        }
                    }
                }
            }
        }

        // Full-screen Search Overlay
        if (uiState.isSearchOpen) {
            SearchOverlay(
                query = uiState.searchQuery,
                results = uiState.searchResults,
                onQueryChange = viewModel::updateSearchQuery,
                onSelectResult = { res ->
                    viewModel.closeSearch()
                    when (res) {
                        is SearchResultItem.MaterialResult ->
                            viewModel.showDetail(DetailSheetContent.Material(res.item))
                        is SearchResultItem.DocumentResult ->
                            viewModel.showDetail(DetailSheetContent.Document(res.item))
                        is SearchResultItem.OnlineResult ->
                            viewModel.showDetail(DetailSheetContent.OnlineService(res.item))
                        is SearchResultItem.TipResult ->
                            viewModel.showDetail(DetailSheetContent.Tip(res.item))
                    }
                },
                onClose = viewModel::closeSearch
            )
        }

        // Detail Bottom Sheet
        uiState.activeDetailSheet?.let { detail ->
            DetailModalSheet(
                content = detail,
                bookmarkedIds = uiState.bookmarkedIds,
                onToggleBookmark = viewModel::toggleBookmark,
                onOpenUrl = openExternalUrl,
                onDismiss = viewModel::dismissDetail
            )
        }

        // Add Custom Checklist Task Dialog
        if (uiState.showAddTaskDialog) {
            AddChecklistTaskDialog(
                onAdd = viewModel::addCustomTask,
                onDismiss = { viewModel.setAddTaskDialogVisible(false) }
            )
        }
    }
}
