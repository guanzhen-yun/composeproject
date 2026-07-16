package com.test.helloworldcompose.chapter2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

class SpacerTest {
    @Preview
    @Composable
    fun SpacerView() {
        Row {
            Box(
                Modifier
                    .size(100.dp)
                    .background(Color.Red)
            )
            Spacer(Modifier.width(20.dp))
            Box(
                Modifier
                    .size(100.dp)
                    .background(Color.Magenta)
            )
            Spacer(Modifier.weight(1f))
            Box(
                Modifier
                    .size(100.dp)
                    .background(Color.Black)
            )
        }
    }

    @Composable
    fun WidthSpacer(
        value: Dp
    ) = Spacer(Modifier.width(value))

    @Composable
    fun HeightSpacer(
        value: Dp
    ) = Spacer(Modifier.height(value))

    @Preview
    @Composable
    fun SpacerView2() {
        Row {
            Button(onClick = { /*TODO*/ }) {

            }
            WidthSpacer(value = 10.dp)
            Text("")
        }
    }
}