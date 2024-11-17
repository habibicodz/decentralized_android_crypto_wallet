package com.habibicodz.decentralizedwallet.ui.navigation


sealed class AppScreen(val route: String) {
    data object SplashScreen: AppScreen("splash")
    data object CreateWalletScreen: AppScreen("create_wallet")
    data object WalletScreen: AppScreen("wallet")
    data object SettingsScreen: AppScreen("settings")
}
