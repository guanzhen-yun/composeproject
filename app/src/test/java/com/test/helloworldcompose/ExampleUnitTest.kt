package com.test.helloworldcompose

import okhttp3.internal.wait
import org.junit.Test

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ExampleUnitTest2 {

    var count = 0

    var maxCount = 0

    private val thread1 = Thread {
        while (maxCount < 10) {
            addCount()
        }
    }

    private val thread2 = Thread {
        while (maxCount < 10) {
            decreaseCount()
        }
    }

    @Test
    fun addition_isCorrect() {
        println("ddd")
        thread1.start()
        thread2.start()
    }

    @Synchronized
    fun showCount() {
        println(count)
    }

    @Synchronized
    fun addCount() {
        count++
        showCount()
    }

    @Synchronized
    fun decreaseCount() {
        count--
        showCount()
    }
}