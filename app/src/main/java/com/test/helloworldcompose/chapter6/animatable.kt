package com.test.helloworldcompose.chapter6

import androidx.compose.animation.Animatable
import androidx.compose.animation.core.VectorConverter
import androidx.compose.foundation.layout.size
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Preview
@Composable
fun animatableDemo() {
    var change by remember { mutableStateOf(false) }
    var flag by remember { mutableStateOf(false) }
    val buttonSizeVariable = remember { androidx.compose.animation.core.Animatable(24.dp, Dp.VectorConverter) }
    val buttonColorVariable = remember { Animatable(Color.Gray) }
    LaunchedEffect(change, flag) {
        buttonSizeVariable.animateTo(if (change) 32.dp else 24.dp)
        buttonColorVariable.animateTo(if (flag) Color.Red else Color.Gray)
    }
    if (buttonSizeVariable.value == 32.dp) {
        change = false
    }
    IconButton(
        onClick = {
            change = true
            flag = !flag
        }
    ) {
        Icon(
            Icons.Rounded.Favorite,
            contentDescription = null,
            modifier = Modifier.size(buttonSizeVariable.value),
            tint = buttonColorVariable.value
        )
    }
}
