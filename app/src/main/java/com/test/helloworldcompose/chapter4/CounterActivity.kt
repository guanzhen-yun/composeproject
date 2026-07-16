package com.test.helloworldcompose.chapter4

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.test.helloworldcompose.databinding.ActivityCounterBinding

//SystemClock.sleep(6000);//故意响应超时导致ANR

class CounterActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCounterBinding
    private val viewModel by viewModels<CounterViewModel>()

//    private var counter: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCounterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        requestPermissions(arrayOf("android.permission.WRITE_EXTERNAL_STORAGE"), 100)

        binding.incrementBtn.setOnClickListener {
            viewModel.increment()
        }

        binding.decrementBtn.setOnClickListener {
            viewModel.decrement()
//
//            GlobalScope.launch(Dispatchers.IO) {
//                // 模拟耗时操作，例如网络请求或数据库操作
//
//                withContext(Dispatchers.Main) {
//                    // 回到主线程更新UI
//                }
//            }
        }

        viewModel.counter.observe(this) { counter ->
            binding.counter.text = "$counter"
        }
    }

//    private fun updateCounter() {
//        binding.counter.text = "$counter"
//    }
}

class CounterViewModel : ViewModel() {
    private val _counter = MutableLiveData(0)
    val counter : LiveData<Int> = _counter

    fun increment() {
        _counter.value = _counter.value!! + 1
    }

    fun decrement() {
        _counter.value = _counter.value!! - 1
    }
}