package com.habibicodz.decentralizedwallet.ui.navigation.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.habibicodz.decentralizedwallet.R
import com.habibicodz.decentralizedwallet.ui.navigation.AppScreen
import com.habibicodz.decentralizedwallet.ui.theme.Primary
import com.habibicodz.decentralizedwallet.ui.theme.background
import com.habibicodz.decentralizedwallet.utils.PreferenceUtil
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun SplashScreen(
    navController: NavHostController
) {
    val coroutineScope = rememberCoroutineScope()
    val context = LocalContext.current

    LaunchedEffect(true) {
        coroutineScope.launch {
            delay(1000)
            val isWalletCreated = PreferenceUtil.getPrivateKey(context.applicationContext) != null
            navController.navigate(if (isWalletCreated) AppScreen.WalletScreen.route else AppScreen.CreateWalletScreen.route) {
                popUpTo(navController.graph.id) {
                    inclusive = true
                }
            }
        }
    }

    Scaffold(
        containerColor = background
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Column(
                modifier = Modifier
                    .align(Alignment.Center)
            ) {
                SplashLogo()
            }
        }
    }
}


@Composable
fun SplashLogo() {
    Image(
        modifier = Modifier.size(150.dp),
        painter = painterResource(id = R.drawable.ic_launcher_icon),
        contentDescription = "App Logo",
        colorFilter = ColorFilter.tint(color = Primary)
    )
}