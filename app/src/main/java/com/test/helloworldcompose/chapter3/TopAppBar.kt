package com.test.helloworldcompose.chapter3

import androidx.compose.material.Colors
import androidx.compose.material.MaterialTheme
import androidx.compose.material.primarySurface
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun TopAppBar(
    backgroundColor: Color = MaterialTheme.colors.primarySurface
) {

}

val Colors.primarySurface: Color get() = if (isLight) primary else surface