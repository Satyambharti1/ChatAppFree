package com.example.chatwithfavorite.utils

import android.content.SharedPreferences
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import com.example.chatwithfavorite.Applicationclass
import androidx.core.content.edit

object PrefrenceHelper {

    private val masterkey= MasterKey.Builder(Applicationclass.appContext)
        .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
        .build()


    private fun getSharePrefrence(): SharedPreferences{
        return EncryptedSharedPreferences.create(
            Applicationclass.appContext,
            "chatapp_prefrencehelper",
            masterkey,
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
        )
    }


     fun setBoolean(key:String ,data: Boolean){
        getSharePrefrence().edit().putBoolean(key, data)
    }

     fun getBoolean(key:String): Boolean{
        return getSharePrefrence().getBoolean(key,false)
    }

     fun setString(key:String ,data: String){
        getSharePrefrence().edit().putString(key, data)
    }

     fun getString(key:String): String?{
        return getSharePrefrence().getString(key,"")
    }

}