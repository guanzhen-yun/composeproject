package com.test.helloworldcompose

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import com.test.helloworldcompose.ui.theme.HelloWorldComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HelloWorldComposeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true, backgroundColor = 0xFF00FF00)
@Composable
fun GreetingPreview() {
    HelloWorldComposeTheme {
        Greeting("Android")
    }
}
@Preview(widthDp = 50, heightDp = 50)
@Composable
fun GreetingPreview1() {
    HelloWorldComposeTheme {
        Greeting("Android")
    }
}
@Preview(locale = "fr-rFR")
@Composable
fun GreetingPreview2() {
    HelloWorldComposeTheme {
        Greeting("Android")
    }
}
@Preview(showSystemUi = true)
@Composable
fun GreetingPreview3() {
    HelloWorldComposeTheme {
        Greeting("Android")
    }
}
@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
fun GreetingPreview4() {
    HelloWorldComposeTheme {
        Greeting("Android")
    }
}
@Preview(device = Devices.PIXEL)
@Composable
fun GreetingPreview5() {
    HelloWorldComposeTheme {
        Greeting("Android")
    }
}