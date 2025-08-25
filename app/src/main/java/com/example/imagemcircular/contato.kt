package com.example.imagemcircular


import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.imagemcircular.databinding.ActivityContatoBinding

class contato : AppCompatActivity() {

    private lateinit var binding: ActivityContatoBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityContatoBinding.inflate(layoutInflater)
        setContentView(binding.root)
        //matodo utilizando finish()
        //finish se sera util se existir uma activity aberta anteriormente.

        val toolbarContato = binding.toolbarContato
        toolbarContato.setNavigationOnClickListener{
              finish()
         //   val intent = Intent(this, MainActivity::class.java)
         //   startActivity(intent)
        }
        //Botão WS
        binding.btnIcWs.setOnClickListener {
            abrirWS()
        }
    }
    private fun abrirWS(){
        val numeroTelefone = "5511914141721"
        val uri = Uri.parse("https://api.whatsapp.com/send?phone=$numeroTelefone")
        val intent = Intent(Intent.ACTION_VIEW,uri)
        startActivity(intent)

        if(numeroTelefone.equals(numeroTelefone)){
            startActivity(intent)
        }else{
            val playStoreIntent = Intent(Intent.ACTION_VIEW,Uri.parse("https://play.google.com/store/apps/details?id=com.whatsapp"))
            startActivity(playStoreIntent)
        }

    }
}