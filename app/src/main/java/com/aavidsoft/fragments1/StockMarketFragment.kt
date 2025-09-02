package com.aavidsoft.fragments1

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class StockMarketFragment : Fragment() {
    //UI ++ BL
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val txt = TextView(activity)
        txt.text = "Stock Market Fragment"
        txt.setPadding(40, 40, 40, 40)
        txt.textSize = 50F
        txt.setBackgroundColor(Color.YELLOW)
        return txt
    }
}