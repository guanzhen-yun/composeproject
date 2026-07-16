package com.test.helloworldcompose.chapter8.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.navigation.Navigation.findNavController
import com.test.helloworldcompose.R

class FlowStep1Fragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_flowstep1, null)
        val button = view.findViewById<Button>(R.id.btn_nav)
        button?.setOnClickListener {
            val safeArgs = FlowStep1FragmentArgs.Builder().setAge(100).build().toBundle()
            findNavController(it).navigate(R.id.next_action, safeArgs)
        }
        return view
    }
}