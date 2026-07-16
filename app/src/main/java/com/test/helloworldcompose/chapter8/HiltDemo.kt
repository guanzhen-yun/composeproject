package com.test.helloworldcompose.chapter8

import android.app.Application
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

@HiltAndroidApp  //启用Hilt
class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()

    }
}

class ExampleRepository @Inject constructor() {
    fun getUser(): User? {
        return User("张三")
    }
}

data class User(val name: String)

