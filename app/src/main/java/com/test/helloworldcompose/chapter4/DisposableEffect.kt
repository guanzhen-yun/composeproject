package com.test.helloworldcompose.chapter4

import android.util.Log
import androidx.activity.OnBackPressedCallback
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.compose.material.ScaffoldState
import androidx.compose.material.rememberScaffoldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.tooling.preview.Preview
import kotlinx.coroutines.launch

@Composable
fun backPressHandler(enabled: Boolean = true, onBackPressed: () -> Unit) {
    val backDispatcher = checkNotNull(LocalOnBackPressedDispatcherOwner.current) {
        "No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner"
    }.onBackPressedDispatcher
    val backCallback = remember {
        object : OnBackPressedCallback(enabled) {
            override fun handleOnBackPressed() {
                onBackPressed()
            }
        }
    }
    DisposableEffect(backDispatcher) {
        backDispatcher.addCallback(backCallback)
        onDispose {
            backCallback.remove()
        }
    }
}

@Preview
@Composable
fun HomeScreen() {
    backPressHandler {
        Log.e("backPressHandler", "返回")
    }
}

@Composable
fun DisposableEffectWithRememberCoroutineScope(scaffoldState: ScaffoldState = rememberScaffoldState()) {
    LaunchedEffect(scaffoldState.snackbarHostState) {

    }

    val scope = rememberCoroutineScope()
    DisposableEffect(scaffoldState.snackbarHostState) {
        val job = scope.launch {

        }

        onDispose {
            job.cancel()
        }
    }
}

