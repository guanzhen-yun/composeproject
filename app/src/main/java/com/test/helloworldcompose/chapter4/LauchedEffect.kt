package com.test.helloworldcompose.chapter4

import android.util.Log
import androidx.compose.material.Scaffold
import androidx.compose.material.ScaffoldState
import androidx.compose.material.rememberScaffoldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect

//副作用的处理有异步任务的需求时

@Composable
fun MyScreen(
    state: UiState<List<Movie>>,
    scaffoldState: ScaffoldState = rememberScaffoldState()
) {
   if (state.hasError) {
       LaunchedEffect(scaffoldState.snackbarHostState) {
           scaffoldState.snackbarHostState.showSnackbar(
               message = "Error message",
               actionLabel = "Retry message"
           )
       }
   }
    Scaffold(scaffoldState = scaffoldState) { paddingValues ->
        Log.e("", paddingValues.toString())
    }
}

class UiState<T> {
    val hasError: Boolean = false
}


