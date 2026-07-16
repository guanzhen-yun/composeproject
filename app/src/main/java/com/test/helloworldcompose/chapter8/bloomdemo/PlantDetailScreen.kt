package com.test.helloworldcompose.chapter8.bloomdemo

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.paddingFromBaseline
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.test.helloworldcompose.ui.theme.gray
import com.test.helloworldcompose.ui.theme.h2
import com.test.helloworldcompose.ui.theme.white

@Composable
fun PlantDetailScreen(navController: NavController, plantId: String?) {
    Column(
        Modifier
            .fillMaxSize()
            .background(white)
            .padding(horizontal = 16.dp)
    ) {
        Text(
            text = plantId.toString(),
            style = h2,
            color = gray,
            modifier = Modifier
                .fillMaxWidth()
                .paddingFromBaseline(top = 24.dp, bottom = 16.dp)
        )
    }
}