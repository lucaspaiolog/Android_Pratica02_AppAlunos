package br.edu.fatecpg.appalunos

import android.annotation.SuppressLint
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.content.Intent

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNome = findViewById<EditText>(R.id.edt_nome_aluno)
        val btnCadastrar = findViewById<Button>(R.id.btn_cadastrar_aluno)

        btnCadastrar.setOnClickListener {
            val nome = etNome.text.toString()

            val intent = Intent(this, MatriculaActivity::class.java)
            intent.putExtra("nomeAluno", nome)
            startActivity(intent)
        }
    }
}