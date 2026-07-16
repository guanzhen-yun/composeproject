package com.test.helloworldcompose.chapter6

import androidx.compose.animation.core.ExperimentalTransitionApi
import androidx.compose.animation.core.Transition
import androidx.compose.animation.core.createChildTransition
import androidx.compose.animation.core.updateTransition
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.material.Button
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.HideImage
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.tooling.preview.Preview

enum class DialerState { DialerMinimized, NumberPad }

@Composable
fun DialerButton(isVisibleTransition: Transition<Boolean>) {
    IconButton(onClick = { /*TODO*/ }) {
        Icon(Icons.Rounded.Favorite, contentDescription = "", modifier = Modifier.alpha(if (isVisibleTransition.targetState) 1.0f else 0.0f ))
    }
}

@Composable
fun NumberPad(isVisibleTransition: Transition<Boolean>) {
    IconButton(onClick = { /*TODO*/ }) {
        Icon(Icons.Rounded.HideImage, contentDescription = "", modifier = Modifier.alpha(if (isVisibleTransition.targetState) 1.0f else 0.0f ))
    }
}

@OptIn(ExperimentalTransitionApi::class)
@Composable
fun Dialer(dialerState: DialerState) {
    val transition = updateTransition(dialerState)
    Box {
        NumberPad(
            transition.createChildTransition {
                it == DialerState.NumberPad
            }
        )

        DialerButton(
            transition.createChildTransition {
                it == DialerState.DialerMinimized
            }
        )
    }
}

@Preview
@Composable
fun createChildTransitionDemo() {
    var state: DialerState by remember { mutableStateOf(DialerState.NumberPad)  }
    Column {
        Dialer(dialerState = state)

        Button(onClick = { state = if (state == DialerState.NumberPad) DialerState.DialerMinimized else DialerState.NumberPad }) {
            Text("Click")
        }
    }
}