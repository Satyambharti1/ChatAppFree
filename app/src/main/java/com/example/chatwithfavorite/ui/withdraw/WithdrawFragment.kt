package com.example.chatwithfavorite.ui.withdraw

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.chatwithfavorite.R
import com.example.chatwithfavorite.databinding.FragmentWithdrawBinding


class WithdrawFragment : Fragment() {

    private lateinit var binding: FragmentWithdrawBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding= FragmentWithdrawBinding.inflate(layoutInflater)
        return binding.root
    }

}