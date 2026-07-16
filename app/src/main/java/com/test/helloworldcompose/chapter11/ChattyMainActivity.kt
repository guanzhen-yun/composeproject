package com.test.helloworldcompose.chapter11

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.core.tween
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.IntOffset
import androidx.core.view.WindowCompat
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.google.accompanist.navigation.animation.AnimatedNavHost
import com.google.accompanist.navigation.animation.composable
import com.google.accompanist.navigation.animation.rememberAnimatedNavController
import com.google.accompanist.systemuicontroller.rememberSystemUiController
import com.test.helloworldcompose.chapter11.screens.contracts.AddFriends
import com.test.helloworldcompose.chapter11.screens.contracts.AddFriendsViewModel
import com.test.helloworldcompose.chapter11.screens.contracts.QRCodeScanner
import com.test.helloworldcompose.chapter11.screens.contracts.StrangerProfile
import com.test.helloworldcompose.chapter11.screens.contracts.UserProfile
import com.test.helloworldcompose.chapter11.screens.conversation.ConversationScreen
import com.test.helloworldcompose.chapter11.screens.conversation.ConversationUiState
import com.test.helloworldcompose.chapter11.screens.conversation.LocalBackPressedDispatcher
import com.test.helloworldcompose.chapter11.screens.conversation.mock.initialMessages
import com.test.helloworldcompose.chapter11.screens.drawer.PersonalProfileEditor
import com.test.helloworldcompose.chapter11.screens.explorer.CreatePost
import com.test.helloworldcompose.chapter11.screens.home.mock.friends
import com.test.helloworldcompose.chapter11.screens.login.Login
import com.test.helloworldcompose.chapter11.screens.register.Register
import com.test.helloworldcompose.chapter11.screens.splash.Splash
import com.test.helloworldcompose.chapter11.ui.components.AppScaffold
import com.test.helloworldcompose.chapter11.ui.components.AppScreen
import com.test.helloworldcompose.chapter11.ui.utils.LocalNavController
import com.test.helloworldcompose.chapter11.ui.utils.hideIME
import com.test.helloworldcompose.ui.theme.ChattyTheme
import com.test.helloworldcompose.ui.theme.chattyColors

class ChattyMainActivity : ComponentActivity() {
    @OptIn(ExperimentalAnimationApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContent {
            ChattyTheme {
                val systemUiController = rememberSystemUiController()
                val useDarkIcons =
                    !isSystemInDarkTheme() && MaterialTheme.chattyColors.isLight
                SideEffect {
                    systemUiController.setSystemBarsColor(Color.Transparent, useDarkIcons)
                }

                val navController = rememberAnimatedNavController()

                DisposableEffect(Unit) {
                    val destinationChangedListener =
                        NavController.OnDestinationChangedListener { _, _, _ -> hideIME() }
                    navController.addOnDestinationChangedListener(destinationChangedListener)
                    onDispose {
                        navController.removeOnDestinationChangedListener(
                            destinationChangedListener
                        )
                    }
                }

                CompositionLocalProvider(
                    LocalNavController provides navController,
                    LocalBackPressedDispatcher provides onBackPressedDispatcher
                ) {
                    ChattyNavHost(navController)
                }
            }
        }
    }
}

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun ChattyNavHost(navController: NavHostController) {
    val transSpec = remember { tween<IntOffset>(400) }

    AnimatedNavHost(
        navController = navController,
        startDestination = AppScreen.login,
    ) {
        composable(
            AppScreen.splash,
            enterTransition = null,
            exitTransition = null
        ) {
            Splash()
        }
        composable(
            AppScreen.login,
            enterTransition = null,
            exitTransition = null
        ) {
            Login()
        }
        composable(
            AppScreen.register,
            enterTransition = null,
            exitTransition = null
        ) {
            Register()
        }
        composable(
            AppScreen.main,
            enterTransition = null,
            exitTransition = null,
        ) {
            AppScaffold()
        }
        composable(
            route = "${AppScreen.userProfile}/{uid}",
            arguments = listOf(navArgument("uid") {
                type = NavType.StringType
            }),
            enterTransition = null,
            exitTransition = null
        ) { backStackEntry ->
            val uid = backStackEntry.arguments?.getString("uid")!!
            // 待改进
            UserProfile(user = fetchUserInfoById(uid))
        }
        composable(
            route = "${AppScreen.profileEdit}/{category}",
            arguments = listOf(navArgument("category") {
                type = NavType.StringType
            }),
            enterTransition = null,
            exitTransition = null
        ) { backStackEntry ->
            var category = backStackEntry.arguments?.getString("category")!!
            PersonalProfileEditor(category)
        }
        composable(AppScreen.addFriends) {
            AddFriends(AddFriendsViewModel())
        }
        composable(AppScreen.qr_scan) {
            QRCodeScanner()
        }
        composable(
            route = "${AppScreen.strangerProfile}/{uid}/{from_source}",
            arguments = listOf(
                navArgument("uid") { type = NavType.StringType },
                navArgument("from_source") { type = NavType.StringType },
            ),
            enterTransition = null,
            exitTransition = null
        ) { backStackEntry ->
            var uid = backStackEntry.arguments?.getString("uid")!!
            // 待改进
            var user = friends.find { it.uid == uid }!!

            var fromSource = backStackEntry.arguments?.getString("from_source")!!
            StrangerProfile(user, fromSource)
        }
        composable(
            route = "${AppScreen.conversation}/{uid}",
            arguments = listOf(navArgument("uid") {
                type = NavType.StringType
            })
        ) { backStackEntry ->
            val uid = backStackEntry.arguments?.getString("uid")!!
            ConversationScreen(
                uiState = ConversationUiState(
                    initialMessages = initialMessages,
                    conversationUserId = uid
                )
            )
        }
        composable(
            route = AppScreen.createPost
        ) {
            CreatePost()
        }
    }
}

fun fetchUserInfoById(uid: String) = friends.first { it.uid == uid }

typealias AppTheme = MaterialTheme