package ca.ulaval.ima.tp3

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    private lateinit var tvMinTemp: TextView
    private lateinit var tvMaxTemp: TextView
    private lateinit var tvHumidity: TextView
    private lateinit var tvWind: TextView
    private lateinit var btnBack: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detail)

        tvMinTemp = findViewById(R.id.tvMinTemp)
        tvMaxTemp = findViewById(R.id.tvMaxTemp)
        tvHumidity = findViewById(R.id.tvHumidity)
        tvWind = findViewById(R.id.tvWind)
        btnBack = findViewById(R.id.btnBack)

        val min = intent.getFloatExtra("min", 0f)
        val max = intent.getFloatExtra("max", 0f)
        val humidity = intent.getIntExtra("humidity", 0)
        val wind = intent.getFloatExtra("wind", 0f)

        tvMinTemp.text = "Min : ${min}°C"
        tvMaxTemp.text = "Max : ${max}°C"
        tvHumidity.text = "Humidité : ${humidity}%"
        tvWind.text = "Vent : ${wind} m/s"

        btnBack.setOnClickListener {
            finish()
        }
    }
}