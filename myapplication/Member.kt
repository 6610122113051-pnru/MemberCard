package com.example.myapplication

open class Member {
    open fun discount(amount: Float) : Float {
        return if(amount >= 1000f) {
            amount * 0.02f
        } else {
            0f
        }
    }
}