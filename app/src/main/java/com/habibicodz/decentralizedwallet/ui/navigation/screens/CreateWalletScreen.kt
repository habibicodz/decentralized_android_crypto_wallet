package com.habibicodz.decentralizedwallet.ui.navigation.screens

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.ripple.rememberRipple
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.habibicodz.decentralizedwallet.R
import com.habibicodz.decentralizedwallet.ui.dialogs.AlertDialog
import com.habibicodz.decentralizedwallet.ui.navigation.AppScreen
import com.habibicodz.decentralizedwallet.ui.theme.Primary
import com.habibicodz.decentralizedwallet.ui.theme.background
import com.habibicodz.decentralizedwallet.ui.theme.descriptionOnBackground
import com.habibicodz.decentralizedwallet.ui.theme.onBackground
import com.habibicodz.decentralizedwallet.ui.theme.textOnBackground
import com.habibicodz.decentralizedwallet.viewmodels.CreateWalletViewModel
import com.habibicodz.decentralizedwallet.viewmodels.UiEvent
import com.habibicodz.decentralizedwallet.viewmodels.WalletCreateStatus

@Composable
fun CreateWalletScreen(
    navHostController: NavHostController
) {
    val mViewModel: CreateWalletViewModel = viewModel()
    val walletCreateStatus by mViewModel.progressStatus.collectAsState()


    LaunchedEffect(true) {
        mViewModel.channel.collect {
            if (it == UiEvent.WalletCreated) {
                navHostController.navigate(AppScreen.WalletScreen.route) {
                    popUpTo(navHostController.graph.id) {
                        inclusive = true
                    }
                }
            }
        }
    }

    Scaffold(
        containerColor = background
    ) { innerPadding ->
        if (walletCreateStatus != null) {
            AlertDialog(modifier = Modifier,
                title = when (walletCreateStatus) {
                    WalletCreateStatus.Asking -> "Generate Wallet?"
                    WalletCreateStatus.Creating -> "Generating..."
                    WalletCreateStatus.Created -> null
                    else -> null
                },

                description = when (walletCreateStatus) {
                    WalletCreateStatus.Asking -> null
                    WalletCreateStatus.Creating -> "Please wait while generating your wallet"
                    WalletCreateStatus.Created -> "Wallet Generated Successfully"
                    else -> null
                },
                cancellable = (walletCreateStatus == WalletCreateStatus.Asking),
                onDismissRequest = { mViewModel.cancelWalletCreation() },
                positiveButtonTitle = if (walletCreateStatus == WalletCreateStatus.Asking) "Generate" else null,
                negativeButtonTitle = if (walletCreateStatus == WalletCreateStatus.Asking) "Cancel" else null,
                onPositiveClicked = if (walletCreateStatus == WalletCreateStatus.Asking) {
                    {
//                        mViewModel.startWalletCreation()
                        mViewModel.generateBip39Wallet();
                    }
                } else {
                    null
                },
                onNegativeClicked = if (walletCreateStatus == WalletCreateStatus.Asking) {
                    {
                        mViewModel.cancelWalletCreation()
                    }
                } else {
                    null
                })
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                Image(
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .padding(top = 100.dp)
                        .fillMaxWidth()
                        .height(200.dp),
                    painter = painterResource(id = R.drawable.ic_launcher_icon),
                    colorFilter = ColorFilter.tint(color = Primary),
                    contentDescription = "Wallet Icon"
                )

                Text(
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .padding(top = 30.dp),
                    text = "Add new Wallet",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Text(
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .padding(top = 10.dp, start = 50.dp, end = 50.dp),
                    text = "You can create a new wallet or connect existing one",
                    color = descriptionOnBackground,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Normal,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.weight(1f))

                WalletButton(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 30.dp, start = 20.dp, end = 20.dp),
                    icon = R.drawable.ic_launcher_icon,
                    iconTint = Color(0xFF1487FA),
                    text = "Create wallet"
                ) {
                    mViewModel.askWalletCreate()
                }

                Spacer(modifier = Modifier.weight(1f))
            }
        }
    }
}

@Composable
fun WalletButton(
    modifier: Modifier = Modifier,
    @DrawableRes icon: Int,
    iconTint: Color = textOnBackground,
    text: String = "Sample",
    onClick: ((Unit) -> Unit)? = null
) {

    Column(
        modifier = modifier
            .border(
                width = 3.dp,
                shape = RoundedCornerShape(15.dp),
                color = onBackground
            )
            .background(
                Color.Transparent
            )
            .clip(shape = RoundedCornerShape(15.dp))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = rememberRipple(color = Color.White),
                enabled = true,
                onClick = { onClick?.invoke(Unit) }
            )
            .padding(20.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .background(color = iconTint, shape = RoundedCornerShape(20.dp))
                    .padding(10.dp)
            ) {
                Image(
                    modifier = Modifier
                        .fillMaxSize()
                        .align(Alignment.Center),
                    painter = painterResource(id = icon),
                    contentDescription = "Wallet icon",
                    colorFilter = ColorFilter.tint(color = Color(0xFFFFFFFF))
                )
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 10.dp)
        ) {
            Text(
                text = text, color = textOnBackground, fontSize = 20.sp
            )
        }
    }
}