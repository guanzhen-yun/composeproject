package com.test.helloworldcompose.chapter2

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ChainStyle
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import com.test.helloworldcompose.R

class ConstraintLayoutTest {
    //    @Preview
    @Composable
    fun ConstraintLayoutView() {
//        val portraitImageRef = remember { createRef() }
//        val usernameTextRef = remember { createRef() }
//        val (portraitImageRef, usernameTextRef) = remember { createRefs() }

        ConstraintLayout(
            modifier = Modifier
                .width(300.dp)
                .height(100.dp)
                .padding(10.dp)
        ) {
            val portraitImageRef = remember { createRef() }
            Image(
                painter = painterResource(id = R.mipmap.visibility),
                contentDescription = stringResource(R.string.description),
                modifier = Modifier.constrainAs(portraitImageRef) {
                    top.linkTo(parent.top)
                    bottom.linkTo(parent.bottom)
                    start.linkTo(parent.start)
                }
            )
        }
    }

    //    @Preview
    @Composable
    fun ConstraintLayoutView2() {
        ConstraintLayout(
            modifier = Modifier
                .width(300.dp)
                .height(100.dp)
                .padding(10.dp)
        ) {
            val (portraitImageRef, usernameTextRef, desTextRef) = remember { createRefs() }
            Image(
                painter = painterResource(id = R.mipmap.visibility),
                contentDescription = stringResource(R.string.description),
                modifier = Modifier.constrainAs(portraitImageRef) {
                    top.linkTo(parent.top)
                    bottom.linkTo(parent.bottom)
                    start.linkTo(parent.start)
                }
            )
            Text(
                text = "Compose 技术爱好者",
                fontSize = 16.sp,
                textAlign = TextAlign.Left,
                modifier = Modifier.constrainAs(usernameTextRef) {
                    top.linkTo(portraitImageRef.top)
                    start.linkTo(portraitImageRef.end, 10.dp)
                }
            )
            Text(
                text = "我的个人描述...",
                fontSize = 14.sp,
                color = Color.Gray,
                fontWeight = FontWeight.Light,
                modifier = Modifier.constrainAs(desTextRef) {
                    top.linkTo(usernameTextRef.bottom, 5.dp)
                    start.linkTo(portraitImageRef.end, 10.dp)
                }
            )
        }
    }

//    @Preview
    @Composable
    fun ConstraintLayoutView3() {
        ConstraintLayout(
            modifier = Modifier
                .width(300.dp)
                .height(120.dp)
                .padding(10.dp)
        ) {
            val (portraitImageRef, usernameTextRef, desTextRef) = remember { createRefs() }
            Image(
                painter = painterResource(id = R.mipmap.visibility),
                contentDescription = stringResource(R.string.description),
                modifier = Modifier.constrainAs(portraitImageRef) {
                    top.linkTo(parent.top)
                    bottom.linkTo(parent.bottom)
                    start.linkTo(parent.start)
                }
            )
            Text(
                text = "一个名字特别特别特别特别特别长的用户名",
                fontSize = 16.sp,
                textAlign = TextAlign.Left,
                modifier = Modifier.constrainAs(usernameTextRef) {
                    top.linkTo(portraitImageRef.top)
                    start.linkTo(portraitImageRef.end, 10.dp)
                    end.linkTo(parent.end, 10.dp)
                    width = Dimension.preferredWrapContent
                }
            )
            Text(
                text = "我的个人描述...",
                fontSize = 14.sp,
                color = Color.Gray,
                fontWeight = FontWeight.Light,
                modifier = Modifier.constrainAs(desTextRef) {
                    top.linkTo(usernameTextRef.bottom, 5.dp)
                    start.linkTo(portraitImageRef.end, 10.dp)
                }
            )
        }
    }

//    @Preview
    @Composable
    fun ConstraintLayoutView4() {
        ConstraintLayout(
            modifier = Modifier
                .width(300.dp)
                .height(120.dp)
                .padding(10.dp)
        ) {
            val (usernameTextRef, passwordTextRef, usernameInputRef, passwordInputRef, dividerRef) =
                remember { createRefs() }
            val barrier = createEndBarrier(usernameTextRef, passwordTextRef)
            Text(
                text = "用户名",
                fontSize = 16.sp,
                textAlign = TextAlign.Left,
                modifier = Modifier.constrainAs(usernameTextRef) {
                    top.linkTo(parent.top, 20.dp)
                    start.linkTo(parent.start, 20.dp)
                })
            Text(
                text = "密码",
                fontSize = 16.sp,
                textAlign = TextAlign.Left,
                modifier = Modifier.constrainAs(passwordTextRef) {
                    top.linkTo(usernameTextRef.bottom, 20.dp)
                    start.linkTo(parent.start, 20.dp)
                })
            OutlinedTextField(
                value = "",
                onValueChange = {},
                modifier = Modifier.constrainAs(usernameInputRef) {
                    start.linkTo(barrier, 10.dp)
                    top.linkTo(usernameTextRef.top)
                    bottom.linkTo(usernameTextRef.bottom)
                    height = Dimension.fillToConstraints
                }
            )
            OutlinedTextField(
                value = "",
                onValueChange = {},
                modifier = Modifier.constrainAs(passwordInputRef) {
                    start.linkTo(barrier, 10.dp)
                    top.linkTo(passwordTextRef.top)
                    bottom.linkTo(passwordTextRef.bottom)
                    height = Dimension.fillToConstraints
                }
            )
        }
    }

    @Preview
    @Composable
    fun ConstraintLayoutView5() {
        ConstraintLayout(
            modifier = Modifier
                .width(300.dp)
                .height(350.dp)
        ) {
            val (userPortraitBackgroundRef, userPortraitImgRef, usernameTextRef) =
                remember { createRefs() }
            val guideline = createGuidelineFromTop(0.2f)
            Box(modifier = Modifier
                .constrainAs(userPortraitBackgroundRef) {
                    top.linkTo(parent.top)
                    bottom.linkTo(guideline)
                    height = Dimension.fillToConstraints
                    width = Dimension.matchParent
                }
                .background(Color(0xFF1E9FFF))
            )
            Image(
                painter = painterResource(id = R.mipmap.visibility),
                contentDescription = stringResource(R.string.description),
                modifier = Modifier
                    .constrainAs(userPortraitImgRef) {
                        top.linkTo(guideline)
                        bottom.linkTo(guideline)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                    }
                    .size(100.dp)
                    .clip(CircleShape)
                    .border(width = 2.dp, color = Color(0xFF5FB878), shape = CircleShape)
            )
            Text(
                text = "Compose技术爱好者",
                fontSize = 16.sp,
                textAlign = TextAlign.Left,
                modifier = Modifier.constrainAs(usernameTextRef) {
                    top.linkTo(userPortraitImgRef.bottom, 10.dp)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                })
        }
    }

    @Preview
    @Composable
    fun ConstraintLayoutView6() {
        ConstraintLayout(
            modifier = Modifier
                .width(300.dp)
                .height(350.dp)
                .background(Color.Black)
        ) {
            val (quotesFirstLineRef, quotesSecondLineRef, quotesThirdLineRef, quotesForthLineRef) =
                remember { createRefs() }
            createVerticalChain(quotesFirstLineRef, quotesSecondLineRef, quotesThirdLineRef, quotesForthLineRef, chainStyle = ChainStyle.Spread)
            Text(
                text = "寄蜉蝣于天地",
                color = Color.White,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .constrainAs(quotesFirstLineRef) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                    }
            )
            Text(
                text = "渺沧海之一粟",
                color = Color.White,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .constrainAs(quotesSecondLineRef) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                    }
            )
            Text(
                text = "哀吾生之须臾",
                color = Color.White,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .constrainAs(quotesThirdLineRef) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                    }
            )
            Text(
                text = "羡长江之无穷",
                color = Color.White,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .constrainAs(quotesForthLineRef) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                    }
            )
        }
    }
}