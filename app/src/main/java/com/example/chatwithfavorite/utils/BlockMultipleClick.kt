package com.example.chatwithfavorite.utils

object BlockMultipleClick {

    private var lastClickTime = 0L
    private const val DELAY = 1000L

    fun click(): Boolean {
        val currentTime = System.currentTimeMillis()

        return if (currentTime - lastClickTime >= DELAY) {
            lastClickTime = currentTime
            true
        } else {
            false
        }
    }
}