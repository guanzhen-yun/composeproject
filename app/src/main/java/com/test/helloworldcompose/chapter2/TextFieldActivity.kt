package com.test.helloworldcompose.chapter2

import androidx.activity.ComponentActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.Divider
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Text
import androidx.compose.material.TextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.test.helloworldcompose.R

class TextFieldActivity : ComponentActivity() {

    @Preview
    @Composable
    fun TextFieldView1() {
        var text by remember { mutableStateOf("") }
        TextField(
            value = text,
            onValueChange = {
                text = it
            },
            label = { Text("用户名")}
        )
    }

    @Preview
    @Composable
    fun TextFieldView2() {
        var username by remember { mutableStateOf("") }
        var password by remember { mutableStateOf("") }
        Column {
            TextField(
                value = username,
                onValueChange = {
                    username = it
                },
                label = {
                    Text("用户名")
                },
                leadingIcon = {
                    Icon(imageVector = Icons.Filled.AccountBox, contentDescription = stringResource(
                        R.string.description
                    ))
                }
            )
            TextField(
                value = password,
                onValueChange = {
                    password = it
                },
                label = {
                    Text("密码")
                },
                trailingIcon = {
                    IconButton(
                        onClick = {}
                    ) {
                       Icon(painter = painterResource(id = R.mipmap.visibility), contentDescription =
                       stringResource(R.string.description))
                    }
                }
            )
        }
    }

//    @Preview
    @Composable
    fun OutlineTextFieldView() {
        var text by remember { mutableStateOf("") }
        OutlinedTextField(
            value = text,
            onValueChange = {
                text = it
            },
            label = { Text("用户名")}
        )
    }

//    @Preview
    @Composable
    fun BasicTextFieldView() {
        var username by remember { mutableStateOf("") }
        TextField(
            value = username,
            onValueChange = {
               username = it
            },
            label = {
                Text("用户名")
            },
            leadingIcon = {
                Icon(imageVector = Icons.Filled.AccountBox, contentDescription = null)
            },
            modifier = Modifier.height(30.dp)
        )
    }

    @Preview
    @Composable
    fun BasicTextFieldView2() {
        var text by remember { mutableStateOf("") }
        BasicTextField(
            value = text,
            onValueChange = {
                text = it
            },
            decorationBox = { innerTextField ->
                Column {
                    innerTextField()
                    Divider(
                        thickness = 2.dp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color.Black)
                    )
                }
            })
    }

}