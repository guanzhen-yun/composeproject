package com.test.helloworldcompose.chapter11.screens.chatty

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.test.helloworldcompose.chapter11.screens.home.FriendMessageItem
import com.test.helloworldcompose.chapter11.screens.home.mock.displayMessages
import com.test.helloworldcompose.ui.theme.chattyColors

@Composable
fun Chatty() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.chattyColors.backgroundColor)
    ) {
        ChattyTopBar()
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
        ) {
            itemsIndexed(displayMessages, key = { _, item ->
                item.mid
            }) { _, item ->
                FriendMessageItem(item.userProfile, item.lastMsg, item.unreadCount)
            }
        }
    }
}