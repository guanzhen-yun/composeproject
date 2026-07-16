package com.test.helloworldcompose.chapter8

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class ExampleActivity : ComponentActivity() {
    private val exampleViewModel: ExampleView2Model by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                exampleViewModel.user.collect { user ->
                    //更新UI
                    Log.e("你妹", user!!.name)
                }
            }
        }
        exampleViewModel.loadUser()
    }
}