package com.aavidsoft.fragments1

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.aavidsoft.fragments1.databinding.WeatherFragmentBinding
import kotlin.math.absoluteValue
import kotlin.random.Random

class WeatherFragment : Fragment() {

    private lateinit var weatherFragmentBinding: WeatherFragmentBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val view = inflater.inflate(R.layout.weather_fragment, null)
        weatherFragmentBinding = WeatherFragmentBinding.bind(view)

        initListeners()

        return view
    }

    fun reset() {
        weatherFragmentBinding.txtTemp.text = "0 degrees"
    }

    private fun initListeners() {
        weatherFragmentBinding.btnRefresh.setOnClickListener {
            weatherFragmentBinding.txtTemp.text = "${Random.nextInt().mod(40).absoluteValue} degrees"
        }
    }
}