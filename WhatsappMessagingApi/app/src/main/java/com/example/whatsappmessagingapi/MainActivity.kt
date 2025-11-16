package com.example.whatsappmessagingapi

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.ojaswalibrary.InputTypeType
import com.example.ojaswalibrary.SmartEditText
import com.example.ojaswalibrary.ValidationType

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val email = findViewById<SmartEditText>(R.id.email)
        val password = findViewById<SmartEditText>(R.id.pass)
        val btn = findViewById<Button>(R.id.btn)

        email.setupField(
            hint = "Enter Email", // Hint
            inputType = InputTypeType.EMAIL, // input type
            validation = ValidationType.EMAIL, // validation type
            isRequired = true //  Required or Not

        )

        password.setupField(
            hint = "Enter Password",
            inputType = InputTypeType.PASSWORD,
            validation = ValidationType.PASSWORD,
            isRequired = true
        )

        btn.setOnClickListener {
            val isEmailValid = email.validate()
            val isPasswordValid = password.validate()
            if (isEmailValid && isPasswordValid) {
                val emailPw = email.getText()
                val pass = password.getText()
                Toast.makeText(this, "Email: $emailPw, Password: $pass", Toast.LENGTH_SHORT).show()
            }
        }
    }
}