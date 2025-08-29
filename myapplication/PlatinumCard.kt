package com.example.myapplication

class PlatinumCard : Member() {
    override fun discount(amount: Float): Float {
        return amount *  0.05f;
    }
}