package com.test.helloworldcompose.chapter9

import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FlowLayoutDemo() {
    FlowRow(modifier = Modifier.width(200.dp)) {
        Text(text = "AAAAAAAAA")
        Spacer(modifier = Modifier.width(3.dp))
        Text(text = "BBBBBB")
        Spacer(modifier = Modifier.width(3.dp))
        Text(text = "CCCCCCCC")
        Spacer(modifier = Modifier.width(3.dp))
        Text(text = "DDDDDDDDDDDDDDDDD")
        Spacer(modifier = Modifier.width(3.dp))
        Text(text = "EEE")
        Spacer(modifier = Modifier.width(3.dp))
        Text(text = "FFFFFF")
    }

//    FlowColumn {
//
//    }
}