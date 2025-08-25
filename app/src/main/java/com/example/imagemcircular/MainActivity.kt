package com.example.imagemcircular
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.imagemcircular.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)

        binding.btnProjetos.setOnClickListener {
            val intent = Intent(this, projeto::class.java)
            startActivity(intent)
        }
        binding.btnContatos.setOnClickListener {
            val intent = Intent(this, contato::class.java)
            startActivity(intent)
        }


    }
}