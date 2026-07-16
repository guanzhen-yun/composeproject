package com.test.helloworldcompose.chapter11.screens.drawer

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.test.helloworldcompose.R
import com.test.helloworldcompose.chapter11.ui.components.AppScreen
import com.test.helloworldcompose.chapter11.ui.components.CenterRow
import com.test.helloworldcompose.chapter11.ui.components.HeightSpacer
import com.test.helloworldcompose.chapter11.ui.components.TopBar
import com.test.helloworldcompose.chapter11.ui.components.WidthSpacer
import com.test.helloworldcompose.chapter11.ui.utils.LocalNavController
import com.test.helloworldcompose.ui.theme.green

@Preview
@Composable
fun Demo() {
    PersonalProfileEditor("设置性别")
}

@Composable
fun PersonalProfileEditor(attr: String) {
    val isQRCode = (attr == "qrcode")
    val isGender = (attr == "gender")
    val title = when (attr) {
        "age" -> "输入年龄"
        "phone" -> "输入电话号"
        "email" -> "输入电子邮箱"
        "gender" -> "选择性别"
        else -> "展示二维码"
    }
    val navController = LocalNavController.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        TopBar(
            start = {
                IconButton(
                    onClick = {
                        navController.popBackStack()
                    }
                ) {
                    Icon(
                        Icons.Rounded.ArrowBack,
                        null,
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }
            },
            center =  {
                Text(
                    text = title,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(start = 20.dp)
                )
            },
            end =  {
                if (!isQRCode) {
                    Button(
                        onClick = { navController.navigate(AppScreen.main) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = green
                        ),
                    ) {
                        Text(text = "完成")
                    }
                }
            },
            backgroundColor = MaterialTheme.colorScheme.background
        )
        when {
            isGender -> GenderSelector()
            isQRCode -> QRCodeDisplay()
            else -> ProfileInputField()
        }
    }
}

@Composable
fun ProfileInputField() {
    var inputText by remember {
        mutableStateOf("")
    }
    val focusRequester = remember {
        FocusRequester()
    }
    OutlinedTextField(
        value = inputText,
        onValueChange = {
            inputText = it
        },
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .focusRequester(focusRequester),
        maxLines = 1,
        textStyle = TextStyle(
            fontSize = 20.sp
        ),
    )
    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }
}

@Composable
fun QRCodeDisplay() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally){
            Image(painter = painterResource(id = R.drawable.qrcode), contentDescription = "qr_code")
            HeightSpacer(value = 5.dp)
            Text(text = "使用扫一扫添加我", color = MaterialTheme.colorScheme.onBackground)
        }
    }
}

@Composable
fun GenderSelector() {
    var selectMale by remember {
        mutableStateOf(false)
    }
    Column {
        CenterRow(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
                .clickable {
                    selectMale = true
                }
                .padding(horizontal = 20.dp)
                .height(80.dp)
        ) {
            CenterRow {
                Icon(
                    painter = painterResource(id = R.drawable.male),
                    contentDescription = "male",
                    tint = Color.Blue
                )
                WidthSpacer(value = 6.dp)
                Text(
                    text = "男",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            if (selectMale) {
                Icon(
                    painter = painterResource(id = R.drawable.correct),
                    contentDescription = "correct",
                    tint = green
                )
            }
        }
        Divider()
        CenterRow(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
                .clickable {
                    selectMale = false
                }
                .padding(horizontal = 20.dp)
                .height(80.dp)
        ) {
            CenterRow {
                Icon(
                    painter = painterResource(id = R.drawable.female),
                    contentDescription = "male",
                    tint = Color(0xffd93a7d)
                )
                WidthSpacer(value = 6.dp)
                Text(
                    text = "女",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            if (!selectMale) {
                Icon(
                    painter = painterResource(id = R.drawable.correct),
                    contentDescription = "correct",
                    tint = green
                )
            }
        }
    }
}