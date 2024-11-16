package com.habibicodz.decentralizedwallet.ui.dialogs

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialogDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.window.SecureFlagPolicy
import com.habibicodz.decentralizedwallet.ui.theme.descriptionOnBackground

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AlertDialog(
    modifier: Modifier = Modifier,
    @DrawableRes iconId: Int? = null,
    title: String? = null,
    description: String? = null,
    cancellable: Boolean = true,
    onDismissRequest: ((Unit) -> Unit)? = null,
    positiveButtonTitle: String? = null,
    negativeButtonTitle: String? = null,
    onPositiveClicked: ((Unit) -> Unit)? = null,
    onNegativeClicked: ((Unit) -> Unit)? = null
) {
    androidx.compose.material3.AlertDialog(
        modifier = modifier,
        onDismissRequest = { if (cancellable) onDismissRequest?.invoke(Unit) },
        properties = DialogProperties(
            dismissOnBackPress = cancellable,
            dismissOnClickOutside = cancellable,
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
            iconId?.let {
                Icon(
                    painter = painterResource(iconId),
                    contentDescription = "ALERT_DIALOG_ICON"
                )
            }

            title?.let {
                Text(
                    text = title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp,
                    color = Color.Black
                )
            }

            description?.let {
                Text(
                    modifier = Modifier.padding(top = 20.dp),
                    text = description,
                    fontWeight = FontWeight.Normal,
                    fontSize = 18.sp,
                    color = descriptionOnBackground
                )
            }

            if (positiveButtonTitle != null || negativeButtonTitle != null) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 30.dp)
                ) {
                    Spacer(modifier = Modifier.weight(1f))

                    negativeButtonTitle?.let {
                        OutlinedButton(
                            onClick = {
                                onNegativeClicked?.invoke(Unit)
                            }
                        ) {
                            Text(
                                text = negativeButtonTitle, color = Color.Black, fontSize = 16.sp
                            )
                        }
                    }

                    positiveButtonTitle?.let {
                        Spacer(
                            modifier = Modifier
                                .padding (
                                    start = 10.dp
                                )
                        )
                        ElevatedButton(
                            onClick = {
                                onPositiveClicked?.invoke(Unit)
                            }
                        ) {
                            Text(
                                text = positiveButtonTitle, color = Color.Black, fontSize = 16.sp
                            )
                        }
                    }
                }
            }
        }
    }
}