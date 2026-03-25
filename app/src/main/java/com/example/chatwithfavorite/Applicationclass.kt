package com.example.chatwithfavorite

import android.app.Application
import android.content.Context
import androidx.appcompat.app.AppCompatDelegate

class Applicationclass : Application() {

    companion object{
        lateinit var appContext: Context
    }

    override fun onCreate() {
        super.onCreate()
        appContext=applicationContext
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
    }
}