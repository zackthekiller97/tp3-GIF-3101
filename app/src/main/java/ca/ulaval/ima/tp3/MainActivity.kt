package ca.ulaval.ima.tp3

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)


        val btnWeather = findViewById<Button?>(R.id.btnWeather)

        btnWeather.setOnClickListener(View.OnClickListener { v: View? ->
            val intent = Intent(this@MainActivity, WeatherActivity::class.java)
            startActivity(intent)
        })
    }
}