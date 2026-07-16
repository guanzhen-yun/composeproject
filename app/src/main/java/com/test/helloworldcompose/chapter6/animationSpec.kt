package com.test.helloworldcompose.chapter6

import android.util.Log
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.repeatable
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.test.helloworldcompose.R
import kotlinx.coroutines.launch

@Composable
fun animationSpecDemo() {
    val enabled by remember { mutableStateOf(false) }
    val alpha: Float by animateFloatAsState(
        targetValue = if (enabled) 1f else 0.5f,
        animationSpec = tween(durationMillis = 300, easing = FastOutSlowInEasing)
    )
}

@Composable
fun animationSpringSpec() {
    val value by animateFloatAsState(
        targetValue = 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioHighBouncy,
            stiffness = Spring.StiffnessMedium
        )
    )
}

val spacerHeight = 10.dp

//visibilityThreshold 阈值

@Preview
@Composable
fun SpringDemo() {
    var targetValue by remember { mutableStateOf(0f) }
    
    val offset = remember {
        listOf(
            Animatable(0f) to spring<Float>(
                dampingRatio = Spring.DampingRatioHighBouncy,
                stiffness = Spring.StiffnessVeryLow
            ),
            Animatable(0f) to spring<Float>(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessVeryLow
            ),
            Animatable(0f) to spring<Float>(
                dampingRatio = Spring.DampingRatioLowBouncy,
                stiffness = Spring.StiffnessVeryLow
            ),
            Animatable(0f) to spring<Float>(
                dampingRatio = Spring.DampingRatioNoBouncy,
                stiffness = Spring.StiffnessVeryLow
            ),
            Animatable(0f) to spring<Float>(
                dampingRatio = 2f,
                stiffness = Spring.StiffnessVeryLow
            )
        )
    }
    
    LaunchedEffect(targetValue) {
        if (targetValue == 0f) {
            offset.forEach {
                launch { it.first.snapTo(targetValue) }
            }
        } else {
            offset.forEach {
                launch { it.first.animateTo(targetValue, it.second) }
            }
        }
    }
    
    Column {
        SpringDemoItem(name = "DampingRatioHighBouncy(0.2f)", offset[0].first.value)
        Spacer(modifier = Modifier.height(spacerHeight))
        SpringDemoItem(name = "DampingRatioMediumBouncy(0.5f)", offset[1].first.value)
        Spacer(modifier = Modifier.height(spacerHeight))
        SpringDemoItem(name = "DampingRatioLowBouncy(0.75f)", offset[2].first.value)
        Spacer(modifier = Modifier.height(spacerHeight))
        SpringDemoItem(name = "DampingRatioNoBouncy(1f)", offset[3].first.value)
        Spacer(modifier = Modifier.height(spacerHeight))
        SpringDemoItem(name = "dampingRatio = 2f", offset[4].first.value)
        Spacer(modifier = Modifier.height(spacerHeight))
        Button(onClick = {
            targetValue = (1f - targetValue)
        }) {
            Text(text = "Start animations")
        }
    }
}

@Composable
fun SpringDemoItem(name: String, offsetX: Float) {
    
    Column {
        Text(name)
        Spacer(modifier = Modifier.height(5.dp))
        Box(modifier = Modifier.fillMaxWidth()) {
            Spacer(
                modifier = Modifier
                    .width(200.dp)
                    .height(15.dp)
                    .background(Color.Gray)
            )

            Box(modifier = Modifier.offset((offsetX * 185).dp)) {
                Spacer(
                    modifier = Modifier
                        .size(15.dp)
                        .background(Color.Red)
                )
            }
        }
    }
}

@Preview
@Composable
fun tweenSpecDemo() {
    var targetValue by remember { mutableStateOf(1f) }
    val value by animateFloatAsState(
        targetValue = targetValue,
        animationSpec = tween(
            durationMillis = 300,
            delayMillis = 50,
            easing = LinearOutSlowInEasing
        )
    )

    Column {
        Text(text = "我操$value", modifier = Modifier.alpha(value))

        Button(onClick = { targetValue = 1 - targetValue }) {
            Text(text = "ChangeAlpha")
        }
    }
}

@Preview
@Composable
fun keyframes() {
    var targetValue by remember { mutableStateOf(1f) }
    val value by animateFloatAsState(
        targetValue = targetValue,
        animationSpec = androidx.compose.animation.core.keyframes {
            durationMillis = 375
            0.0f at 0 with LinearOutSlowInEasing
            0.2f at 15 with FastOutLinearInEasing
            0.4f at 75
            0.4f at 225
        }
    )

    Column {
        Text(text = "我操$value", modifier = Modifier.alpha(value))

        Button(onClick = { targetValue = 1 - targetValue }) {
            Text(text = "ChangeAlpha")
        }
    }
}

@Preview
@Composable
fun repeatableDemo() {
    var targetValue by remember { mutableStateOf(1f) }

    val value by animateFloatAsState(
        targetValue = targetValue,
        animationSpec = repeatable(
            iterations = 3,
            animation = tween(durationMillis = 300),
            repeatMode = RepeatMode.Reverse
        )
    )

    Column {
        Text(text = "我操$value", modifier = Modifier.alpha(value))

        Button(onClick = { targetValue = 1 - targetValue }) {
            Text(text = "ChangeAlpha")
        }
    }
}

@Preview
@Composable
fun infiniteRepeatableDemo() {
    var targetValue by remember { mutableStateOf(1f) }
    val value by animateFloatAsState(
        targetValue = targetValue,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 300),
            repeatMode = RepeatMode.Reverse
        )
    )
    Column {
        Text(text = "我操$value", modifier = Modifier.alpha(value))

        Button(onClick = { targetValue = 1 - targetValue }) {
            Text(text = "ChangeAlpha")
        }
    }
}

@Preview
@Composable
fun infiniteRepeatableDemo2() {
    val infiniteTransition = rememberInfiniteTransition()
    val degrees by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 359f,
        animationSpec = infiniteRepeatable(
            animation = androidx.compose.animation.core.keyframes {
                durationMillis = 1500
                0f at 0
                359f at 1500
            }
        )
    )

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = stringResource(id = R.string.app_name),
            modifier = Modifier.rotate(degrees = degrees)
        )
    }
}

@Preview
@Composable
fun snapDemo() {
    var targetValue by remember { mutableStateOf(1f) }
    val value by animateFloatAsState(
        targetValue = targetValue,
        animationSpec = snap(delayMillis = 50)
    )

    Column {
        Text(text = "我操$value", modifier = Modifier.alpha(value))

        Button(onClick = { targetValue = 1 - targetValue }) {
            Text(text = "ChangeAlpha")
        }
    }
}

@Composable
fun easingDemo() {
    //FastOutSlowInEasing 加速度起步减速度收尾
    //LinearOutSlowInEasing 匀速起步减速度收尾
    //FastOutLinearEasing 加速度起步匀速收尾
    //LinearEasing 匀速运动

    //CubicBezierEasing
}

