package com.habibicodz.decentralizedwallet.ui.activities

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AlertDialogDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.window.SecureFlagPolicy
import androidx.core.view.WindowInsetsControllerCompat
import androidx.lifecycle.ViewModelProvider
import com.habibicodz.decentralizedwallet.R
import com.habibicodz.decentralizedwallet.ui.theme.background
import com.habibicodz.decentralizedwallet.ui.theme.descriptionOnBackground
import com.habibicodz.decentralizedwallet.ui.theme.onBackground
import com.habibicodz.decentralizedwallet.ui.theme.primary
import com.habibicodz.decentralizedwallet.ui.theme.textOnBackground
import com.habibicodz.decentralizedwallet.viewmodels.CreateWalletViewModel
import com.habibicodz.decentralizedwallet.viewmodels.WalletCreateStatus

class CreateWalletActivity : ComponentActivity() {
    private lateinit var mViewModel: CreateWalletViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mViewModel = ViewModelProvider(this)[CreateWalletViewModel::class.java]

        setContent {
            val windowInsetsController = remember {
                WindowInsetsControllerCompat(window, window.decorView)
            }

            val walletCreateStatus by mViewModel.progressStatus.collectAsState()

            LaunchedEffect(true) {
                window.statusBarColor = background.toArgb()
                window.navigationBarColor = background.toArgb()
                windowInsetsController.isAppearanceLightStatusBars = false
                windowInsetsController.isAppearanceLightNavigationBars = false

                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    window.isStatusBarContrastEnforced = false
                    window.isNavigationBarContrastEnforced = false
                }
            }


            Scaffold(
                containerColor = background
            ) { innerPadding ->
                if (walletCreateStatus != null) {
                    when (walletCreateStatus) {
                        WalletCreateStatus.Asking -> {
                            AlertDialog(onDismissRequest = {
                                mViewModel.stopWalletCreation()
                            }, confirmButton = {
                                OutlinedButton(onClick = { mViewModel.startWalletCreation() }) {
                                    Text(
                                        text = "Generate", color = Color.Black, fontSize = 16.sp
                                    )
                                }
                            }, title = {
                                Text(
                                    text = "Generate Secure Wallet",
                                    color = Color.Black,
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            },

                                text = {
                                    Text(
                                        modifier = Modifier,
                                        text = "This will generate a secure completely random bitcoin address for you",
                                        color = descriptionOnBackground,
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Normal
                                    )
                                }
                            )
                        }

                        WalletCreateStatus.Creating -> {
                            GeneratingDialog()
                        }

                        WalletCreateStatus.Created -> {
                            CongratsDialog()
                        }

                        else -> {

                        }
                    }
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
                            colorFilter = ColorFilter.tint(color = primary),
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
                            text = "Create wallet"
                        ) {
                            mViewModel.askWalletCreate()
                        }

                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(backgroundColor = 0xFFFFFFFF)
@Composable
fun CongratsDialog() {
    AlertDialog(
        onDismissRequest = { }, properties = DialogProperties(
            dismissOnBackPress = false,
            dismissOnClickOutside = false,
            securePolicy = SecureFlagPolicy.SecureOn
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = Color.White,
                    shape = AlertDialogDefaults.shape
                )
                .padding(20.dp)
        ) {
            Text(
                text = "Congrats",
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                color = Color.Black
            )
            Text(
                modifier = Modifier.padding(top = 20.dp),
                text = "You have success created your wallet",
                fontWeight = FontWeight.Normal,
                fontSize = 18.sp,
                color = descriptionOnBackground
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(backgroundColor = 0xFFFFFFFF)
@Composable
fun GeneratingDialog() {
    AlertDialog(
        onDismissRequest = { }, properties = DialogProperties(
            dismissOnBackPress = false,
            dismissOnClickOutside = false,
            securePolicy = SecureFlagPolicy.SecureOn
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = Color.White,
                    shape = AlertDialogDefaults.shape
                )
                .padding(20.dp)
        ) {
            Text(
                text = "Generating...",
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                color = Color.Black
            )
        }
    }
}

@Composable
fun WalletButton(
    modifier: Modifier = Modifier, text: String = "Sample", onClick: ((Unit) -> Unit)? = null
) {
    TextButton(modifier = modifier
        .border(
            width = 3.dp, shape = RoundedCornerShape(15.dp), color = onBackground
        )
        .background(Color.Transparent), onClick = { onClick?.invoke(Unit) }) {
        Column(
            modifier = Modifier.padding(10.dp)
        ) {
            Row(modifier = Modifier.fillMaxWidth()) {
                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .background(color = Color(0xFF1487FA), shape = RoundedCornerShape(20.dp))
                        .padding(10.dp)
                ) {
                    Image(
                        modifier = Modifier
                            .fillMaxSize()
                            .align(Alignment.Center),
                        painter = painterResource(id = R.drawable.ic_launcher_icon),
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
}