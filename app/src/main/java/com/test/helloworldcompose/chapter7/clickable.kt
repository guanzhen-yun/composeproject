package com.test.helloworldcompose.chapter7

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
@Composable
fun ClickDemo() {
    val TAG = "ClickDemo"
    var enableState by remember {
        mutableStateOf<Boolean>(true)
    }
    Box(modifier = Modifier
        .size(200.dp)
        .background(Color.Green)
        .clickable(enabled = enableState) {
            Log.d(TAG, "发生单击操作了~")
        }
    )
}
