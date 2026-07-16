package com.test.helloworldcompose.chapter2

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Share
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.test.helloworldcompose.R

class RowTest {

    @Preview
    @Composable
    fun RowView() {
        Surface(
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .padding(horizontal = 12.dp)
                .fillMaxWidth(),
            elevation = 10.dp
            ) {
            Column(
                modifier = Modifier.padding(12.dp),
            ) {
                Text(
                    text = "Jetpack Compose 是什么？",
                    style = MaterialTheme.typography.h6
                )
                Spacer(Modifier.padding(vertical = 5.dp))
                Text(
                    text = "Jetpack Compose 是用于构建原生Android界面的新工具包。它能简化并加快Android上的界面开发，使用更少的代码，强大的工具和直观的Kotlin API,让应用生动而精彩"
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    IconButton(onClick = { /*TODO*/ }) {
                        Icon(Icons.Filled.Favorite, null)
                    }
                    IconButton(onClick = { /*TODO*/ }) {
                        Icon(painterResource(id = R.mipmap.visibility), null)
                    }
                    IconButton(onClick = { /*TODO*/ }) {
                        Icon(Icons.Filled.Share, null)
                    }
                }
            }
        }
    }
}