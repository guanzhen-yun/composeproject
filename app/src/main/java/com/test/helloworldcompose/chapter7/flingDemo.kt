package com.test.helloworldcompose.chapter7

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.VectorConverter
import androidx.compose.animation.core.calculateTargetValue
import androidx.compose.animation.core.tween
import androidx.compose.animation.splineBasedDecay
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.awaitTouchSlopOrCancellation
import androidx.compose.foundation.gestures.drag
import androidx.compose.foundation.gestures.forEachGesture
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.PointerInputChange
import androidx.compose.ui.input.pointer.consumePositionChange
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.positionChange
import androidx.compose.ui.input.pointer.positionChangeConsumed
import androidx.compose.ui.input.pointer.util.VelocityTracker
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.Velocity
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import kotlin.math.absoluteValue
import kotlin.math.roundToInt

fun sideDetect(parentSize: Int, size: Int, offset: Float): Float {
    return if (offset <= 0) {
        0f
    } else if (offset >= parentSize - size) {
        (parentSize - size).toFloat()
    } else {
        offset
    }
}

@Preview
@Composable
fun SwipeToSideExample(modifier: Modifier = Modifier) {
    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val width: Int = with(LocalDensity.current) { maxWidth.toPx() }.toInt()
        val height = with(LocalDensity.current) { maxHeight.toPx() }.toInt()
        Box(
            modifier = Modifier
                .size(45.dp)
                .dragToSide(width, height)
                .background(color = MaterialTheme.colors.primary, shape = CircleShape)
        )
    }
}

@Composable
fun Modifier.dragToSide(width: Int, height: Int): Modifier = composed {
    val animOffset = remember { Animatable(Offset(0f, 0f), Offset.VectorConverter) }
    offset {
        //Log.i("hj", "animOffset = ${animOffset.value.toString()}")
        IntOffset(animOffset.value.x.roundToInt(), animOffset.value.y.roundToInt())
    }.pointerInput(Unit) {
        // 用于计算抛掷衰减。
        val decay = splineBasedDecay<Offset>(this)
        //对触摸事件和 Animatable 使用挂起函数。
        coroutineScope {
            while (true) {
                // 检测touch down 事件.
                val firstDownPointerId = awaitPointerEventScope { awaitFirstDown().id }
                val velocityTracker = VelocityTracker()
                // 停止正在进行的动画
                animOffset.stop()
                //touch down 之后的一系列touch 事件
                awaitPointerEventScope {
                    drag(firstDownPointerId) { change ->
                        //边界检测防止小球移除到屏幕外面
                        val offsetX = sideDetect(
                            width,
                            size.width,
                            animOffset.value.x + change.positionChange().x
                        )
                        val offsetY = sideDetect(
                            height,
                            size.height,
                            animOffset.value.y + change.positionChange().y
                        )
                        //Log.i("hj", "offsetX = $offsetX , offsetY = $offsetY ")
                        //更新动画的坐标
                        launch {
                            animOffset.snapTo(Offset(offsetX, offsetY))
                        }
                        velocityTracker.addPosition(
                            change.uptimeMillis,
                            change.position
                        )
                    }
                }
                //touch事件结束，准备动画
                val velocity = velocityTracker.calculateVelocity()
                val targetOffset = decay.calculateTargetValue(
                    typeConverter = Offset.VectorConverter,
                    initialValue = animOffset.value,
                    initialVelocity = velocity.toOffset()
                )
                // 动画在到达边界时停止
                animOffset.updateBounds(
                    lowerBound = Offset(0f, 0f),
                    upperBound = Offset(
                        (width - size.width).toFloat(),
                        (height - size.height).toFloat()
                    )
                )
                launch {
                    if (targetOffset.x.absoluteValue <= width / 2f) {
                        animOffset.animateTo(targetValue = Offset(0f, targetOffset.y))
                    } else {
                        animOffset.animateTo(
                            targetValue = Offset(
                                (width - size.width).toFloat(),
                                targetOffset.y
                            )
                        )
                    }
                }
            }
        }
    }
}
val velocityTracker = VelocityTracker()
@Preview
@Composable
fun flingDemo() {
    var boxSize = 100.dp
    var offset = remember {
        Animatable(Offset.Zero, Offset.VectorConverter)
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Box(
            Modifier
                .size(boxSize)
                .offset {
                    IntOffset(offset.value.x.roundToInt(), offset.value.y.roundToInt())
                }
                .background(Color.Green)
                .pointerInput(Unit) {

                    coroutineScope {
                        forEachGesture {
                            var down = awaitPointerEventScope { awaitFirstDown() }
                            offset.stop()
                            awaitPointerEventScope {
                                var validDrag: PointerInputChange?
                                do {
                                    validDrag =
                                        awaitTouchSlopOrCancellation(down.id) { change, _ ->
                                            change.consumePositionChange()
                                        }
                                    if (validDrag != null) {
                                        drag(validDrag.id) {
                                            launch {
                                                offset.snapTo(
                                                    offset.value + it.positionChange()
                                                )
                                            }
                                            velocityTracker.addPosition(
                                                it.uptimeMillis,
                                                it.position
                                            )
                                        }
                                    }
                                } while (validDrag != null && validDrag.positionChangeConsumed())
                            }
                            val velocity = velocityTracker.calculateVelocity()
                            val decay = splineBasedDecay<Offset>(this)
                            var targetOffset = decay
                                .calculateTargetValue(
                                    Offset.VectorConverter, offset.value,
                                    velocity.toOffset()
                                )
                                .run {
                                    Offset(
                                        x.coerceIn(0f, 320.dp.toPx()),
                                        y.coerceIn(0f, 320.dp.toPx())
                                    )
                                }
                            launch {
                                offset.animateTo(
                                    targetOffset,
                                    tween(2000, easing = LinearOutSlowInEasing)
                                )
                            }
                        }
                    }
                }
        )
    }
}

fun Velocity.toOffset() = Offset(x, y)