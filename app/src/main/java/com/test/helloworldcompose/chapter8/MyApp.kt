package com.test.helloworldcompose.chapter8

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

val startRoute = "example"

@Preview
@Composable
fun MyApp() {
    val navController = rememberNavController()
    NavHost(navController, startDestination = startRoute) {
        composable("example") { backStackEntry ->
            val exampleViewModel = viewModel<ExampleViewModel>()
            ExampleScreen(exampleViewModel)
        }
    }
}

class ExampleViewModel(
): ViewModel() {
    var uiState by mutableStateOf(ExampleUiState(3))
        private set
    fun somethingRelatedToBusinessLogic(){
        Log.e("你妹", "somethingRelatedToBusinessLogic")}
}

data class ExampleUiState(
    val dataToDisplayOnScreen: Int,
    val loading: Boolean = false
)