package com.test.helloworldcompose.chapter2

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.DropdownMenu
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.ListItem
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

data class Options(val text: String)

class LiebiaoTest {

    @Preview
    @Composable
    fun MenuView() {
        val menuItemList = listOf(Options("添加好友"), Options("更换背景"), Options("隐私协议"))
        Menu2(options = menuItemList, true) {
        }
    }

    @OptIn(ExperimentalMaterialApi::class)
    @Composable
    fun Menu(
        options: List<Options>,
        expanded: Boolean,
        onDismissRequest: () -> Unit
    ) {
        val expandedStatus = remember { mutableStateOf(expanded) }
        DropdownMenu(
            expanded = expandedStatus.value, onDismissRequest = onDismissRequest
        ) {
            Column {
                options.forEach { option ->
                    ListItem(text = { Text(option.text, modifier = Modifier.clickable {
                        expandedStatus.value = false
                    })})
                }
            }
        }

    }

    @Preview
    @Composable
    fun LazyColumnView() {
        LazyColumn {
            item {
                Text(text = "第一项内容")
            }

            items(5) { index ->
                Text(text = "第${index + 2}项内容")
            }

            item {
                Text(text = "最后一项")
            }
        }
    }

    @OptIn(ExperimentalMaterialApi::class)
    @Composable
    fun Menu2(
        options: List<Options>,
        expanded: Boolean,
        onDismissRequest: () -> Unit
    ) {
        DropdownMenu(
            expanded = expanded, onDismissRequest = onDismissRequest
        ) {
            LazyColumn(modifier = Modifier.size(100.dp)) {
                items(options) { option ->
                    ListItem(text = { Text(option.text)})
                }
            }
        }
    }
}