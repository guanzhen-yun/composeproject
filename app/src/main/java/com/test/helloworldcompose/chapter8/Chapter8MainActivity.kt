package com.test.helloworldcompose.chapter8

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import com.test.helloworldcompose.R

class Chapter8MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_navhost)
    }

    override fun onSupportNavigateUp(): Boolean {
        val fragment = supportFragmentManager.findFragmentById(R.id.my_nav_host_fragment)
        return NavHostFragment.findNavController(fragment!!).navigateUp()
    }
}