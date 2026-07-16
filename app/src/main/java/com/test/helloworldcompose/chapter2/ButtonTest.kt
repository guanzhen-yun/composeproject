package com.test.helloworldcompose.chapter2

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.ExtendedFloatingActionButton
import androidx.compose.material.FloatingActionButton
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.test.helloworldcompose.R

class ButtonTest {
    @Preview
    @Composable
    fun ButtonTestView() {
        Button (
            onClick = {}
        ) {
            Text("确认")
        }
    }

    @Preview
    @Composable
    fun ButtonTestView2() {
        Button (
            onClick = {}
        ) {
            Icon(
                imageVector = Icons.Filled.Done,
                contentDescription = stringResource(R.string.description),
                modifier = Modifier.size(ButtonDefaults.IconSize)
            )
            Spacer(Modifier.size(ButtonDefaults.IconSpacing))
            Text("确认")
        }
    }

    @Preview
    @Composable
    fun ButtonTestView3() {
        val interactionSource = remember {
            MutableInteractionSource()
        }
        val pressState = interactionSource.collectIsPressedAsState()
        val borderColor = if (pressState.value) Color.Green else Color.White

        Button(
            onClick = {},
            border = BorderStroke(2.dp, color = borderColor),
            interactionSource = interactionSource
        ) {
            Text("Long Press")
        }
    }

    @Preview
    @Composable
    fun IconButtonTestView() {
        IconButton(
            onClick = { }
        ) {
            Icon(Icons.Filled.Favorite, contentDescription = stringResource(R.string.description))
        }
    }

    @Preview
    @Composable
    fun FloatingActionButtonView() {
         FloatingActionButton(
             onClick = {}
         ) {
             Icon(Icons.Filled.ArrowUpward, contentDescription = stringResource(R.string.description))
         }
    }

    @Preview
    @Composable
    fun ExtendedFloatingActionButtonView() {
        ExtendedFloatingActionButton(
            icon = { Icon(Icons.Filled.Favorite, contentDescription = null)},
            text = { Text("添加到我喜欢的")},
            onClick = { })
    }
}