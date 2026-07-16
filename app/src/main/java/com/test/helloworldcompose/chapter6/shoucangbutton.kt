package com.test.helloworldcompose.chapter6

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.animateColor
import androidx.compose.animation.core.animateDp
import androidx.compose.animation.core.animateInt
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.updateTransition
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.test.helloworldcompose.ui.theme.Purple500

//Compose实现收藏按钮动画效果
data class UiState(
    val backgroundColor: Color,
    val textColor: Color,
    val roundedCorner: Int,
    val buttonWidth: Dp
)

enum class ButtonState(val ui: UiState) {
    Idle(UiState(Purple500, Color.White, 50, 60.dp)),
    Pressed(UiState(Color.White, Purple500, 6, 300.dp))
}

@OptIn(ExperimentalAnimationApi::class)
@Preview
@Composable
fun AnimatedFavButton(modifier: Modifier = Modifier) {
    var buttonState by remember { mutableStateOf(ButtonState.Idle) }
    Box(modifier) {
        AnimatedContent(
            targetState = buttonState,
            transitionSpec = {
                fadeIn(tween(durationMillis = 3000)) with
                        fadeOut(tween(durationMillis = 3000))
            }) { state ->
            Button(
                border = BorderStroke(1.dp, Purple500),
                modifier = Modifier.size(state.ui.buttonWidth, height = 60.dp),
                shape = RoundedCornerShape(state.ui.roundedCorner),
                colors = ButtonDefaults.buttonColors(state.ui.backgroundColor),
                onClick = {
                    if (buttonState == ButtonState.Idle) buttonState =
                        ButtonState.Pressed else buttonState = ButtonState.Idle
                }
            ) {
                if (buttonState == ButtonState.Idle) {
                    //圆形Icon
                    Icon(
                        tint = state.ui.textColor,
                        imageVector = Icons.Default.Favorite,
                        modifier = Modifier.size(24.dp),
                        contentDescription = null
                    )
                } else {
                    //圆角矩形附带文字Icon
                    Row {
                        Icon(
                            tint = state.ui.textColor,
                            imageVector = Icons.Default.FavoriteBorder,
                            modifier = Modifier
                                .size(24.dp)
                                .align(Alignment.CenterVertically),
                            contentDescription = null
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Text(
                            "ADD TO FAVORIRES!",
                            softWrap = false,
                            modifier = Modifier.align(Alignment.CenterVertically),
                            color = state.ui.textColor
                        )
                    }
                }
            }
        }
    }
}

val animationDuration = 300

@Preview
@Composable
fun AnimatedFavButton2(modifier: Modifier = Modifier) {
    var buttonState by remember { mutableStateOf(ButtonState.Idle) }
    val transition = updateTransition(targetState = buttonState, label = "")
    val backgroundColor by transition.animateColor(transitionSpec = {
        tween(durationMillis = animationDuration)
    }) { it.ui.backgroundColor }
    val textColor by transition.animateColor(transitionSpec = {
        tween(durationMillis = animationDuration)
    }) { it.ui.textColor }
    val roundedCorner by transition.animateInt(transitionSpec = {
        tween(durationMillis = animationDuration)
    }) { it.ui.roundedCorner }
    val buttonWidth by transition.animateDp(transitionSpec = {
        tween(durationMillis = animationDuration)
    }) { it.ui.buttonWidth }
    Box(modifier) {
        Button(
            border = BorderStroke(1.dp, Purple500),
            modifier = Modifier.size(buttonWidth, height = 60.dp),
            shape = RoundedCornerShape(roundedCorner),
            colors = ButtonDefaults.buttonColors(backgroundColor),
            onClick = {
                if (buttonState == ButtonState.Idle) buttonState =
                    ButtonState.Pressed else buttonState = ButtonState.Idle
            }
        ) {
            if (buttonState == ButtonState.Idle) {
                //圆形Icon
                Icon(
                    tint = textColor,
                    imageVector = Icons.Default.Favorite,
                    modifier = Modifier.size(24.dp),
                    contentDescription = null
                )
            } else {
                //圆角矩形附带文字Icon
                Row {
                    Icon(
                        tint = textColor,
                        imageVector = Icons.Default.FavoriteBorder,
                        modifier = Modifier
                            .size(24.dp)
                            .align(Alignment.CenterVertically),
                        contentDescription = null
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Text(
                        "ADD TO FAVORIRES!",
                        softWrap = false,
                        modifier = Modifier.align(Alignment.CenterVertically),
                        color = textColor
                    )
                }
            }
        }
    }
}

@Preview
@Composable
fun AnimatedFavDemo() {
    Column {
        AnimatedFavButton(Modifier.height(100.dp))
        AnimatedFavButton2(Modifier.height(100.dp))
    }
}