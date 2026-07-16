package com.test.helloworldcompose.chapter3.previews

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.test.helloworldcompose.chapter3.HomePage
import com.test.helloworldcompose.chapter3.LoginPage
import com.test.helloworldcompose.chapter3.WelcomePage

@Preview
@Composable
fun WelcomePageLightPreview() {
    WelcomePage()
}

@Preview
@Composable
fun LoginPageLightPreview() {
    LoginPage()
}

@Preview
@Composable
fun HomePageLightPreview() {
    HomePage()
}