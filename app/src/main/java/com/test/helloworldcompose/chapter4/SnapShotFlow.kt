package com.test.helloworldcompose.chapter4

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.snapshotFlow

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun snapShotFlow() {

    val pagerState = rememberPagerState(4)

    LaunchedEffect(pagerState) {
       snapshotFlow { pagerState.currentPage }
           .collect { page ->

           }
    }

    HorizontalPager(
        state = pagerState,
        pageCount = 4
    ) { page ->

    }
}