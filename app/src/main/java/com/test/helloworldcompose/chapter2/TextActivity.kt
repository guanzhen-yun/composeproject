package com.test.helloworldcompose.chapter2

import android.util.Log
import androidx.activity.ComponentActivity
import androidx.compose.foundation.text.ClickableText
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.ParagraphStyle
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.test.helloworldcompose.R

class TextActivity : ComponentActivity() {

    //    @Preview
    @Composable
    fun textView() {
        Text(text = "Hello World")
    }

    //    @Preview
    @Composable
    fun textView2() {
        Text(text = stringResource(R.string.hello_world))
    }

    //    @Preview
    @Composable
    fun textView3() {
        Text(text = "Hello World\n" + "Goodbye World")
    }

    //    @Preview
    @Composable
    fun textView4() {
        Text(
            text = "Hello World\n" + "Goodbye World",
            style = TextStyle(
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                background = Color.Cyan,
                lineHeight = 35.sp
            )
        )
    }

    //    @Preview
    @Composable
    fun textView5() {
        Text(
            text = "Hello World",
            style = TextStyle(
                color = Color.Gray,
                letterSpacing = 4.sp
            )
        )
    }

    //    @Preview
    @Composable
    fun textView6() {
        Text(
            text = "Hello World",
            style = TextStyle(
                textDecoration = TextDecoration.LineThrough
            )
        )
    }

    //    @Preview
    @Composable
    fun textView7() {
        Text(
            text = "Hello World",
            style = MaterialTheme.typography.h6.copy(fontStyle = FontStyle.Italic)
        )
    }

    //    @Preview
    @Composable
    fun textView8() {
        Text(
            text = "你好世界，我正在使用JetPack Compose框架来开发我的App界面",
            style = MaterialTheme.typography.body1
        )
    }

    //    @Preview
    @Composable
    fun textView9() {
        Text(
            text = "你好世界，我正在使用JetPack Compose框架来开发我的App界面",
            style = MaterialTheme.typography.body1,
            maxLines = 1
        )
    }

    //    @Preview
    @Composable
    fun textView10() {
        Text(
            text = "你好世界，我正在使用JetPack Compose框架来开发我的App界面",
            style = MaterialTheme.typography.body1,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }

//    @Preview
    @Composable
    fun textView11() {
        Text(text = "Hello World")
    }

//    @Preview
    @Composable
    fun textView12() {
        Text(text = "Hello World", fontFamily = FontFamily.Monospace)
    }

//    @Preview
    @Composable
    fun textView13() {
        Text(text = "Hello World", fontFamily = FontFamily.Cursive)
    }

//    @Preview
    @Composable
    fun textView14() {
        Text(
            text = buildAnnotatedString {
                withStyle(style = SpanStyle(fontSize = 24.sp)) {
                    append("你现在学习的章节是")
                }
                withStyle(
                    style = SpanStyle(
                        fontWeight = FontWeight.W900,
                        fontSize = 24.sp
                    )
                ) {
                    append("Text")
                }
                append("\n")
                withStyle(style = ParagraphStyle(lineHeight = 25.sp)) {
                    append("在刚刚讲过的内容中，我们学会了如何应用文字样式，以及如何限制文本的行数和处理溢出的视觉效果。")
                }
                append("\n")
                append("现在，我们正在学习")
                withStyle(
                    style = SpanStyle(
                        fontWeight = FontWeight.W900,
                        textDecoration = TextDecoration.Underline,
                        color = Color(0xFF59A869)
                    )
                ) {
                    append("AnnotatedString")
                }
            })
    }

    val annotatedText = buildAnnotatedString {

        withStyle(style = ParagraphStyle(lineHeight = 25.sp)) {
            pushStringAnnotation(
                tag = "URL",
                annotation = "https://jetpackcompose.cn/docs/elements/text"
            )
            withStyle(
                style = SpanStyle(
                    fontWeight = FontWeight.W900,
                    textDecoration = TextDecoration.Underline,
                    color = Color(0xFF59A869)
                )
            ) {
                append("AnnotatedString")
            }
            pop()
        }
    }

    @Preview
    @Composable
    fun textView15() {
        ClickableText(
            text = annotatedText,
            onClick = { offset ->
                annotatedText.getStringAnnotations(
                    tag = "URL",
                    start = offset,
                    end = offset
                ).firstOrNull()
                    ?.let { annotation ->
                        openURL(annotation.item)
                    }
            }
        )
    }

    private fun openURL(item: String) {
        Log.e("Text","OpenUrl: " + item)
    }

    @Preview
    @Composable
    fun textView16() {
        SelectionContainer {
            Text("我是可以被复制的文字")
        }
    }
}