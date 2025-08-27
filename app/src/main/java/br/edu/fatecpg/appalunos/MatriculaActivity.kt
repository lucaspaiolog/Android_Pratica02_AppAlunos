package br.edu.fatecpg.appalunos

import android.annotation.SuppressLint
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import kotlin.random.Random

class MatriculaActivity : AppCompatActivity() {
    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_matricula)

        val tvNome = findViewById<TextView>(R.id.tv_nome_exibido)
        val tvMatricula = findViewById<TextView>(R.id.tv_matricula)
        val btnGerar = findViewById<Button>(R.id.btn_gerar_matricula)

        val nomeAluno = intent.getStringExtra("nomeAluno")
        tvNome.text = "Nome: $nomeAluno"

        btnGerar.setOnClickListener {
            val matricula = Random.nextInt(10000, 99999)
            tvMatricula.text = "Matrícula: $matricula"
        }
    }
}