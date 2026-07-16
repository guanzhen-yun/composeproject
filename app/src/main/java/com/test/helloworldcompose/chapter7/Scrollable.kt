package com.test.helloworldcompose.chapter7

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.layout
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.max
import com.test.helloworldcompose.ui.theme.BloomTheme

val plantList = listOf("花", "草", "树", "木")

@Preview
@Composable
fun PlantCardListPreview() {
    var scrollState = rememberScrollState()
    Row (
        modifier = Modifier
            .height(136.dp)
            .fillMaxWidth()
            .horizontalScroll(scrollState),
    ) {
      repeat(plantList.size) {
          Text(
              text = plantList[it],
              modifier = Modifier
                  .width(200.dp)
                  .background(Color.Red)
                  .fillMaxHeight()
                  .wrapContentSize(Alignment.Center),
          )
          Spacer(modifier = Modifier.width(2.dp))
      }
    }
}

@Preview
@Composable
fun PlantCardListPreview2() {
    var scrollState = rememberScrollState()
    Column (
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState),
    ) {
        repeat(plantList.size) {
            Text(
                text = plantList[it],
                modifier = Modifier
                    .height(400.dp)
                    .background(Color.Red)
                    .fillMaxWidth()
                    .wrapContentSize(Alignment.Center),
            )
            Spacer(modifier = Modifier.height(1.dp))
        }
    }
}

@Preview
@Composable
fun PlantCardListPreview3() {
    BloomTheme{
        var scrollState = rememberScrollState()
        Row(
            modifier = Modifier
                .height(136.dp)
                .scrollable(scrollState, Orientation.Horizontal, reverseDirection = true)
                .layout { measurable, constraints ->
                    val childConstraints = constraints.copy(
                        maxWidth = Constraints.Infinity
                    )
                    val placeable = measurable.measure(childConstraints)
                    val width = placeable.width.coerceAtMost(constraints.maxWidth)
                    val height = placeable.height.coerceAtMost(constraints.maxHeight)
                    val scrollDistance = placeable.width - width
                    layout(width, height) {
                        val scroll = scrollState.value.coerceIn(0, scrollDistance)
                        val xOffset = -scroll
                        placeable.placeRelativeWithLayer(xOffset, 0)
                    }
                }
        ) {
            repeat(plantList.size) {
                Text(
                    text = plantList[it],
                    modifier = Modifier
                        .width(200.dp)
                        .background(Color.Red)
                        .fillMaxHeight()
                        .wrapContentSize(Alignment.Center),
                )
                Spacer(modifier = Modifier.width(2.dp))
            }
        }
    }
}

