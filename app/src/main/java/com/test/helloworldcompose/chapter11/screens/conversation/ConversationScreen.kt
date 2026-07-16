package com.test.helloworldcompose.chapter11.screens.conversation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.Surface
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.stringResource
import androidx.navigation.compose.rememberNavController
import com.google.accompanist.insets.imePadding
import com.test.helloworldcompose.R
import com.test.helloworldcompose.chapter11.bean.UserProfileData
import com.test.helloworldcompose.chapter11.fetchUserInfoById
import com.test.helloworldcompose.chapter11.screens.conversation.mock.initialMessages
import com.test.helloworldcompose.chapter11.ui.components.AppScreen
import com.test.helloworldcompose.chapter11.ui.utils.LocalNavController
import com.test.helloworldcompose.ui.theme.chattyColors
import kotlinx.coroutines.launch

val LocalConversationUser = compositionLocalOf<UserProfileData> {
    error("CompositionLocal LocalConversationUser not found")
}

@Composable
fun ConversationScreen(
    modifier: Modifier = Modifier,
    uiState: ConversationUiState = ConversationUiState(
        initialMessages = initialMessages,
        conversationUserId = "1024"
    )
) {

    val timeNow= stringResource(id = R.string.now)
    val scrollState = rememberLazyListState()
    val scope = rememberCoroutineScope()

    Surface(modifier = modifier) {
        Box(modifier = Modifier.fillMaxSize()) {

            val navController =
                if (LocalInspectionMode.current) rememberNavController()
                else LocalNavController.current

            Column(
                Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.chattyColors.backgroundColor)
            ) {
                CompositionLocalProvider(LocalConversationUser provides fetchUserInfoById(uiState.conversationUserId)) {
                    Messages(
                        messages = uiState.messages,
                        navigateToProfile = {
                            navController.navigate(
                                "${AppScreen.userProfile}/${uiState.conversationUserId}")
                        },
                        modifier = Modifier.weight(1f),
                        scrollState = scrollState
                    )
                }

                UserInput(
                    onMessageSent = { content ->
                        uiState.addMessage(
                            Message(true, content, timeNow)
                        )
                    },
                    resetScroll = {
                        scope.launch {
                            scrollState.scrollToItem(0)
                        }
                    },
                    modifier = Modifier
                        .navigationBarsPadding()  //输入框位于NavigationBar上方
                        .imePadding() //让用户输入框位于IME的上方
                )
            }

            ConversationTopBar(
                conversationName = fetchUserInfoById(uiState.conversationUserId).nickname,
                onNavIconPressed = { navController.popBackStack() },
                modifier = Modifier,
            )
        }
    }
}