package com.test.helloworldcompose.chapter2

import androidx.activity.ComponentActivity
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.material.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.test.helloworldcompose.R

class ImageActivity : ComponentActivity() {

    @Preview
    @Composable
    fun IconTestView() {
        Column {
//            Icon(imageVector = ImageVector.vectorResource(id = ), contentDescription = )
            Icon(bitmap = ImageBitmap.imageResource(id = R.mipmap.visibility), contentDescription = "图片资源")
            Icon(painter = painterResource(id = R.mipmap.visibility), contentDescription = "任意类型资源")
        }
    }

    @Preview
    @Composable
    fun IconTestView2() {
        Icon(
            imageVector = Icons.Filled.Favorite,
            contentDescription = null,
            tint = Color.Red
        )
    }

    @Preview
    @Composable
    fun ImageTestView() {
        Column {
            Image(
                imageVector = Icons.Filled.Favorite,
                contentDescription = null,
                colorFilter = ColorFilter.tint(color = Color.Red, blendMode = BlendMode.SrcIn)
            )
//            Image(
//                imageVector = Icons.Filled.Favorite,
//                contentDescription = null,
//                colorFilter = ColorFilter.colorMatrix(colorMatrix = ColorMatrix(FloatArray(2)))
//            )
            Image(
                imageVector = Icons.Filled.Favorite,
                contentDescription = null,
                colorFilter = ColorFilter.lighting(multiply = Color.White, add = Color.Black)
            )
        }
    }
}