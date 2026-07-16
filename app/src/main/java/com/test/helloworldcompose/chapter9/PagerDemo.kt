package com.test.helloworldcompose.chapter9

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.google.accompanist.pager.ExperimentalPagerApi
import com.google.accompanist.pager.HorizontalPager
import com.google.accompanist.pager.rememberPagerState
import kotlinx.coroutines.launch

@OptIn(ExperimentalPagerApi::class)
@Preview
@Composable
fun PagerDemo() {
    val pagerState = rememberPagerState()
    val scope = rememberCoroutineScope()

    HorizontalPager(
        count = 3,
        modifier = Modifier.fillMaxSize(),
        state = pagerState
    ) { page ->
        when(page) {
            0 -> ColorBox(Color.Black)
            1 -> ColorBox(Color.Red)
            2 -> ColorBox(Color.Blue)
        }
    }

    LaunchedEffect(Unit) {
        scope.launch {
            pagerState.scrollToPage(2)
//            pagerState.animateScrollToPage(2)
        }
    }
}

@Composable
fun ColorBox(color: Color) {
    Box(
        Modifier
            .fillMaxSize()
            .background(color))
}