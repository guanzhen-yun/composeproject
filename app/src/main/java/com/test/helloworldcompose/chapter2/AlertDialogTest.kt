package com.test.helloworldcompose.chapter2

import androidx.compose.material.AlertDialog
import androidx.compose.material.Text
import androidx.compose.material.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.tooling.preview.Preview

class AlertDialogTest {
    @Preview
    @Composable
    fun AlertDialogView() {
        val openDialog = remember {
            mutableStateOf(true)
        }
        if (openDialog.value) {
            AlertDialog(
                onDismissRequest = {
                    openDialog.value = false
                },
                title = {
                    Text(text = "开启位置服务")
                },
                text = {
                    Text(
                        "这将意味着，我们会给您提供精准的位置服务，并且您将接受关于您订阅的位置信息。"
                    )
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            openDialog.value = false
                        }
                    ) {
                        Text("同意")
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = {
                            openDialog.value = false
                        }
                    ) {
                        Text("取消")
                    }
                }
            )
        }
    }
}