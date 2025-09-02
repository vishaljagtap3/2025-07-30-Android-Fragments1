package com.aavidsoft.fragments1

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.FragmentManager
import com.aavidsoft.fragments1.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var btnReset : Button
    private lateinit var weatherFragment: WeatherFragment
    private lateinit var currencyFragment: CurrencyFragment

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        btnReset = findViewById(R.id.btnReset)

        weatherFragment = supportFragmentManager.findFragmentById(R.id.weatherFragment) as WeatherFragment
        currencyFragment = supportFragmentManager.findFragmentById(R.id.currencyFragment) as CurrencyFragment

        btnReset.setOnClickListener {
            weatherFragment.reset()
            currencyFragment.reset()
        }

    }
}