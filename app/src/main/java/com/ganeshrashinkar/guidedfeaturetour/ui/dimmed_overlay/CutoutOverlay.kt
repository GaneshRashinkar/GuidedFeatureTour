package com.ganeshrashinkar.guidedfeaturetour.ui.dimmed_overlay

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp

@Composable
fun CutoutOverlay(holeRect: Rect, onDismiss:()-> Unit) {
    Box(modifier = Modifier
        .fillMaxSize()
        .graphicsLayer{
            compositingStrategy= CompositingStrategy.Offscreen
        }
        //not needed currently
//        .pointerInput(Unit){
//            detectTapGestures { onDismiss() }
//        }
    ){
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawRect(color = Color.Black.copy(0.6f))

            drawRoundRect(
                color = Color.Transparent,
                topLeft = holeRect.topLeft,
                size = holeRect.size,
                cornerRadius= CornerRadius(15.dp.toPx()),
                blendMode = BlendMode.Clear
            )
        }
    }
}