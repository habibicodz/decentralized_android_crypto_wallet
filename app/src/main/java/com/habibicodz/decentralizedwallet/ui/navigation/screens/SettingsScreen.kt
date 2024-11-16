package com.habibicodz.decentralizedwallet.ui.navigation.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.habibicodz.decentralizedwallet.ui.composables.BigText
import com.habibicodz.decentralizedwallet.ui.navigation.AppScreen

@Composable
fun SettingsScreen () {
    Scaffold { innerPadding ->
        Box (
            modifier = Modifier.padding(innerPadding)
        ) {
            BigText(modifier = Modifier, text = "Splash Screen")
        }
    }
}