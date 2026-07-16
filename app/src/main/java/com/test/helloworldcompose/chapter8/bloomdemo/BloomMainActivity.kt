package com.test.helloworldcompose.chapter8.bloomdemo

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.BlendMode.Companion.Screen
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.navDeepLink
import com.test.helloworldcompose.ui.theme.BloomComposeTheme

class BloomMainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BloomComposeTheme {
                AppNavigation()
            }
        }
    }

    @Preview
    @Composable
    fun AppNavigation() {
        val navController = rememberNavController()
        NavHost(
            navController = navController,
            startDestination = "welcome"
        ) {
            composable("welcome") {
                WelcomeScreen(navController = navController)
            }
            composable("login") {
                LoginScreen(navController = navController)
            }
            composable("main") {
                MainScreen()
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
}

