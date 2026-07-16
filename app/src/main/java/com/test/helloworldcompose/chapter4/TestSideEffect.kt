package com.test.helloworldcompose.chapter4

import androidx.compose.material.DrawerValue
import androidx.compose.material.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect

@Composable
fun TestSideEffect() {
    SideEffect {
        doThingSafely()
    }
    doThingUnsafely()
    throw RuntimeException("oops")
}

fun doThingUnsafely() {

}

fun doThingSafely() {

}

@Composable
fun MyScreen(drawerTouchHandler: TouchHandler) {
    val drawerState = rememberDrawerState(DrawerValue.Closed)

    SideEffect {
        drawerTouchHandler.enable = drawerState.isOpen
    }
}

class TouchHandler {
    var enable: Boolean = false
}
