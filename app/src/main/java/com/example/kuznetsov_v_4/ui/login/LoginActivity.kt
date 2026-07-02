package com.example.kuznetsov_v_4.ui.login

import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import com.example.kuznetsov_v_4.R
import com.example.kuznetsov_v_4.data.DBHelper
import com.example.kuznetsov_v_4.ui.home.HomeActivity

class LoginActivity : ComponentActivity() {

    private var isPasswordVisible = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val editName = findViewById<EditText>(R.id.editName)
        val editPassword = findViewById<EditText>(R.id.editPassword)
        val buttonLogin = findViewById<Button>(R.id.buttonLogin)
        val textRegister = findViewById<TextView>(R.id.textRegister)
        val imageTogglePassword = findViewById<ImageView>(R.id.imageTogglePassword)

        val dbHelper = DBHelper(this)

        imageTogglePassword.setOnClickListener {
            isPasswordVisible = !isPasswordVisible
            if (isPasswordVisible) {
                editPassword.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
                imageTogglePassword.setImageResource(R.drawable.ic_visibility)
            } else {
                editPassword.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
                imageTogglePassword.setImageResource(R.drawable.ic_visibility_off)
            }
            editPassword.setSelection(editPassword.text.length)
        }

        buttonLogin.setOnClickListener {
            val name = editName.text.toString()
            val password = editPassword.text.toString()

            dbHelper.insertUser(name, password)
            Toast.makeText(this, "Данные сохранены", Toast.LENGTH_SHORT).show()

            startActivity(Intent(this, HomeActivity::class.java))
            finish()
        }

        textRegister.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
            finish()
        }
    }
}