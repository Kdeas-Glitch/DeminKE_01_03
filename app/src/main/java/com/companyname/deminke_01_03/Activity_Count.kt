package com.companyname.deminke_01_03

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.content.Context
import android.content.Intent
import android.view.View
import android.widget.EditText
import android.widget.TextView

class Activity_Count : AppCompatActivity() {
    private  lateinit var text: TextView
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
                .apply() // или commit() для синхронного сохранения
        }

        // Выгрузка int
        fun loadInt(): Int {
            return sharedPreferences.getInt(KEY_MY_INT, DEFAULT_VALUE)
        }

        // Удаление значения
        fun clearInt() {
            sharedPreferences.edit()
                .remove(KEY_MY_INT)
                .apply()
        }
    }
    fun loadInt(): Int {
        val sharedPreferences = getSharedPreferences(
            "my_preferences",
            Context.MODE_PRIVATE
        )
        val DEFAULT_VALUE = 0
        val KEY_MY_INT = "my_int_key"
        return sharedPreferences.getInt(KEY_MY_INT, DEFAULT_VALUE)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_count)
        text=findViewById(R.id.Result)

        text.text=(50*108000).toString()
    }

    fun LogIn(view: View) {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
    }
}