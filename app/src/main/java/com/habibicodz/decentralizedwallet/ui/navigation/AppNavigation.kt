package com.habibicodz.decentralizedwallet.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.habibicodz.decentralizedwallet.ui.navigation.screens.CreateWalletScreen
import com.habibicodz.decentralizedwallet.ui.navigation.screens.SettingsScreen
import com.habibicodz.decentralizedwallet.ui.navigation.screens.SplashScreen
import com.habibicodz.decentralizedwallet.viewmodels.AppViewModel


@Composable
fun AppNavigation(
    navController: NavHostController,
    appViewModel: AppViewModel
) {
    NavHost(
        navController = navController,
        startDestination = AppScreen.SplashScreen.route
    ) {
        composable(AppScreen.SplashScreen.route) {
            SplashScreen(navController)
        }

        composable(AppScreen.CreateWalletScreen.route) {
            CreateWalletScreen()
        }

        composable(AppScreen.SettingsScreen.route) {
            SettingsScreen()
        }
    }
}