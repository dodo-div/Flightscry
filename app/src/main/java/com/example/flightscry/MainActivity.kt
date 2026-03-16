package com.example.flightscry

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // This line tells the app to use the XML file you created
        // in res/layout/activity_main.xml
        setContentView(R.layout.activity_main)
    }
}