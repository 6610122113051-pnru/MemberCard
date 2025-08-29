package com.example.myapplication

class GoldCard : Member() {
    override fun discount(amount: Float) : Float {
        return if (amount >= 1000f) {
            amount * 0.03f
        } else {
            0.0f
        }
    }
}