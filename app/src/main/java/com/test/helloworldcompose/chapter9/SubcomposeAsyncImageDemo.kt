package com.test.helloworldcompose.chapter9

import androidx.compose.material.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import coil.compose.AsyncImagePainter
import coil.compose.SubcomposeAsyncImage
import coil.compose.SubcomposeAsyncImageContent
import coil.request.ImageRequest
import com.test.helloworldcompose.R

@Preview
@Composable
fun SubcomposeAsyncImageDemo() {
    SubcomposeAsyncImage(
        model = "https://pic-go-bed.oss-cn-beijing.aliyuncs.com/img/20220316151929.png",
        loading = {
            CircularProgressIndicator()
        },
        contentDescription = stringResource(R.string.description)
    )
}

@Preview
@Composable
fun SubcomposeAsyncImageDemo2() {
    SubcomposeAsyncImage(
        model = "https://pic-go-bed.oss-cn-beijing.aliyuncs.com/img/20220316151929.png",
        contentDescription = stringResource(R.string.description)
    ) {
        if (painter.state is AsyncImagePainter.State.Loading || painter.state is AsyncImagePainter.State.Error) {
            CircularProgressIndicator()
        } else {
            SubcomposeAsyncImageContent()
        }
    }
}

@Preview
@Composable
fun SubcomposeAsyncImageDemo3() {
    SubcomposeAsyncImage(
        model = ImageRequest
            .Builder(LocalContext.current)
            .data("https://pic-go-bed.oss-cn-beijing.aliyuncs.com/img/20220316151929.png")
            .size(1920,1080)
            .build(),
        contentDescription = stringResource(R.string.description)
    ) {
        if (painter.state is AsyncImagePainter.State.Loading || painter.state is AsyncImagePainter.State.Error) {
            CircularProgressIndicator()
        } else {
            SubcomposeAsyncImageContent()
        }
    }
}