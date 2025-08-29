package com.example.myapplication

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    lateinit var button: Button
    lateinit var textView1: TextView
    lateinit var textView2: TextView
    lateinit var editText1: EditText
    lateinit var editText2: EditText
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        editText1 = findViewById(R.id.edittext1)
        editText2 = findViewById(R.id.edittext2)
        button = findViewById(R.id.button1)
        textView1 = findViewById(R.id.textview1)
        textView2 = findViewById(R.id.textview2)
        button.setOnClickListener {
            var amount = editText1.text.toString()
            var amountValue = amount.toFloatOrNull() ?:0f
            var status = editText2.text.toString()
            var myDiscount = when (status) {
                "1" -> {
                    var obj1 = SilverCard()
                    obj1.discount(amountValue)
                }
                "2" -> {
                    var obj2 = GoldCard()
                    obj2.discount(amountValue)
                }
                "3" -> {
                    var obj3 = PlatinumCard()
                    obj3.discount(amountValue)
                }
                else -> 0.0f
            }
            Toast.makeText(applicationContext,
                "Your discount is $myDiscount",
                Toast.LENGTH_LONG).show()
        }
    }
}