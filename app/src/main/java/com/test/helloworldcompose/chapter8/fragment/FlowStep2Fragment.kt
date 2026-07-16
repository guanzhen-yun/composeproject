package com.test.helloworldcompose.chapter8.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.Navigation.findNavController
import com.test.helloworldcompose.R

class FlowStep2Fragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_flowstep2, null)
        val button = view.findViewById<Button>(R.id.btn_finish)
        button?.setOnClickListener {
            findNavController(it).popBackStack()
        }

        arguments?.apply {
            var safeArgs = FlowStep1FragmentArgs.fromBundle(requireArguments()).age
            button?.text = safeArgs.toString()
        }
        return view
    }

}