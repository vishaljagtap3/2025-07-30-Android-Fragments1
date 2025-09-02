package com.aavidsoft.fragments1

import android.graphics.Color
import android.os.AsyncTask
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.aavidsoft.fragments1.databinding.CurrencyFragmentBinding
import kotlin.math.absoluteValue
import kotlin.random.Random

class CurrencyFragment : Fragment() {
    private lateinit var currencyFragmentBinding: CurrencyFragmentBinding
    private var flag = true

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        currencyFragmentBinding = CurrencyFragmentBinding.inflate(inflater)
        return currencyFragmentBinding.root
    }

    fun reset() {
        currencyFragmentBinding.txtINR.text = "0"
    }

    override fun onStart() {
        super.onStart()
        flag = true
        CurrencyThread().execute(null)
    }

    override fun onStop() {
        super.onStop()
        flag = false
    }

    private inner class CurrencyThread : AsyncTask<Any?, Float, Any?>() {
        override fun doInBackground(vararg p0: Any?): Any? {
            while(flag) {
                Thread.sleep(1000)
                publishProgress(88F - Random.nextFloat().absoluteValue.mod(88F))
                Log.e("tag", "Currency value generated")
            }

            return null
        }

        override fun onProgressUpdate(vararg values: Float?) {
            currencyFragmentBinding.txtINR.text = "${values[0]}"
        }
    }
}