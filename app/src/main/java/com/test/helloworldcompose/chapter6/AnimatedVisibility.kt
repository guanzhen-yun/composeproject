package com.test.helloworldcompose.chapter6

import android.util.Log
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.EnterExitState
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.animateColor
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun visibilityText() {
    var editable by remember { mutableStateOf(true) }
    AnimatedVisibility(visible = editable) {
        Text(text = "Edit")
    }
}

@Preview
@Composable
fun doClick() {

}

@Preview
@Composable
fun visibilityText2() {
    var visible by remember { mutableStateOf(true) }
    val density = LocalDensity.current
    Column (Modifier.fillMaxSize()){
        AnimatedVisibility(
            visible = visible,
            enter = slideInVertically {
                //从顶部40dp的位置开始滑入
                with(density) { -40.dp.roundToPx() }
            } + expandVertically (
                //从顶部开始展开
                expandFrom = Alignment.Top
            ) + fadeIn(
                //从初始透明度0.3f开始淡入
                initialAlpha = 0.3f
            ),
            exit = slideOutVertically() + shrinkVertically() + fadeOut()
        ) {
            Text("Hello",
                Modifier
                    .fillMaxWidth()
                    .height(200.dp))
        }

        Button(onClick = { visible = !visible }) {
            Text(if (visible) "Show" else "Hide")
        }
    }
}

enum class AnimState {
    VISIBLE,
    INVISIBLE,
    APPEARING,
    DISAPPERING
}

fun MutableTransitionState<Boolean>.getAnimationState(): AnimState {
    return when {
        this.isIdle && this.currentState -> AnimState.VISIBLE //动画已结束，当前处于可见状态
        !this.isIdle && this.currentState -> AnimState.DISAPPERING //动画执行中，且逐渐不可见
        this.isIdle && !this.currentState -> AnimState.INVISIBLE //动画已结束，当前处于不可见状态
        else -> AnimState.APPEARING
    }
}

@Preview
@Composable
fun mutableTransitionState() {
    val state = remember {
        MutableTransitionState(false).apply {
            targetState = true
        }
    }
    Column {
        AnimatedVisibility(visibleState = state) {
            Log.e("MutableTransitionState", state.getAnimationState().toString())
            Text(text = "Hello, world!")
        }
    }
}

@OptIn(ExperimentalAnimationApi::class)
@Preview
@Composable
fun animateEnterExit() {
    var visible by remember { mutableStateOf(true) }
    Box {
        AnimatedVisibility(
            visible = visible,
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            Box(
                Modifier
                    .fillMaxSize()
                    .background(Color.DarkGray)) {
                Box(
                    Modifier
                        .align(Alignment.Center)
                        .animateEnterExit(
                            enter = slideInVertically(),
                            exit = slideOutVertically()
                        )
                        .sizeIn(minWidth = 256.dp, minHeight = 64.dp)
                        .background(Color.Red)
                ) {

                }
            }
        }
        Button(onClick = { visible = !visible }) {
            Text(if (visible) "Show" else "Hide")
        }
    }
}

@OptIn(ExperimentalAnimationApi::class)
@Preview
@Composable
fun selfEnterExit() {
    var visible by remember { mutableStateOf(true) }
    Box {
        AnimatedVisibility(
            visible = visible,
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            val background by transition.animateColor { state ->
                if (state == EnterExitState.Visible) Color.Blue else Color.Gray
            }
            Box(modifier = Modifier.size(128.dp).background(background))
        }
        Button(onClick = { visible = !visible }) {
            Text(if (visible) "Show" else "Hide")
        }
    }
}