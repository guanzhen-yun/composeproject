package com.test.helloworldcompose.chapter8

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ExampleView3Model @Inject constructor(
    private val savedStateHandle: SavedStateHandle,
    private val repository: ExampleRepository
) : ViewModel() {}

@Composable
fun ExampleScreen(
    exampleViewModel: ExampleView3Model = viewModel()
) {
}

@Composable
fun MyApp2() {
    val navController = rememberNavController()
    NavHost(navController, startDestination = startRoute) {
        composable("example") { backStackEntry ->
            val exampleViewModel = hiltViewModel<ExampleView3Model>()
            ExampleScreen(exampleViewModel)
        }
    }
}

val innerStartRoute = "childRoute"

@HiltViewModel
class ParentViewModel @Inject constructor(): ViewModel()

@Composable
fun MyApp3() {
    val navController = rememberNavController()
    NavHost(navController, startDestination = startRoute) {
        navigation(startDestination = innerStartRoute, route = "Parent") {
            composable("exampleWithRoute") { backStackEntry ->
                val parentEntry = remember {
                    navController.getBackStackEntry("Parent")
                }
                val parentViewModel = hiltViewModel<ParentViewModel>(parentEntry)
                ExampleWithRouteScreen(parentViewModel)
            }
        }
    }
}

@Composable
fun ExampleWithRouteScreen(viewModel: ViewModel) {

}

