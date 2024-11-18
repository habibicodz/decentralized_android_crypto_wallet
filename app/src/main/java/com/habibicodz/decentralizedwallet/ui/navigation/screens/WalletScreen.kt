package com.habibicodz.decentralizedwallet.ui.navigation.screens

import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.habibicodz.decentralizedwallet.R
import com.habibicodz.decentralizedwallet.ui.dialogs.AlertDialog
import com.habibicodz.decentralizedwallet.ui.navigation.AppScreen
import com.habibicodz.decentralizedwallet.ui.theme.background
import com.habibicodz.decentralizedwallet.ui.theme.textOnBackground
import com.habibicodz.decentralizedwallet.viewmodels.WalletViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WalletScreen(
    navController: NavHostController
) {
    val context: Context = LocalContext.current
    val mViewModel: WalletViewModel = viewModel()
    val showPrivateKey by mViewModel.showPrivateKey.collectAsState()
    val showPublicKey by mViewModel.showPublicKey.collectAsState()

    val scope = rememberCoroutineScope()

    Scaffold(
        containerColor = background,
        topBar = {
            TopAppBar(
                title = { Text(text = "Wallet", color = textOnBackground, fontWeight = FontWeight.Normal, fontSize = 34.sp) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = background),
                actions = {
                    IconButton(onClick = { navController.navigate(AppScreen.SettingsScreen.route) }) {
                        Image(
                            modifier = Modifier.size(34.dp),
                            painter = painterResource(id = R.drawable.settings_icon),
                            contentDescription = "Settings Button",
                            colorFilter = ColorFilter.tint(textOnBackground)
                        )
                    }
                }
            )
        },
    ) { innerPadding ->
        if (showPrivateKey != null) {
            AlertDialog(
                modifier = Modifier,
                iconId = R.drawable.key_icon,
                description = showPrivateKey,
                negativeButtonTitle = "Cancel",
                onNegativeClicked = {
                    mViewModel.hidePrivateKey()
                }
            )
        }

        if (showPublicKey != null) {
            AlertDialog(
                modifier = Modifier,
                iconId = R.drawable.public_icon,
                description = showPublicKey,
                negativeButtonTitle = "Cancel",
                onNegativeClicked = {
                    mViewModel.hidePublicKey()
                }
            )
        }

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(10.dp)
        ) {
            WalletButton(
                modifier = Modifier.align(Alignment.CenterHorizontally),
                text = "Private Key",
                icon = R.drawable.key_icon,
                iconTint = Color(0xFFBE3F3F),
                onClick = {
                    mViewModel.showPrivateKey()
                }
            )

            WalletButton(
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(top = 20.dp),
                text = "Public Key",
                icon = R.drawable.public_icon,
                iconTint = Color(0xFF297DC5),
                onClick = {
                    mViewModel.showPublicKey()
                }
            )
        }
    }
}