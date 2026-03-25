package com.example.chatwithfavorite.ui.loginscreen

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.chatwithfavorite.R
import com.example.chatwithfavorite.databinding.ActivityLoginBinding
import com.example.chatwithfavorite.ui.dashboard.DashboardActivity
import com.example.chatwithfavorite.ui.networkdata.Repository
import com.example.chatwithfavorite.ui.registrationscreen.RegistrationScreen
import com.example.chatwithfavorite.utils.BlockMultipleClick
import com.example.chatwithfavorite.utils.LoadingDialogue
import com.example.chatwithfavorite.utils.PrefrenceHelper

class LoginActivity : AppCompatActivity(), View.OnClickListener {

     lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding= ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        binding.tvSignUp.setOnClickListener(this)
        binding.btnSignIn.setOnClickListener(this)

    }


    override fun onResume() {
        super.onResume()
        binding.etEmail.setText("")
        binding.edtPassword.setText("")
    }

    override fun onClick(view: View?) {
       when(view?.id){
           R.id.tvSignUp->{
               if(BlockMultipleClick.click())return
               startActivity(Intent(this, RegistrationScreen::class.java))

           }
           R.id.btnSignIn->{
               if(BlockMultipleClick.click())return
               if(validate()){
                   LoadingDialogue.showDialog(this)
                   Repository().loginUser(binding.etEmail.text.toString(), binding.edtPassword.text.toString()) { success, error ->
                       LoadingDialogue.dismissDialog()
                       when {
                           success -> {
                               startActivity(Intent(this, DashboardActivity::class.java))
                               PrefrenceHelper.setBoolean("ISLOGIN",true)
                               finish()
                           }
                           error == "Email not registered. Please sign up first." -> {
                               Toast.makeText(this, error, Toast.LENGTH_LONG).show()
                           }
                           error == "Incorrect password. Please try again." -> {
                               Toast.makeText(this, error, Toast.LENGTH_LONG).show()
                           }
                           else -> {
                               Toast.makeText(this, "Error: $error", Toast.LENGTH_SHORT).show()
                           }
                       }
                   }
               }

           }
       }
    }


    private fun validate(): Boolean{
        var isValid=false
        if(binding.etEmail.text.toString().isEmpty()){
            binding.etEmail.error="Please enter email ID "
            binding.etEmail.requestFocus()
        }
        else if(!Patterns.EMAIL_ADDRESS.matcher(binding.etEmail.text.toString()).matches()){
            binding.etEmail.error="Please enter valid email ID "
            binding.etEmail.requestFocus()
        }
        else  if(binding.edtPassword.text.toString().isEmpty() || binding.edtPassword.text.toString().length<8){
            binding.edtPassword.error="Please enter minimum 8 digit strong password"
            binding.edtPassword.requestFocus()
        }
        else{
            isValid=true
        }

        return isValid
    }


}