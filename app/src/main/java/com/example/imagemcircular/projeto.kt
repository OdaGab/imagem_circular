package com.example.imagemcircular

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.imagemcircular.databinding.ActivityProjetoBinding


class projeto : AppCompatActivity() {

    private lateinit var binding: ActivityProjetoBinding

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        binding = ActivityProjetoBinding.inflate(layoutInflater)
        setContentView(binding.root)


        binding.toolbarProjeto.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

    }
}