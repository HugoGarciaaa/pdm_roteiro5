package com.example.cartaovisitas

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ContatoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_contato)

        val tvTelefone = findViewById<TextView>(R.id.tvTelefone)
        val tvEmail = findViewById<TextView>(R.id.tvEmail)
        val tvSite = findViewById<TextView>(R.id.tvSite)
        val btnPartilharContato = findViewById<Button>(R.id.btnPartilharContato)

        tvTelefone.setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL).apply {
                data = Uri.parse("tel:+5538998660737")
            }
            startActivity(intent)
        }

        tvEmail.setOnClickListener {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:hugo.garcia@estudante.iftm.edu.br")
            }
            startActivity(intent)
        }

        tvSite.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW).apply {
                data = Uri.parse("https://www.linkedin.com/in/hugo-garcia-a788b9264/")
            }
            startActivity(intent)
        }

        btnPartilharContato.setOnClickListener {
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, "Contato: Hugo Souza Garcia\nTelefone: +55 (38) 998660737 \nE-mail: hugo.garcia@estudante.iftm.edu.br")
            }
            startActivity(Intent.createChooser(shareIntent, "Partilhar via"))
        }
    }
}