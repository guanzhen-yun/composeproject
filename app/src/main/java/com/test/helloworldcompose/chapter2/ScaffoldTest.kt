package com.test.helloworldcompose.chapter2

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.BottomNavigation
import androidx.compose.material.BottomNavigationItem
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.rememberScaffoldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.test.helloworldcompose.R
import kotlinx.coroutines.launch

class ScaffoldTest {
    @Preview
    @Composable
    fun ScaffoldView() {
        var selectedItem by remember { mutableStateOf(0) }
        val items = listOf(
            Item("主页", R.mipmap.visibility),
            Item("列表", R.mipmap.visibility),
            Item("设置", R.mipmap.visibility)
        )
        val scaffoldState = rememberScaffoldState()
        val scope = rememberCoroutineScope()
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("主页") },
                    navigationIcon = {
                        IconButton(
                            onClick = {
                                scope.launch {
                                    scaffoldState.drawerState.open()
                                }
                            }
                        ) {
                            Icon(Icons.Filled.Menu, null)
                        }
                    }
                )
            },
            bottomBar = {
                BottomNavigation {
                    items.forEachIndexed { index, item ->
                        BottomNavigationItem(
                            selected = selectedItem == index,
                            onClick = { selectedItem = index },
                            icon = { Icon(painterResource(item.icon), null) },
                            alwaysShowLabel = false,
                            label = { Text(item.name) }
                        )
                    }
                }
            },
            drawerContent = {
                Text("Hello")
            },
            scaffoldState = scaffoldState
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Text("主页界面")
            }
        }
        BackHandler(
            enabled = scaffoldState.drawerState.isOpen
        ) {
            scope.launch {
                scaffoldState.drawerState.close()
            }
        }
    }
}

data class Item(
    val name: String,
    val icon: Int
)