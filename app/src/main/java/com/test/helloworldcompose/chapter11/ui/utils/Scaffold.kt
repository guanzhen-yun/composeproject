package com.test.helloworldcompose.chapter11.ui.utils

import androidx.compose.material.ScaffoldState
import androidx.compose.runtime.compositionLocalOf

val LocalScaffoldState = compositionLocalOf<ScaffoldState> {
    error("CompositionLocal LocalScaffoldState not present")
}