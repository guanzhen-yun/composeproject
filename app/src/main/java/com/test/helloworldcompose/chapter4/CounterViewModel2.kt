package com.test.helloworldcompose.chapter4

import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

class CounterViewModel2 : ViewModel() {
    private val _counter = mutableStateOf(0)
    val counter: State<Int> = _counter
    fun increment() {
        _counter.value += 1
    }
    fun decrement() {
        if (_counter.value > 1) {
            _counter.value -= 1
        }
    }
}

@Preview
@Composable
fun counterScreen() {
    val viewModel: CounterViewModel2 = viewModel()
    CounterComponent2(viewModel.counter.value, viewModel::increment, viewModel::decrement)
}