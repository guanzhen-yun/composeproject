package com.test.helloworldcompose.chapter7

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.forEachGesture
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview
@Composable
fun awaitPointerEvent() {
    Box (
        Modifier
            .size(200.dp)
            .background(Color.Red)
            .pointerInput(Unit) {
                forEachGesture {
                    awaitPointerEventScope {
                        var event = awaitPointerEvent()
                        Log.d(TAG, "x: ${event.changes[0].position.x}, y: ${event.changes[0].position.y}")
                    }
                }
            }
    )
}