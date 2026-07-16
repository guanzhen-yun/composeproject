package com.test.helloworldcompose.chapter2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties

class DialogTest {

//    @Preview
    @Composable
    fun DialogView() {
        Dialog(
            onDismissRequest = { },
            properties = DialogProperties(
                usePlatformDefaultWidth = false
            )
        ) {
           Surface(
               modifier = Modifier.fillMaxSize(),
               color = Color.Gray
           ) {
               Text("Hello World")
           }
        }
    }

    @Preview
    @Composable
    fun DialogView2() {
        val openDialog = remember {
            mutableStateOf(true)
        }
        val dialogWidth = 200.dp
        val dialogHeight = 50.dp
        if (openDialog.value) {
            Dialog(
                onDismissRequest = { openDialog.value = false }
            ) {
                Box(Modifier.size(dialogWidth, dialogHeight).background(Color.White))
            }
        }
    }
}