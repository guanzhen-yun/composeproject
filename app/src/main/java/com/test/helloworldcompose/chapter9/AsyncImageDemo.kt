package com.test.helloworldcompose.chapter9

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.test.helloworldcompose.R

@Preview
@Composable
fun AsyncImageDemo() {
    AsyncImage(
        model = "https://pic-go-bed.oss-cn-beijing.aliyuncs.com/img/20220316151929.png",
        contentDescription = stringResource(R.string.description)
    )
}

@Preview
@Composable
fun AsyncImageDemo2() {
    AsyncImage(
        model = ImageRequest.Builder(LocalContext.current)
            .data("https://pic-go-bed.oss-cn-beijing.aliyuncs.com/img/20220316151929.png")
            .crossfade(true)
            .build(),
        contentDescription = stringResource(R.string.description),
        placeholder = painterResource(id = R.drawable.peace_lily),
        error = painterResource(id = R.drawable.peace_lily),
        onSuccess = {
            Log.d("你妹", "success")
        }
    )
}