package com.test.helloworldcompose.chapter3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.material.Text
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import com.test.helloworldcompose.ui.theme.CustomColorTheme

class ComposeLocalMainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CustomColorTheme(true) {
                Column {
                    CompositionLocalProvider(
                        LocalString provides "Hello World"
                    ) {
                        Text(
                            text = LocalString.current,
                            color = Color.Green
                        )
                        CompositionLocalProvider(
                            LocalString provides "Ruger McCarthy"
                        ) {
                            Text(
                                text = LocalString.current,
                                color = Color.Blue
                            )
                        }
                    }
                    Text(
                        text = LocalString.current,
                        color = Color.Red
                    )
                }
            }
        }
    }
}