package com.test.helloworldcompose.chapter4

import androidx.compose.foundation.layout.Column
import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview

data class Movie(val id: String, val name: String)

@Composable
fun MoviesScreen(movies: List<Movie>) {
    Column {
        for (movie in movies) {
            key(movie.id) {
                MovieOverview(movie)
            }
        }
    }
}

@Composable
fun MovieOverview(mopvie: Movie) {

}

class MutableData(var data: String)

@Preview
@Composable
fun MutableDemo() {
    var mutable = remember { MutableData("Hello") }
    var state by remember { mutableStateOf(false) }
    if (state) {
        mutable.data = "World"
    }
    Button(onClick = { state = true }) {
        WrapperText(mutable)
    }
}

@Composable
fun WrapperText(data: MutableData) {
    Text(data.data)
}