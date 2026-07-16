package com.test.helloworldcompose.chapter7

import android.util.Log
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun CombinedClickDemo() {
    var enableState by remember {
        mutableStateOf<Boolean>(true)
    }

    Box(modifier = Modifier
        .size(200.dp)
        .background(Color.Green)
        .combinedClickable(
            enabled = enableState,
            onLongClick = {
                Log.d("CombinedClickDemo", "发生长按点击操作了~")
            },
            onDoubleClick = {
                Log.d("CombinedClickDemo", "发生双击操作了~")
            },
            onClick = {
                Log.d("CombinedClickDemo", "发生单击操作了~")
            }
        )
    )
}