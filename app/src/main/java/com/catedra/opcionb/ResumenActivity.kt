package com.catedra.opcionb

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.catedra.opcionb.databinding.ActivityResumenBinding

class ResumenActivity : AppCompatActivity() {
    private lateinit var binding: ActivityResumenBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= ActivityResumenBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val sentimientoRecibido = intent.getStringExtra("INPUT_SENTIMIENTO")?: "SIN DATOS"
        binding.textoSentimientoOut.text= sentimientoRecibido
        val emoji=when (sentimientoRecibido) {
            "Excelente" ->  getString(R.string.emoji_excelente)
            "Bien"      ->  getString(R.string.emoji_sonrisa)
            "Regular"   ->  getString(R.string.emoji_regular)
            "Mal"       ->  getString(R.string.emoji_mal)
            else -> "?"
        }
        val textoOut=when (sentimientoRecibido){
            "Excelente" ->  "Excelente\nTodo salió perfecto"
            "Bien"      ->  "Bien\nSin novedades"
            "Regular"   ->  "Regular\nPodria haber sido mejor"
            "Mal"       ->  "Mal\nFue un mal dia"
            else -> "?"
        }
        binding.tvEmojiOut.text=emoji
        binding.textoSentimientoOut.text=textoOut

    binding.buttonVolver.setOnClickListener{
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish() //mato la activiy de resumen
    }
    }
}