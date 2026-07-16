package com.test.helloworldcompose.chapter2

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class ColumnTest {
    @Preview
    @Composable
    fun ColumnView() {
        Column {
            Text(
                text = "Hello,World!",
                style = MaterialTheme.typography.h6
            )
            Text("Jetpack Compose")
        }
    }

    @Preview
    @Composable
    fun ColumnView2() {
        Column (
            modifier = Modifier
                .border(1.dp, Color.Black)
        ){
            Text(
                text = "Hello,World!",
                style = MaterialTheme.typography.h6
            )
            Text("Jetpack Compose")
        }
    }

    @Preview
    @Composable
    fun ColumnView3() {
        Column (
            modifier = Modifier
                .border(1.dp, Color.Black)
                .size(150.dp),
            verticalArrangement = Arrangement.Center
        ){
            Text(
                text = "Hello,World!",
                style = MaterialTheme.typography.h6,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
            Text("Jetpack Compose")
        }
    }
}