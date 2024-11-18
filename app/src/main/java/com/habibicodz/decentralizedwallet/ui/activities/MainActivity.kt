package com.habibicodz.decentralizedwallet.ui.activities

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.toArgb
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.WindowInsetsControllerCompat
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.compose.rememberNavController
import com.habibicodz.decentralizedwallet.ui.navigation.AppNavigation
import com.habibicodz.decentralizedwallet.ui.theme.DecentralizedWalletTheme
import com.habibicodz.decentralizedwallet.ui.theme.background
import com.habibicodz.decentralizedwallet.viewmodels.AppViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    private lateinit var mViewModel: AppViewModel
    private lateinit var windowInsetsController: WindowInsetsControllerCompat

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val splashScreen = installSplashScreen()
        mViewModel = ViewModelProvider(this)[AppViewModel::class.java]

        setContent {
            val navController = rememberNavController()
            val coroutineScope = rememberCoroutineScope()
            var splashScreenDelay = true
            LaunchedEffect(true) {
                coroutineScope.launch {
                    delay(1000)
                    splashScreenDelay = false
                }

                splashScreen.setKeepOnScreenCondition {
                    splashScreenDelay
                }
            }

            DecentralizedWalletTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                ) {
                    AppNavigation(
                        navController = navController,
                        appViewModel = mViewModel
                    )
                }
            }
        }
    }
}