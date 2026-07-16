package com.test.helloworldcompose.chapter8.bloomdemo

import android.util.Log
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.navArgument
import androidx.navigation.navDeepLink

val uri = "android-app://bloom.app"

fun NavGraphBuilder.homeGraph(navController: NavController) {
    navigation(startDestination = "plantList", route = "home") {
        composable("plantList") { PlantListScreen(navController) }
        composable("plantDetail/{plantId}") { backStackEntry ->   //navigate("plantDetail/1234")
            PlantDetailScreen(navController, backStackEntry.arguments?.getString("plantId"))
        }
        composable("plantDetail/{plantId}? fromBanner={fromBanner}", //navigate("plantDetail/1234/${true}")
            arguments = listOf(
                navArgument("plantId"){
                    type = NavType.IntType },
                navArgument("fromBanner"){
                    type = NavType.StringType
                    defaultValue = "111"
                    nullable = true
                }
            )
        ) { backStackEntry ->
            PlantDetailScreen(navController, backStackEntry.arguments?.getString("plantId"))
        }
        composable(
            "plantDetail? id={id}",
            deepLinks = listOf(
                navDeepLink { uriPattern = "$uri/plant/{id}" }
            )
        ) { backStackEntry ->
            PlantDetail(navController, backStackEntry.arguments?.getString("id"))
        }
    }
}
