package com.test.helloworldcompose.chapter11.screens.explorer

import android.annotation.SuppressLint
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.core.tween
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.with
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.SmallFloatingActionButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.test.helloworldcompose.R

@SuppressLint("UnusedContentLambdaTargetStateParameter")
@OptIn(ExperimentalAnimationApi::class)
@Composable
fun ExplorerFab(
    boxScope: BoxScope,
    targetState: Float,
    editAction: () -> Unit,
    arrowAction: () -> Unit,
) {
    boxScope.apply {
        Surface(
            modifier = Modifier
                .align(Alignment.BottomEnd),
            color = Color.Transparent
        ) {
            AnimatedContent(
                targetState = targetState,
                transitionSpec = {
                    scaleIn(tween(400)) with scaleOut()
                }
            ) {
                when (targetState) {
                    0f -> {
                        ExtendedFloatingActionButton(
                            onClick = {
                                editAction()
                            },
                            modifier = Modifier.padding(10.dp)
                        ) {
                            Icon(Icons.Rounded.Edit, null)
                            Spacer(Modifier.size(ButtonDefaults.IconSpacing))
                            Text(text = "发表新鲜事")
                        }
                    }
                    1f -> {
                        SmallFloatingActionButton(
                            onClick = {
                                arrowAction()
                            },
                            modifier = Modifier.padding(10.dp)
                        ) {
                            Icon(painterResource(id = R.drawable.arrow_upward), null)
                        }
                    }
                }
            }
        }
    }
}