package com.test.helloworldcompose.chapter5

import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material.Divider
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.IntrinsicMeasurable
import androidx.compose.ui.layout.IntrinsicMeasureScope
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.layout.Measurable
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.layout.MeasureResult
import androidx.compose.ui.layout.MeasureScope
import androidx.compose.ui.layout.layoutId
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.dp
import com.test.helloworldcompose.ui.theme.LayoutsCodelabTheme

//固有特性测量
@Composable
fun TwoTexts(modifier: Modifier = Modifier, text1: String, text2: String) {
    Row(modifier = modifier.height(IntrinsicSize.Min)) {
        Text(
            modifier = Modifier
                .weight(1f)
                .padding(start = 4.dp)
                .wrapContentWidth(Alignment.Start),
            text = text1
        )
        Divider(color = Color.Black, modifier = Modifier.fillMaxHeight().width(1.dp))
        Text(
            modifier = Modifier
                .weight(1f)
                .padding(end = 4.dp)
                .wrapContentWidth(Alignment.End),
            text = text2
        )
    }
}

@Preview
@Composable
fun TwoTextsPreview() {
    LayoutsCodelabTheme {
        Surface {
            TwoTexts(text1 = "Hi", text2 = "there")
        }
    }
}

@Composable
fun IntrinsicRow(
    modifier: Modifier, content: @Composable () -> Unit) {
    Layout (
        content = content,
        modifier = modifier,
        measurePolicy = object : MeasurePolicy {
            override fun MeasureScope.measure(
                measurables: List<Measurable>,
                constraints: Constraints
            ): MeasureResult {
                val dividerConstraints = constraints.copy(minWidth = 0)
                val mainPlaceables = measurables.filter {
                    it.layoutId == "main"
                }.map {
                    it.measure(constraints)
                }
                val dividerPlaceable = measurables.first { it.layoutId == "divider" }.measure(dividerConstraints)
                val midPos = constraints.maxWidth / 2
                return layout(constraints.maxWidth, constraints.maxHeight) {
                    mainPlaceables.forEach {
                        it.placeRelative(0, 0)
                    }
                    dividerPlaceable.placeRelative(midPos, 0)
                }
            }

            override fun IntrinsicMeasureScope.minIntrinsicHeight(
                measurables: List<IntrinsicMeasurable>,
                width: Int
            ): Int {
                var maxHeight = 0
                measurables.forEach {
                    maxHeight = it.minIntrinsicHeight(width).coerceAtLeast(maxHeight)
                }
                return maxHeight
            }

//            override fun IntrinsicMeasureScope.maxIntrinsicHeight(
//                measurables: List<IntrinsicMeasurable>,
//                width: Int
//            ): Int {
//                TODO("Not yet implemented")
//            }

//            override fun IntrinsicMeasureScope.maxIntrinsicWidth(
//                measurables: List<IntrinsicMeasurable>,
//                height: Int
//            ): Int {
//                TODO("Not yet implemented")
//            }
//
//            override fun IntrinsicMeasureScope.minIntrinsicWidth(
//                measurables: List<IntrinsicMeasurable>,
//                height: Int
//            ): Int {
//                TODO("Not yet implemented")
//            }
        }
    )
}

//IntrinsicSize.Min 对应的 minIntrinsicHeight方法
@Preview
@Composable
fun TwoTextsPreview2() {
    IntrinsicRow(
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
    ) {
        Text(
            text = "Left",
            modifier = Modifier
                .wrapContentWidth(Alignment.Start)
                .layoutId("main")
        )
        Divider(color = Color.Black,
            modifier = Modifier
                .width(4.dp)
                .fillMaxHeight()
                .layoutId("divider")
        )
        Text(
            text = "Right",
            Modifier
                .wrapContentWidth(Alignment.End)
                .layoutId("main")
        )
    }
}