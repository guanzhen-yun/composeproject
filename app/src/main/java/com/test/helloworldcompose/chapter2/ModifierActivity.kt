package com.test.helloworldcompose.chapter2

import androidx.activity.ComponentActivity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.test.helloworldcompose.R

class ModifierActivity : ComponentActivity() {

    //    @Preview
    @Composable
    fun ModifierSizeView() {
        Row {
            Image(
                painterResource(id = R.drawable.ic_launcher_background),
                contentDescription = null,
                modifier = Modifier
                    .size(60.dp) //width 与 height 同时设置为 60dp
                    .clip(CircleShape)
            )
            Spacer(Modifier.width(10.dp))
            Image(
                painterResource(id = R.drawable.ic_launcher_background),
                contentDescription = null,
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
            )
            Image(
                painterResource(id = R.drawable.ic_launcher_background),
                contentDescription = stringResource(R.string.description),
                modifier = Modifier.size(
                    width = 200.dp, height = 500.dp
                )
            )
        }
    }

    //    @Preview
    @Composable
    fun ModifierBackgroundView() {
        Row {
            Box(
                Modifier
                    .size(50.dp)
                    .background(color = Color.Red)
            ) {
                Text("纯色", Modifier.align(Alignment.Center))
            }
            Spacer(Modifier.width(10.dp))
            Box(
                Modifier
                    .size(50.dp)
                    .background(brush = verticalGradientBrush)
            ) {
                Text("渐变色", Modifier.align(Alignment.Center))
            }
        }
    }

    //创建Brush渐变色
    val verticalGradientBrush = Brush.verticalGradient(
        colors = listOf(
            Color.Red,
            Color.Yellow,
            Color.White
        )
    )

    //    @Preview
    @Composable
    fun ModifierFillMaxSizeView() {
//        Box(Modifier.fillMaxSize().background(Color.Red))
//        Box(Modifier.fillMaxHeight().width(60.dp).background(Color.Red))
        Box(
            Modifier
                .fillMaxWidth()
                .height(60.dp)
                .background(Color.Red)
        )
    }

    //    @Preview
    @Composable
    fun ModifierBorderPaddingView() {
        Box(
            modifier = Modifier
                .padding(8.dp) //外间隙
                .border(2.dp, Color.Red, shape = RoundedCornerShape(2.dp)) //红色边框
                .padding(8.dp)//内间隙
        ) {
            Spacer(
                Modifier
                    .size(width = 100.dp, height = 10.dp)
                    .background(Color.Red)
            )
        }
    }

//    @Preview
    @Composable
    fun ModifierOffsetView() {
        Row(
            modifier = Modifier
                .fillMaxSize()
        ) {
//            Box(
//                modifier = Modifier
//                    .size(100.dp)
//                    .offset(x = 200.dp, y = 150.dp)
//                    .background(Color.Red)
//            )
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .offset { IntOffset(200.dp.roundToPx(), 150.dp.roundToPx()) }
                    .background(Color.Red)
            )
        }
    }

    class AScope {
        fun visitA() {}
    }

    class BScope {
        fun visitB() {}
    }

    fun funA(scope: AScope.() -> Unit) {
        scope(AScope())
    }

    fun funB(scope: BScope.() -> Unit) {
        scope(BScope())
    }

    fun main() {
        funA {
            funB {
                visitA()
            }
        }
    }

//    @Preview
    @Composable
    fun MatchParentModifierDemo() {
        Box {
            Box(modifier = Modifier
                .matchParentSize()   //matchParentSize 会适应填充的宽度 用fillMaxSize会填满屏幕
                .background(Color.LightGray)
            )
            UserInfo()
        }
    }

    @Composable
    fun UserInfo() {
        Row {
            Image(
                painterResource(id = R.drawable.ic_launcher_background),
                contentDescription = null,
            )
            Column {
                Text("Compose技术爱好者")
                Text("我的个人描述")
            }
        }
    }


    @Preview
    @Composable
    fun WeightModifierDemo() {
        Column(
            modifier = Modifier
                .width(300.dp)
                .height(200.dp)
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxSize()
                    .background(Color.White)
            )
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxSize()
                    .background(Color.Blue)
            )
            Box(
                modifier = Modifier
                .weight(1f)
                .fillMaxSize()
                .background(Color.Red)
            )
        }
    }

}