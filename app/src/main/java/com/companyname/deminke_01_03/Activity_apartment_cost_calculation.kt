package com.companyname.deminke_01_03

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Spinner

class Activity_apartment_cost_calculation : AppCompatActivity() {
    private lateinit var spinner: Spinner
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_apartment_cost_calculation)
        spinner=findViewById(R.id.Spinner)
        val types = arrayOf("1. 1-о комнатная квартира","2. 2-х комнатная квартира","3. 3-х комнатная квартира","4. Студия")
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            types
        )
        spinner.adapter=adapter
    }

}