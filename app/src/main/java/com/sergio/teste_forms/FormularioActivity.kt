package com.sergio.teste_forms

import android.os.Bundle
import android.content.Intent
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class FormularioActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_formulario)

        // Recebe o e-mail enviado pela tela anterior
        val emailRecebido = intent.getStringExtra("email")

        val textoEmail = findViewById<TextView>(R.id.textoEmail)
        val campoNome = findViewById<EditText>(R.id.campoNome)
        val campoTelefone = findViewById<EditText>(R.id.campoTelefone)
        val campoCidade = findViewById<EditText>(R.id.campoCidade)
        val btnConcluir = findViewById<Button>(R.id.btnConcluir)

        // Exibe o e-mail na tela
        textoEmail.text = "Cadastrando: $emailRecebido"

        btnConcluir.setOnClickListener {

            val nome = campoNome.text.toString()
            val telefone = campoTelefone.text.toString()
            val cidade = campoCidade.text.toString()

            // Verifica se todos os campos foram preenchidos
            if (nome.isEmpty() || telefone.isEmpty() || cidade.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Aqui você pode salvar os dados ou navegar para outra tela
            Toast.makeText(this, "Inscrição concluída! Bem-vindo, $nome!", Toast.LENGTH_LONG).show()

            // Volta para a tela inicial limpando a pilha de telas
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
            finish() // fecha a tela de formulário
        }
    }
}