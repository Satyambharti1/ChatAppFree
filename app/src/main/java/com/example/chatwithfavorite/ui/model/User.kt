package com.example.chatwithfavorite.ui.model

data class User(val uid: String = "",
                val name: String = "",
                val email: String = "",
                val state: String = "",
                val points: String = "0",
                val createdAt: Long = 0)