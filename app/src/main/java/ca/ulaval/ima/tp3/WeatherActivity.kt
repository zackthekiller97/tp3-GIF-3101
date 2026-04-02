package ca.ulaval.ima.tp3

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import retrofit2.*
import retrofit2.converter.gson.GsonConverterFactory

class WeatherActivity : AppCompatActivity() {

    private lateinit var tvTemp: TextView
    private lateinit var tvDescription: TextView
    private lateinit var btnDetail: Button

    private var weatherData: WeatherResponse? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_weather)

        tvTemp = findViewById(R.id.tvTemp)
        tvDescription = findViewById(R.id.tvDescription)
        btnDetail = findViewById(R.id.btnDetail)

        val retrofit = Retrofit.Builder()
            .baseUrl("https://api.openweathermap.org/data/2.5/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val service = retrofit.create(WeatherService::class.java)

        val call = service.getWeather(
            "Quebec",
            "c1b245fbe7ca861c001b21f87914ec92",
            "metric",
            "fr"
        )

        tvDescription.text = "Chargement..."

        call.enqueue(object : Callback<WeatherResponse> {

            override fun onResponse(
                call: Call<WeatherResponse>,
                response: Response<WeatherResponse>
            ) {
                println("CODE: ${response.code()}")
                println("BODY: ${response.body()}")
                println("ERROR: ${response.errorBody()?.string()}")
                if (response.isSuccessful && response.body() != null) {
                    val data = response.body()!!
                    val icon = data.weather[0].icon
                    val iconUrl = "https://openweathermap.org/img/wn/${icon}@2x.png"

                    Glide.with(this@WeatherActivity)
                        .load(iconUrl)
                        .into(findViewById(R.id.imgWeather))
                    weatherData = data

                    tvTemp.text = "${data.main.temp}°C"
                    tvDescription.text = data.weather[0].description
                } else {
                    tvDescription.text = "Données indisponibles"
                }
            }

            override fun onFailure(call: Call<WeatherResponse>, t: Throwable) {
                tvDescription.text = "Erreur de chargement"
            }
        })

        btnDetail.setOnClickListener {
            weatherData?.let { data ->
                val intent = Intent(this, DetailActivity::class.java)

                intent.putExtra("min", data.main.temp_min)
                intent.putExtra("max", data.main.temp_max)
                intent.putExtra("humidity", data.main.humidity)
                intent.putExtra("wind", data.wind.speed)

                startActivity(intent)
            }
        }
    }
}