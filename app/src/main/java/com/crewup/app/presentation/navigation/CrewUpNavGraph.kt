package com.crewup.app.presentation.navigation

import androidx.compose.runtime.Composable
import com.crewup.app.presentation.screens.create.CreateEventScreen
import androidx.navigation.NavHostController
import com.crewup.app.presentation.screens.search.SearchScreen
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.crewup.app.presentation.screens.auth.LoginScreen
import com.crewup.app.presentation.screens.events.EventDetailScreen
import com.crewup.app.presentation.screens.home.HomeScreen
import com.crewup.app.presentation.screens.onboarding.OnboardingScreen
import com.crewup.app.presentation.screens.profile.ProfileScreen

@Composable
fun CrewUpNavGraph(
    navController: NavHostController,
    startDestination: String = Screen.Onboarding.route
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(route = Screen.Onboarding.route) {
            OnboardingScreen(
                onGetStarted = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Onboarding.route) { inclusive = true }
                    }
                }
            )
        }

        composable(route = Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }

        // ПЕРЕДАЕМ navController В НАШИ ГЛАВНЫЕ ЭКРАНЫ
        composable(route = Screen.Home.route) {
            HomeScreen(navController = navController)
        }


        composable(route = Screen.Create.route) {
            CreateEventScreen(navController = navController)
        }


        composable(route = Screen.Profile.route) {
            ProfileScreen(navController = navController)
        }


        composable(route = Screen.Search.route) {
            SearchScreen(navController = navController)
        }


        composable(route = Screen.Events.route) {
            EventDetailScreen(navController = navController)
        }
    }
}