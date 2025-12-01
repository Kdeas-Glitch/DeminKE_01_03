package com.companyname.deminke_01_03

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.Spinner
import android.content.Context

class Activity_apartment_cost_calculation : AppCompatActivity() {
    private lateinit var spinner: Spinner
    private lateinit var metCount: EditText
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
        metCount=findViewById(R.id.Met_count)
    }

    fun Back(view: View) {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
    }


    class PreferenceManager(context: Context) {
        private val sharedPreferences = context.getSharedPreferences(
            "my_preferences",
            Context.MODE_PRIVATE
        )

        companion object {
            private const val KEY_MY_INT = "my_int_key"
            private const val DEFAULT_VALUE = 0
        }

        // Сохранение int
        fun saveInt(value: Int) {
            sharedPreferences.edit()
                .putInt(KEY_MY_INT, value)
                .apply()
        }
    }
    fun saveInt(value: Int) {
        val sharedPreferences = getSharedPreferences(
            "my_preferences",
            Context.MODE_PRIVATE
        )
        val KEY_MY_INT = "my_int_key"
        sharedPreferences.edit()
            .putInt(KEY_MY_INT, value)
            .apply()
    }
    fun Count(view: View) {
        if(metCount.text.toString().toInt()>0){
            val intent = Intent(this, Activity_Count::class.java)
            startActivity(intent)
        }
    }

}