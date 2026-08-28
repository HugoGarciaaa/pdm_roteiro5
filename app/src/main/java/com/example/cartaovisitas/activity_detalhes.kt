package com.example.cartaovisitas

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetalhesActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalhes)

        val tvResumo = findViewById<TextView>(R.id.tvResumoTexto)

        tvResumo.text = """
            Hugo Souza Garcia
            Técnico de Informática I — Villefort
            
            🔹 DESENVOLVIMENTO & MOBILE
            Aplicações Android (Java/Kotlin) e automação de hardware (C++/Arduino).
            
            🔹 BANCO DE DADOS
            Design estrutural, modelagem ER e scripts SQL complexos (MySQL, PostgreSQL).
            
            🔹 ENGENHARIA DE SOFTWARE
            Mapeamento de arquitetura e construção de diagramas UML.
            
            🔹 INFRAESTRUTURA & REDES
            Otimização de hardware, análise de throughput e configuração de redes em ambientes Windows.
            
            🔹 GESTÃO DE PROJETOS
            Liderança de equipes full-stack e estruturação inicial de plataformas web SaaS.
        """.trimIndent()
    }
}