package com.habibicodz.decentralizedwallet.ui.activities

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowInsetsControllerCompat
import com.habibicodz.decentralizedwallet.R
import com.habibicodz.decentralizedwallet.ui.theme.background
import com.habibicodz.decentralizedwallet.ui.theme.primary
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@SuppressLint("CustomSplashScreen")
class SplashScreen : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val windowInsetsController = remember {
                WindowInsetsControllerCompat(window, window.decorView)
            }

            val coroutineScope = rememberCoroutineScope()

            LaunchedEffect(true) {
                window.statusBarColor = background.toArgb()
                window.navigationBarColor = background.toArgb()
                windowInsetsController.isAppearanceLightStatusBars = false
                windowInsetsController.isAppearanceLightNavigationBars = false

                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    window.isStatusBarContrastEnforced = false
                    window.isNavigationBarContrastEnforced = false
                }

                coroutineScope.launch {
                    delay(1000)

                    startActivity(Intent(this@SplashScreen, CreateWalletActivity::class.java))
                    finish()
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
    }
}


@Composable
fun SplashLogo() {
    Image(
        modifier = Modifier.size(150.dp),
        painter = painterResource(id = R.drawable.ic_launcher_icon),
        contentDescription = "App Logo",
        colorFilter = ColorFilter.tint(color = primary)
    )
}