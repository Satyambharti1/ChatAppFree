package com.example.chatwithfavorite.ui.registrationscreen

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
import com.example.chatwithfavorite.databinding.ActivityRegistrationScreenBinding
import com.example.chatwithfavorite.ui.loginscreen.LoginActivity
import com.example.chatwithfavorite.ui.networkdata.Repository
import com.example.chatwithfavorite.utils.BlockMultipleClick
import com.example.chatwithfavorite.utils.LoadingDialogue

class RegistrationScreen : AppCompatActivity(), View.OnClickListener {

lateinit var binding: ActivityRegistrationScreenBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding= ActivityRegistrationScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        binding.tvSignIn.setOnClickListener(this)
        binding.txtSignIn.setOnClickListener(this)
        binding.btnBack.setOnClickListener(this)
        binding.btnCreateAccount.setOnClickListener(this)
    }

    override fun onClick(view: View?) {
        when (view?.id) {
            R.id.tvSignIn, R.id.txtSignIn -> {
                if(BlockMultipleClick.click())return
                startActivity(Intent(this, LoginActivity::class.java))
                finish()
            }

            R.id.btnCreateAccount -> {
                if(BlockMultipleClick.click())return
                if (validForm()) {
                    LoadingDialogue.showDialog(this)
                    Repository().registerUser(
                        binding.edtFullname.text.toString(),
                        binding.etEmail.text.toString(),
                        binding.etPassword.text.toString()
                    ) { success, error ->
                        LoadingDialogue.dismissDialog()
                        if (success) {
                            // navigate to next screen
                            Toast.makeText(this, "Registration successfully", Toast.LENGTH_SHORT).show()
                            onBackPressed()
                        } else {
                            // show error to user
                            Toast.makeText(this, "Error: $error", Toast.LENGTH_SHORT).show()
                        }
                    }
                }

            }

            R.id.btnBack -> {
                if(BlockMultipleClick.click())return
                onBackPressed()
            }
        }


    }

    private fun validForm(): Boolean{
        var isValid=false
        if(binding.edtFullname.text.toString().isEmpty()){
            binding.edtFullname.error="Please enter your name"
            binding.edtFullname.requestFocus()
        }
       else if(binding.etEmail.text.toString().isEmpty()){
            binding.etEmail.error="Please enter email ID "
            binding.etEmail.requestFocus()
        }

        else if(!Patterns.EMAIL_ADDRESS.matcher(binding.etEmail.text.toString()).matches()){
            binding.etEmail.error="Please enter valid email ID "
            binding.etEmail.requestFocus()
        }
       else  if(binding.etPassword.text.toString().isEmpty() || binding.etPassword.text.toString().length<8){
            binding.etPassword.error="Please enter minimum 8 digit strong password"
            binding.etPassword.requestFocus()
        }
        else{
            isValid=true
        }

        return  isValid
    }
}