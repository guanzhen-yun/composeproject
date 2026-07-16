package com.test.helloworldcompose.chapter9

import androidx.compose.foundation.Image
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import coil.compose.AsyncImagePainter
import coil.compose.rememberAsyncImagePainter
import coil.request.ImageRequest
import com.test.helloworldcompose.R

@Preview
@Composable
fun AsyncImagePainterDemo() {
    val painter = rememberAsyncImagePainter(
        model = ImageRequest.Builder(LocalContext.current)
            .data("https://pic-go-bed.oss-cn-beijing.aliyuncs.com/img/20220316151929.png")
            .build()
    )
    if (painter.state is AsyncImagePainter.State.Loading) {
        CircularProgressIndicator()
    }
    Image(
        painter = painter,
        contentDescription = stringResource(R.string.description)
    )
}
