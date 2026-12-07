package com.example.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.SportsEsports
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.localization.EnglishStrings
import com.example.localization.LocalAreStrings
import com.example.localization.PersianStrings
import com.example.model.SkillId
import com.example.ui.components.AreBottomNavBar
import com.example.ui.components.FloatingStarsBackdrop
import com.example.ui.components.NavTabItem
import com.example.ui.screens.ExploreScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.IntroFlowScreen
import com.example.ui.screens.MissionPlayScreen
import com.example.ui.screens.OnboardingScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.SkillWorldScreen
import com.example.ui.screens.TrophiesScreen
import com.example.ui.theme.AreTheme
import com.example.viewmodel.AreViewModel

object AreRoutes {
    const val HOME = "home"
    const val EXPLORE = "explore"
    const val MY_SKILLS = "my_skills"
    const val TROPHIES = "trophies"
    const val PROFILE = "profile"
    const val SETTINGS = "settings"
    const val WORLD = "world/{skillId}"
    const val MISSION = "mission/{missionId}"

    fun world(skillId: SkillId) = "world/${skillId.id}"
    fun mission(missionId: String) = "mission/$missionId"
}

@Composable
fun AreApp(viewModel: AreViewModel) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val isPersian = state.profile.isPersian
    val strings = if (isPersian) PersianStrings else EnglishStrings
    val layoutDirection = if (isPersian) LayoutDirection.Rtl else LayoutDirection.Ltr

    CompositionLocalProvider(
        LocalAreStrings provides strings,
        LocalLayoutDirection provides layoutDirection
    ) {
        AreTheme(
            darkTheme = state.profile.isDarkTheme,
            isPersian = isPersian
        ) {
            if (!state.isLoaded) {
                Box(modifier = Modifier.fillMaxSize()) {
                    FloatingStarsBackdrop()
                }
                return@AreTheme
            }

            when {
                !state.profile.hasSeenIntro -> {
                    IntroFlowScreen(
                        isPersian = isPersian,
                        onToggleLanguage = { viewModel.setLanguage(!isPersian) },
                        onFinishIntro = { viewModel.markIntroSeen() }
                    )
                }

                !state.profile.hasCompletedOnboarding -> {
                    OnboardingScreen(
                        initialSelected = state.selectedSkills,
                        initialDailyMinutes = state.profile.dailyGoalMinutes,
                        onComplete = { skills, mins -> viewModel.finishOnboarding(skills, mins) },
                        onSkip = { viewModel.skipOnboarding() }
                    )
                }

                else -> {
                    val navController = rememberNavController()
                    val backStackEntry by navController.currentBackStackEntryAsState()
                    val currentRoute = backStackEntry?.destination?.route ?: AreRoutes.HOME
                    val snackbarHostState = remember { SnackbarHostState() }

                    LaunchedEffect(state.transientToast) {
                        val msg = state.transientToast
                        if (msg != null) {
                            snackbarHostState.showSnackbar(msg)
                            viewModel.clearMessage()
                        }
                    }

                    val tabItems = listOf(
                        NavTabItem(
                            route = AreRoutes.HOME,
                            label = strings.navHome,
                            icon = Icons.Outlined.Home,
                            selectedIcon = Icons.Rounded.Home,
                            testTag = "nav_home"
                        ),
                        NavTabItem(
                            route = AreRoutes.EXPLORE,
                            label = strings.navExplore,
                            icon = Icons.Outlined.Explore,
                            selectedIcon = Icons.Rounded.Explore,
                            testTag = "nav_explore"
                        ),
                        NavTabItem(
                            route = AreRoutes.MY_SKILLS,
                            label = strings.navMySkills,
                            icon = Icons.Outlined.SportsEsports,
                            selectedIcon = Icons.Rounded.SportsEsports,
                            testTag = "nav_my_skills"
                        ),
                        NavTabItem(
                            route = AreRoutes.TROPHIES,
                            label = strings.navTrophies,
                            icon = Icons.Outlined.EmojiEvents,
                            selectedIcon = Icons.Rounded.EmojiEvents,
                            testTag = "nav_trophies"
                        ),
                        NavTabItem(
                            route = AreRoutes.PROFILE,
                            label = strings.navProfile,
                            icon = Icons.Outlined.Person,
                            selectedIcon = Icons.Rounded.Person,
                            testTag = "nav_profile"
                        )
                    )

                    val showBottomBar = currentRoute in setOf(
                        AreRoutes.HOME,
                        AreRoutes.EXPLORE,
                        AreRoutes.MY_SKILLS,
                        AreRoutes.TROPHIES,
                        AreRoutes.PROFILE
                    )

                    Scaffold(
                        snackbarHost = { SnackbarHost(snackbarHostState) },
                        bottomBar = {
                            if (showBottomBar) {
                                AreBottomNavBar(
                                    items = tabItems,
                                    currentRoute = currentRoute,
                                    onSelect = { target ->
                                        navController.navigate(target) {
                                            popUpTo(AreRoutes.HOME) { saveState = true }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    }
                                )
                            }
                        }
                    ) { innerPadding ->
                        NavHost(
                            navController = navController,
                            startDestination = AreRoutes.HOME
                        ) {
                            composable(AreRoutes.HOME) {
                                HomeScreen(
                                    state = state,
                                    onOpenWorld = { skillId ->
                                        navController.navigate(AreRoutes.world(skillId))
                                    },
                                    onStartDailyChallenge = { missionId ->
                                        navController.navigate(AreRoutes.mission(missionId))
                                    },
                                    onOpenExplore = {
                                        navController.navigate(AreRoutes.EXPLORE) {
                                            popUpTo(AreRoutes.HOME) { saveState = true }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    },
                                    contentPadding = innerPadding
                                )
                            }

                            composable(AreRoutes.EXPLORE) {
                                ExploreScreen(
                                    state = state,
                                    onlyMySkills = false,
                                    onToggleSkill = { viewModel.toggleSkill(it) },
                                    onOpenWorld = { navController.navigate(AreRoutes.world(it)) },
                                    onSwitchToExplore = {},
                                    contentPadding = innerPadding
                                )
                            }

                            composable(AreRoutes.MY_SKILLS) {
                                ExploreScreen(
                                    state = state,
                                    onlyMySkills = true,
                                    onToggleSkill = { viewModel.toggleSkill(it) },
                                    onOpenWorld = { navController.navigate(AreRoutes.world(it)) },
                                    onSwitchToExplore = {
                                        navController.navigate(AreRoutes.EXPLORE) {
                                            popUpTo(AreRoutes.HOME) { saveState = true }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    },
                                    contentPadding = innerPadding
                                )
                            }

                            composable(AreRoutes.TROPHIES) {
                                TrophiesScreen(
                                    state = state,
                                    contentPadding = innerPadding
                                )
                            }

                            composable(AreRoutes.PROFILE) {
                                ProfileScreen(
                                    state = state,
                                    onUpdateNickname = { viewModel.setNickname(it) },
                                    onSelectEvolution = { viewModel.selectEvolutionStage(it) },
                                    onSelectAccessory = { viewModel.selectAccessory(it) },
                                    onOpenSettings = { navController.navigate(AreRoutes.SETTINGS) },
                                    contentPadding = innerPadding
                                )
                            }

                            composable(
                                route = AreRoutes.WORLD,
                                arguments = listOf(navArgument("skillId") { type = NavType.StringType })
                            ) { entry ->
                                val sid = SkillId.fromId(entry.arguments?.getString("skillId") ?: "")
                                SkillWorldScreen(
                                    skillId = sid,
                                    state = state,
                                    onBack = { navController.popBackStack() },
                                    onStartMission = { mId ->
                                        navController.navigate(AreRoutes.mission(mId))
                                    }
                                )
                            }

                            composable(
                                route = AreRoutes.MISSION,
                                arguments = listOf(navArgument("missionId") { type = NavType.StringType })
                            ) { entry ->
                                val mId = entry.arguments?.getString("missionId") ?: ""
                                MissionPlayScreen(
                                    missionId = mId,
                                    state = state,
                                    onClose = { navController.popBackStack() },
                                    onSubmitSuccess = { mission, stars, note ->
                                        viewModel.completeMission(mission, stars, note)
                                    },
                                    onDismissCelebration = { viewModel.dismissCelebration() }
                                )
                            }

                            composable(AreRoutes.SETTINGS) {
                                SettingsScreen(
                                    state = state,
                                    onBack = { navController.popBackStack() },
                                    onSetLanguage = { viewModel.setLanguage(it) },
                                    onSetDarkTheme = { viewModel.setDarkTheme(it) },
                                    onSetSound = { viewModel.setSoundEnabled(it) },
                                    onSetMusic = { viewModel.setMusicEnabled(it) },
                                    onSetDailyGoal = { viewModel.setDailyGoal(it) },
                                    onExportJson = { viewModel.exportBackup() },
                                    onImportJson = { raw, ok, err -> viewModel.importBackup(raw, ok, err) },
                                    onShowMessage = { viewModel.showMessage(it) },
                                    onReplayIntro = { viewModel.replayIntro() },
                                    onResetProgress = { viewModel.resetProgress() }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
