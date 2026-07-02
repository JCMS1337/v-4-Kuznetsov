package com.example.kuznetsov_v_4.ui.settings

import android.os.Bundle
import android.widget.CompoundButton
import android.widget.ImageView
import android.widget.Switch
import android.widget.Toast
import androidx.activity.ComponentActivity
import com.example.kuznetsov_v_4.R

class SettingsActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        findViewById<ImageView>(R.id.imageBack).setOnClickListener {
            finish()
        }

        val switchLocation = findViewById<Switch>(R.id.switchLocation)
        val switchNotify = findViewById<Switch>(R.id.switchNotify)
        val switchStats = findViewById<Switch>(R.id.switchStats)

        switchLocation.setOnCheckedChangeListener { _, isChecked ->
            showToast("отображение моего месторасположения", isChecked)
        }
        switchNotify.setOnCheckedChangeListener { _, isChecked ->
            showToast("уведомления о новом заказе", isChecked)
        }
        switchStats.setOnCheckedChangeListener { _, isChecked ->
            showToast("статистику моих заказов", isChecked)
        }

        findViewById<android.widget.Button>(R.id.buttonReset).setOnClickListener {
            switchLocation.isChecked = false
            switchNotify.isChecked = true
            switchStats.isChecked = true
            Toast.makeText(this, "Настройки сброшены", Toast.LENGTH_SHORT).show()
        }
    }

    private fun showToast(featureName: String, isEnabled: Boolean) {
        val prefix = if (isEnabled) "Включено" else "Отключено"
        Toast.makeText(this, "$prefix $featureName", Toast.LENGTH_SHORT).show()
    }
}