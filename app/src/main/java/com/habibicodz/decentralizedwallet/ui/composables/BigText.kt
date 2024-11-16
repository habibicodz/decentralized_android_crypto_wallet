package com.habibicodz.decentralizedwallet.ui.composables

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun BigText(modifier: Modifier, text: String = "Sample") {
    Text(modifier = modifier, text = text, fontWeight = FontWeight.Bold, fontSize = 42.sp)
}