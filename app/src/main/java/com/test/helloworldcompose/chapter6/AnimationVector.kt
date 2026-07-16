package com.test.helloworldcompose.chapter6

import androidx.compose.animation.core.AnimationVector2D
import androidx.compose.animation.core.TwoWayConverter
import androidx.compose.animation.core.animateValueAsState
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

//动画矢量值

data class MySize(val width: Dp, val height: Dp)

@Preview
@Composable
fun MyAnimation() {
    var targetValue by remember { mutableStateOf(0.dp) }
    val targetSize = MySize(targetValue, 20.dp)
    val animSize: MySize by animateValueAsState<MySize, AnimationVector2D>(
        targetSize,
        TwoWayConverter(
            convertToVector = { size: MySize ->
                AnimationVector2D(size.width.value, size.height.value)
            },
            convertFromVector = { vector: AnimationVector2D ->
                MySize(vector.v1.dp, vector.v2.dp)
            }
        )
    )
    Column {
        Text(text = "我操${animSize.width}", modifier = Modifier.padding(animSize.width))
        Button(onClick = { targetValue = targetValue + 10.dp }) {
            Text(text = "ChangeAlpha")
        }
    }
}