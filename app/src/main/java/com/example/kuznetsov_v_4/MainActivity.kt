package com.example.kuznetsov_v_4

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import com.example.kuznetsov_v_4.ui.login.LoginActivity

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }
}