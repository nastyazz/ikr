package com.example.layeredapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.layeredapp.features.ui.ItemsFragment

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportFragmentManager.beginTransaction()
            .replace(android.R.id.content, ItemsFragment())
            .commit()
    }
}
