package com.habibicodz.decentralizedwallet.ui.composables

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.habibicodz.decentralizedwallet.ui.theme.textOnBackground

@Composable
fun AppBarTitle(modifier: Modifier = Modifier, title: String, color: Color = textOnBackground) {
    Text(
        modifier = modifier,
        text = title,
        fontWeight = FontWeight.Normal,
        fontSize = 30.sp,
        color = color
    )
}