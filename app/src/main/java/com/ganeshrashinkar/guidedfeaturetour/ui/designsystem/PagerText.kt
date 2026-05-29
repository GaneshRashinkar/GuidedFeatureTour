package com.ganeshrashinkar.guidedfeaturetour.ui.designsystem

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.ganeshrashinkar.guidedfeaturetour.ui.theme.TextPrimary
import com.ganeshrashinkar.guidedfeaturetour.ui.theme.TextSecondary

@Composable
fun PagerText(text:String,isSelected:Boolean,modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text=text,
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.labelLarge,
            color = if(isSelected) TextPrimary else TextSecondary,
        )
        Spacer(Modifier.height(4.dp))
        HorizontalDivider(
            thickness = 2.dp,
            color = if(isSelected) TextPrimary else Color.Transparent
        )
    }
}