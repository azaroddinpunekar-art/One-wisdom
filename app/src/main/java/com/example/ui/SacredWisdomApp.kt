package com.example.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmarks
import androidx.compose.material.icons.filled.Handshake
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Bookmarks
import androidx.compose.material.icons.outlined.Handshake
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.model.AppLanguage
import com.example.ui.components.LanguageTogglePill
import com.example.ui.screens.GuidanceScreen
import com.example.ui.screens.SavedScreen
import com.example.ui.screens.ScripturesScreen
import com.example.ui.screens.SimilaritiesScreen

const val ROUTE_GUIDANCE = "guidance"
const val ROUTE_SCRIPTURES = "scriptures"
const val ROUTE_SIMILARITIES = "similarities"
const val ROUTE_SAVED = "saved"

private data class NavDestinationItem(
  val route: String,
  val labelEn: String,
  val labelHi: String,
  val selectedIcon: ImageVector,
  val unselectedIcon: ImageVector,
)

private val navDestinations =
  listOf(
    NavDestinationItem(
      route = ROUTE_GUIDANCE,
      labelEn = "Guidance",
      labelHi = "मार्गदर्शन",
      selectedIcon = Icons.Filled.AutoAwesome,
      unselectedIcon = Icons.Outlined.AutoAwesome,
    ),
    NavDestinationItem(
      route = ROUTE_SCRIPTURES,
      labelEn = "Scriptures",
      labelHi = "धर्मग्रंथ",
      selectedIcon = Icons.Filled.MenuBook,
      unselectedIcon = Icons.Outlined.MenuBook,
    ),
    NavDestinationItem(
      route = ROUTE_SIMILARITIES,
      labelEn = "Humanity",
      labelHi = "समानताएँ",
      selectedIcon = Icons.Filled.Handshake,
      unselectedIcon = Icons.Outlined.Handshake,
    ),
    NavDestinationItem(
      route = ROUTE_SAVED,
      labelEn = "Saved",
      labelHi = "सहेजे गए",
      selectedIcon = Icons.Filled.Bookmarks,
      unselectedIcon = Icons.Outlined.Bookmarks,
    ),
  )

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SacredWisdomApp(viewModel: SacredWisdomViewModel = viewModel()) {
  val navController = rememberNavController()
  val navBackStackEntry by navController.currentBackStackEntryAsState()
  val currentRoute = navBackStackEntry?.destination?.route ?: ROUTE_GUIDANCE

  val language by viewModel.language.collectAsStateWithLifecycle()
  val questionInput by viewModel.questionInput.collectAsStateWithLifecycle()
  val guidanceState by viewModel.guidanceState.collectAsStateWithLifecycle()
  val selectedScripture by viewModel.selectedScripture.collectAsStateWithLifecycle()
  val selectedTopicFilter by viewModel.selectedTopicFilter.collectAsStateWithLifecycle()
  val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
  val bookmarkedVerseIds by viewModel.bookmarkedVerseIds.collectAsStateWithLifecycle()
  val bookmarkedSimilarityIds by viewModel.bookmarkedSimilarityIds.collectAsStateWithLifecycle()
  val savedReflections by viewModel.savedReflections.collectAsStateWithLifecycle()

  fun navigateTo(route: String) {
    navController.navigate(route) {
      popUpTo(navController.graph.findStartDestination().id) { saveState = true }
      launchSingleTop = true
      restoreState = true
    }
  }

  BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
    val useNavRail = maxWidth >= 600.dp

    Scaffold(
      contentWindowInsets = WindowInsets.safeDrawing,
      topBar = {
        TopAppBar(
          title = {
            Text(
              text =
                if (language == AppLanguage.HINDI) "पावन ज्ञान • Sacred Wisdom"
                else "Sacred Wisdom",
              style = MaterialTheme.typography.titleLarge,
              fontWeight = FontWeight.SemiBold,
            )
          },
          actions = {
            LanguageTogglePill(
              language = language,
              onToggle = viewModel::toggleLanguage,
              modifier = Modifier.padding(end = 12.dp),
            )
          },
          colors =
            TopAppBarDefaults.topAppBarColors(
              containerColor = MaterialTheme.colorScheme.background,
              titleContentColor = MaterialTheme.colorScheme.onBackground,
            ),
        )
      },
      bottomBar = {
        if (!useNavRail) {
          NavigationBar(
            windowInsets = WindowInsets.navigationBars,
            containerColor = MaterialTheme.colorScheme.surface,
          ) {
            navDestinations.forEach { item ->
              val selected = currentRoute == item.route
              val label = if (language == AppLanguage.HINDI) item.labelHi else item.labelEn
              NavigationBarItem(
                selected = selected,
                onClick = { navigateTo(item.route) },
                icon = {
                  Icon(
                    imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                    contentDescription = label,
                  )
                },
                label = { Text(text = label, maxLines = 1) },
                modifier = Modifier.testTag("nav_${item.route}"),
              )
            }
          }
        }
      },
    ) { innerPadding ->
      Row(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
        if (useNavRail) {
          NavigationRail(containerColor = MaterialTheme.colorScheme.surface) {
            navDestinations.forEach { item ->
              val selected = currentRoute == item.route
              val label = if (language == AppLanguage.HINDI) item.labelHi else item.labelEn
              NavigationRailItem(
                selected = selected,
                onClick = { navigateTo(item.route) },
                icon = {
                  Icon(
                    imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                    contentDescription = label,
                  )
                },
                label = { Text(text = label, maxLines = 1) },
                modifier = Modifier.testTag("rail_${item.route}"),
              )
            }
          }
        }

        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
          NavHost(
            navController = navController,
            startDestination = ROUTE_GUIDANCE,
            modifier = Modifier.widthIn(max = 860.dp).fillMaxSize(),
          ) {
            composable(ROUTE_GUIDANCE) {
              GuidanceScreen(
                language = language,
                questionInput = questionInput,
                guidanceState = guidanceState,
                bookmarkedVerseIds = bookmarkedVerseIds,
                onQuestionChange = viewModel::updateQuestionInput,
                onAskQuestion = viewModel::askSituation,
                onClearGuidance = viewModel::clearGuidance,
                onToggleVerseBookmark = viewModel::toggleVerseBookmark,
                onSaveReflection = viewModel::saveCurrentReflection,
              )
            }
            composable(ROUTE_SCRIPTURES) {
              ScripturesScreen(
                language = language,
                allVerses = viewModel.allVerses,
                selectedScripture = selectedScripture,
                selectedTopic = selectedTopicFilter,
                searchQuery = searchQuery,
                bookmarkedVerseIds = bookmarkedVerseIds,
                onSelectScripture = viewModel::selectScripture,
                onSelectTopic = viewModel::selectTopicFilter,
                onSearchQueryChange = viewModel::updateSearchQuery,
                onToggleBookmark = viewModel::toggleVerseBookmark,
              )
            }
            composable(ROUTE_SIMILARITIES) {
              SimilaritiesScreen(
                language = language,
                similarities = viewModel.similarities,
                bookmarkedSimilarityIds = bookmarkedSimilarityIds,
                bookmarkedVerseIds = bookmarkedVerseIds,
                onToggleSimilarityBookmark = viewModel::toggleSimilarityBookmark,
                onToggleVerseBookmark = viewModel::toggleVerseBookmark,
              )
            }
            composable(ROUTE_SAVED) {
              SavedScreen(
                language = language,
                savedReflections = savedReflections,
                bookmarkedVerses = viewModel.allVerses.filter { it.id in bookmarkedVerseIds },
                bookmarkedSimilarities =
                  viewModel.similarities.filter { it.id in bookmarkedSimilarityIds },
                bookmarkedVerseIds = bookmarkedVerseIds,
                onDeleteReflection = viewModel::deleteSavedReflection,
                onToggleVerseBookmark = viewModel::toggleVerseBookmark,
                onToggleSimilarityBookmark = viewModel::toggleSimilarityBookmark,
                onNavigateToGuidance = { navigateTo(ROUTE_GUIDANCE) },
              )
            }
          }
        }
      }
    }
  }
}
