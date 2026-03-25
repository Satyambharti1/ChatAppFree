package com.example.chatwithfavorite.ui.dashboard

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.chatwithfavorite.R
import com.example.chatwithfavorite.databinding.FragmentDashboardBinding
import com.example.chatwithfavorite.ui.model.User
import com.example.chatwithfavorite.ui.networkdata.Repository
import com.example.chatwithfavorite.utils.BlockMultipleClick
import com.example.chatwithfavorite.utils.LoadingDialogue

class DashboardFragment : Fragment(), View.OnClickListener {



      lateinit var binding: FragmentDashboardBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding= FragmentDashboardBinding.inflate(layoutInflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.chatItem.setOnClickListener(this)
        binding.btnStartChat.setOnClickListener(this)
        binding.wallet.setOnClickListener(this)
        binding.withdraw.setOnClickListener(this)
        binding.setting.setOnClickListener(this)


    }

    override fun onResume() {
        super.onResume()
        LoadingDialogue.showDialog(requireContext())
        Repository().getCurrentUserData { user ->
            LoadingDialogue.dismissDialog()
            if (user != null) {
                   bindDatainView(user)
            }
        }

    }

    fun bindDatainView(user: User){
        binding.tvCoinBalance.text="$"+user.points
        binding.tvTotalEarned.text="$"+user.points
        binding.tvReferrals.text="0"
    }

    override fun onClick(view: View?) {
       when(view?.id){
           R.id.chatItem,R.id.btnStartChat->{
               if(BlockMultipleClick.click())return
               findNavController().navigate(R.id.action_dashboardFragment_to_chatFragment)
           }
           R.id.wallet->{
               if(BlockMultipleClick.click())return

           }
           R.id.withdraw->{
               if(BlockMultipleClick.click())return

           }
           R.id.setting->{
               if(BlockMultipleClick.click())return

           }
       }
    }

}