package com.test.helloworldcompose.chapter5

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.test.helloworldcompose.R

@Preview
@Composable
fun drawWithContent() {
    Box(modifier = Modifier
        .size(300.dp)
        .padding(50.dp)
        .drawWithContent {
            drawCircle(
                color = Color.Green,
                style = Stroke(width = 60.dp.toPx()),
                center = Offset(drawContext.size.width / 2f, drawContext.size.height / 2f)
            )
            drawContent()
            drawCircle(
                color = Color.Red,
                style = Stroke(width = 20.dp.toPx()),
                center = Offset(drawContext.size.width / 2f, drawContext.size.height / 2f)
            )
        }
        .background(Color.Black),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "AAAA",
            color = Color.White,
            fontSize = 30.sp,
        )
    }
}

@Preview
@Composable
fun drawBefore() {
    Box(
        modifier = Modifier.size(150.dp),
        contentAlignment = Alignment.Center
    ) {
        Card(
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .size(100.dp)
                .drawWithContent {
                    drawContent()
                    drawCircle(
                        Color(0xffe7614e),
                        18.dp.toPx() / 2,
                        center = Offset(drawContext.size.width / 2, 0f)
                    )
                }
        ) {
            Image(painter = painterResource(id = R.drawable.jungle_vibes), contentDescription = "Diana")
        }
    }
}

@Preview
@Composable
fun drawBehind() {
    Box(
        modifier = Modifier.size(150.dp),
        contentAlignment = Alignment.Center
    ) {
        Card(
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .size(100.dp)
                .drawBehind {
                    drawCircle(
                        Color(0xffe7614e),
                        18.dp.toPx() / 2,
                        center = Offset(drawContext.size.width / 2, 0f)
                    )
                }
        ) {
            Image(painter = painterResource(id = R.drawable.jungle_vibes), contentDescription = "Diana")
        }
    }
}

@Preview
@Composable
fun DrawFuwa() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        val transition = rememberInfiniteTransition()
        val alpha by transition.animateFloat(initialValue = 0f, targetValue = 1f, animationSpec = infiniteRepeatable(
         animation = tween(2000, easing = LinearEasing), repeatMode = RepeatMode.Reverse)
        )
        var context = LocalContext.current
        Box(
            modifier = Modifier
                .size(340.dp, 300.dp)
                .drawWithCache {
                    val beibeiImage = ImageBitmap.imageResource(context.resources, R.drawable.jungle_vibes)
                    val niniImage = ImageBitmap.imageResource(context.resources, R.drawable.tiny_terrariums)
                    onDrawBehind {
                        drawImage(
                            image = beibeiImage,
                            dstSize = IntSize(100.dp.roundToPx(), 100.dp.roundToPx()),
                            dstOffset = IntOffset.Zero,
                            alpha = alpha
                        )
                        drawImage(
                            image = niniImage,
                            dstSize = IntSize(100.dp.roundToPx(), 100.dp.roundToPx()),
                            dstOffset = IntOffset(180.dp.roundToPx(), 120.dp.roundToPx()),
                            alpha = alpha
                        )
                    }
                }
        )
    }
}




