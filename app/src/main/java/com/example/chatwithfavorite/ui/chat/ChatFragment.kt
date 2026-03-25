package com.example.chatwithfavorite.ui.chat

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.chatwithfavorite.R
import com.example.chatwithfavorite.databinding.FragmentChatBinding
import com.example.chatwithfavorite.utils.BlockMultipleClick


class ChatFragment : Fragment(), View.OnClickListener {


   private   lateinit var binding: FragmentChatBinding


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding= FragmentChatBinding.inflate(layoutInflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.btnBack.setOnClickListener(this)
    }

    override fun onClick(p0: View?) {
       when(p0?.id){
           R.id.btnBack->{
               if(BlockMultipleClick.click())return
               findNavController().popBackStack()
           }
       }
    }
}