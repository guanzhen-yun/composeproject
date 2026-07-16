package com.test.helloworldcompose.chapter3

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

var LocalString = staticCompositionLocalOf { "Jetpack Compose" }
var isStatic = false
var compositonLocalName = ""

val currentLocalColor = if (isStatic) {
    compositonLocalName = "StaticCompositionLocal  场景"
    staticCompositionLocalOf { Color.Black }  //CompositionLocalProvider 的content整体进行重组
} else {
    compositonLocalName = "DynamicCompositionLocal  场景"
    compositionLocalOf { Color.Black } //对其内部使用current的Composable 进行重组
}

var recomposeFlag = "No Recompose"

@Preview
@Composable
fun CompositionView() {
    val (color, setColor) = remember {
        mutableStateOf(Color.Green)
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(text = compositonLocalName)
            Spacer(modifier = Modifier.height(20.dp))
            CompositionLocalProvider(
                currentLocalColor provides color
            ) {
                TaggedBox("Wrapper: $recomposeFlag", 400.dp, Color.Magenta) {
                    TaggedBox("Middle: $recomposeFlag", 300.dp, currentLocalColor.current) {
                        TaggedBox("Inner: $recomposeFlag", 200.dp, Color.Yellow)
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
            Button(
                onClick = {
                    setColor(Color.Blue)
                    recomposeFlag = "Recompose"
                }
            ) {
                Text(text = "Change Theme")
            }
        }
    }
}

@Composable
fun TaggedBox(tag: String, size: Dp, background: Color, content: @Composable () -> Unit = {}) {
    Column(
        modifier = Modifier
            .size(size)
            .background(background),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = tag)
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            content()
        }
    }
}






