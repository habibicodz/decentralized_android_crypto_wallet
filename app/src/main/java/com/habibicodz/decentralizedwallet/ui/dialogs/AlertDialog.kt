package com.habibicodz.decentralizedwallet.ui.dialogs

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.ripple.rememberRipple
import androidx.compose.material3.AlertDialogDefaults
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.window.SecureFlagPolicy
import com.habibicodz.decentralizedwallet.ui.theme.descriptionOnBackground
import com.habibicodz.decentralizedwallet.ui.theme.onBackground
import com.habibicodz.decentralizedwallet.ui.theme.rippleColor
import com.habibicodz.decentralizedwallet.ui.theme.textOnBackground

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
                    color = onBackground,
                    shape = AlertDialogDefaults.shape
                )
                .padding(20.dp)
        ) {
            iconId?.let {
                Image(
                    modifier = Modifier.size(50.dp).align(Alignment.CenterHorizontally),
                    colorFilter = ColorFilter.tint(textOnBackground),
                    painter = painterResource(iconId),
                    contentDescription = "Alert Icon",
                )
            }

            title?.let {
                Text(
                    text = title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp,
                    color = textOnBackground
                )
            }

            description?.let {
                Text(
                    modifier = Modifier.padding(top = 10.dp, bottom = 10.dp),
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
                        .padding(top = if (description != null) 0.dp else 30.dp)
                ) {
                    Spacer(modifier = Modifier.weight(1f))
                    negativeButtonTitle?.let {
                        ClickableText(
                            text = "Cancel",
                            onClick = {
                                onNegativeClicked?.invoke(Unit)
                            }
                        )
                    }

                    positiveButtonTitle?.let {
                        Spacer(
                            modifier = Modifier
                                .padding(
                                    start = 10.dp
                                )
                        )

                        ClickableText(
                            modifier.align(Alignment.CenterVertically),
                            text = positiveButtonTitle,
                            onClick = {
                                onPositiveClicked?.invoke(Unit)
                            },
                            backgroundColor = rippleColor
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ClickableText(
    modifier: Modifier = Modifier,
    text: String,
    onClick: ((Unit) -> Unit),
    backgroundColor: Color = Color(0x00000000),
    textColor: Color = textOnBackground
) {
    Text(
        modifier = modifier
            .clip(shape = ButtonDefaults.textShape)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = rememberRipple(color = rippleColor),
                enabled = true,
                onClick = {
                    onClick.invoke(Unit)
                })
            .background(color = backgroundColor)
            .padding(ButtonDefaults.TextButtonContentPadding),
        text = text, color = textColor, fontSize = 16.sp, fontWeight = FontWeight.Normal
    )
}