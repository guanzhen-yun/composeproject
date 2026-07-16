package com.test.helloworldcompose.chapter2

import androidx.compose.material.Slider
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview

class SliderTest {

    @Preview
    @Composable
    fun SliderView() {
        var sliderPosition by remember { mutableStateOf(0f) }
        Text(text = "%.1f".format(sliderPosition * 100) + "%")
        Slider(value = sliderPosition, onValueChange = { sliderPosition = it })
    }
}