package com.example.kuznetsov_v_4.ui.home

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.ComponentActivity
import com.example.kuznetsov_v_4.R
import com.example.kuznetsov_v_4.ui.settings.SettingsActivity
import android.net.Uri
class HomeActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        findViewById<ImageView>(R.id.imageSettings).setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }

        findViewById<Button>(R.id.buttonExit).setOnClickListener {
            Toast.makeText(this, "Вы вышли из аккаунта", Toast.LENGTH_SHORT).show()
        }
        findViewById<Button>(R.id.buttonOnline).setOnClickListener {
            Toast.makeText(this, "Вы онлайн", Toast.LENGTH_SHORT).show()
        }
        findViewById<Button>(R.id.buttonPlace).setOnClickListener {
            val gmmIntentUri = Uri.parse("geo:0,0?q=Москва")
            val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
            startActivity(mapIntent)
        }
    }
}