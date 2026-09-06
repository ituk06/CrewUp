package com.crewup.app.presentation.navigation

sealed class Screen(val route: String) {
    object Onboarding : Screen("onboarding")
    object Login : Screen("login")
    object Home : Screen("home")
    object Search : Screen("search")
    object Create : Screen("create")
    object Events : Screen("events")
    object Profile : Screen("profile")
    object EventDetail : Screen("event_detail")
}