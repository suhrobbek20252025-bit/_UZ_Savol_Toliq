package com.example.uzsavollar2

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.uzsavollar2.databinding.ActivityBoshBinding

class BoshActivity : AppCompatActivity() {
    private lateinit var binding: ActivityBoshBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= ActivityBoshBinding.inflate(layoutInflater)
        setContentView(binding.root)

    }
}