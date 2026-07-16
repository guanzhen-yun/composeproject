package com.test.helloworldcompose.chapter7

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.consumeDownChange
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview
@Composable
fun ConsumeDemo() {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .fillMaxSize()
            .pointerInput(Unit) {
                awaitPointerEventScope {
                    var event = awaitPointerEvent(PointerEventPass.Initial)
                    Log.d(TAG, "first layer, downChange: ${event.changes[0].consumed.downChange}")
                }
            }
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(400.dp)
                .background(Color.Blue)
                .pointerInput(Unit) {
                    awaitPointerEventScope {
                        var event = awaitPointerEvent(PointerEventPass.Final)
                        Log.d(TAG, "second layer, downChange: ${event.changes[0].consumed.downChange}")
                    }
                }
        ) {
            Box(
                modifier = Modifier
                    .size(200.dp)
                    .background(Color.Green)
                    .pointerInput(Unit) {
                        awaitPointerEventScope {
                            var event = awaitPointerEvent()
                            event.changes[0].consumeDownChange()
                            Log.d(TAG, "third layer, downChange: ${event.changes[0].consumed.downChange}")
                        }
                    }
            )
        }
    }
}