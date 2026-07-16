package com.test.helloworldcompose.chapter4

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.LifecycleOwner

//副作用API的观察参数
@Composable
fun HomeScreen2(lifecycleOwner: LifecycleOwner = LocalLifecycleOwner.current,
                onStart: () -> Unit,
                onStop: () -> Unit)
{
    val currentOnStart by rememberUpdatedState(onStart)
    val currentOnStop by rememberUpdatedState(onStop)
    DisposableEffect(lifecycleOwner) {
        val oberver = LifecycleEventObserver { _, event ->

        }
        lifecycleOwner.lifecycle.addObserver(oberver)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(oberver)
        }
    }
}