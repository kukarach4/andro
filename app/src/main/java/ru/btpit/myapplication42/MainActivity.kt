package ru.btpit.myapplication42

import android.R.attr.editable
import android.os.Bundle
import android.text.TextWatcher
import android.widget.CheckBox
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat




class MainActivity : AppCompatActivity() {
    private lateinit var checkBox: CheckBox
    private lateinit var textView: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        textView = findViewById(R.id.textView)
        var imageButton: ImageButton = findViewById(R.id.imageButton4)
        var editText2: EditText = findViewById(R.id.editTextText2)
        var editText1: EditText = findViewById(R.id.editTextText3)
        imageButton.setOnClickListener {
            if (editText2.text.isEmpty()) {
                textView.text.toString() == "Hello, friend!"

            } else {
                textView.text.toString() == "Hello, " + editText2.text
            }
        }
        imageButton.setOnClickListener {
            if (editText1.text.toString() == "Good") {
                imageButton.setImageResource(R.drawable.ii)

            } else if (editText1.text.toString() == "Bad") {
                imageButton.setImageResource(R.drawable.i)
            } else {
                imageButton.setImageResource(R.drawable.img)
            }
        }
    }
}