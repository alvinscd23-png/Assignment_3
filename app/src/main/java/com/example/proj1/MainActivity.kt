package com.example.proj1

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.*
import android.widget.Toast.LENGTH_LONG
import kotlin.time.Duration

class MainActivity : AppCompatActivity() {
    lateinit var result: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val country = listOf("India","America","Australia","Japan")
        result = findViewById(R.id.tv1)
        val spin = findViewById<Spinner>(R.id.spinner)
        val aa = ArrayAdapter(this,android.R.layout.simple_spinner_item,country)
        aa.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spin.setAdapter(aa)
        val intent = Intent(this, SecondActivity::class.java)
        spin.onItemSelectedListener = object: AdapterView.OnItemSelectedListener{
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long){
                val selected = parent.getItemAtPosition(position).toString()
                result.text = "Selected ${selected}"
                intent.putExtra("Country", result.text)
                startActivity(intent)
            }

            override fun onNothingSelected(parent: AdapterView<*>) {
                result.text = "Nothing selected"
            }
        }
    }
}