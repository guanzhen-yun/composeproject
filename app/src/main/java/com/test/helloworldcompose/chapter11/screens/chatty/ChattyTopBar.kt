package com.test.helloworldcompose.chapter11.screens.chatty

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImagePainter.State.Empty.painter
import com.test.helloworldcompose.R
import com.test.helloworldcompose.chapter11.screens.home.mock.displayMessages
import com.test.helloworldcompose.chapter11.screens.home.mock.recentMessages
import com.test.helloworldcompose.chapter11.ui.components.CenterRow
import com.test.helloworldcompose.chapter11.ui.components.CircleShapeImage
import com.test.helloworldcompose.chapter11.ui.components.TopBar
import com.test.helloworldcompose.chapter11.ui.utils.LocalScaffoldState
import com.test.helloworldcompose.ui.theme.chattyColors
import kotlinx.coroutines.launch
import java.util.Locale

@Preview
@Composable
fun ChattyTopBar() {
    val scaffoldState = LocalScaffoldState.current
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val focusRequester = remember { FocusRequester() }
    var isSearching by remember { mutableStateOf(false) }
    var searchContent by remember { mutableStateOf("") }

    TopBar(
        backgroundColor = MaterialTheme.chattyColors.backgroundColor,
        start = {
            IconButton(
                onClick = {
                    if (!isSearching) {
                        scope.launch {
                            scaffoldState.drawerState.open()
                        }
                    }
                }
            ) {
                CircleShapeImage(size = 32.dp, painter = painterResource(id = R.drawable.ava4))
            }
        },
        center = {
            if (isSearching) {
                BasicTextField(
                    value = searchContent,
                    onValueChange = {
                        searchContent = it.lowercase(Locale.getDefault())
                        displayMessages = recentMessages.filter { result ->
                            result.userProfile.nickname.lowercase(Locale.getDefault()).contains(searchContent)
                        }.toMutableList()
                    },
                    maxLines = 1,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Text,
                        imeAction = ImeAction.Search
                    ),
                    modifier = Modifier
                        .width(300.dp)
                        .padding(horizontal = 4.dp)
                        .focusRequester(focusRequester),
                    textStyle = TextStyle(fontSize = 16.sp, color = MaterialTheme.chattyColors.textColor)
                ) { innerText ->
                    CenterRow(Modifier.fillMaxWidth()) {
                        Box(
                            modifier = Modifier.weight(1f),
                            contentAlignment = Alignment.CenterStart
                        ) {
                            innerText()
                        }
                    }
                }
            } else {
                Text("Chatty", color = MaterialTheme.chattyColors.textColor)
            }
        },
        end = {
            if (isSearching) {
                IconButton(
                    onClick = {
                        isSearching = false
                        displayMessages = recentMessages
                        searchContent = ""
                    }
                ) {
                    Icon(Icons.Filled.Close, null, tint = MaterialTheme.chattyColors.iconColor)
                }
            } else {
                IconButton(
                    onClick = {
                        isSearching = true
                    }
                ) {
                    Icon(Icons.Rounded.Search, null, tint = MaterialTheme.chattyColors.iconColor)
                }
            }
        }
    )
}