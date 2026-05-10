package com.sergio.teste_forms

import android.content.Intent // Necessário para navegar entre telas.
import android.os.Bundle // gerencia estado das telas
import android.widget.Button
import android.widget.EditText
import android.widget.Toast // mensagem que aparece na parte de baixo da tela
import androidx.appcompat.app.AppCompatActivity // É a base de toda Activity.

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val campoEmail = findViewById<EditText>(R.id.campoEmail)
        val campoSenha = findViewById<EditText>(R.id.campoSenha)
        val btnCadastrar = findViewById<Button>(R.id.btnCadastrar)

        btnCadastrar.setOnClickListener {

            val email = campoEmail.text.toString()
            val senha = campoSenha.text.toString()

            // Verifica se os campos estão vazios
            if (email.isEmpty() || senha.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Navega para a tela de formulário enviando o e-mail
            // Pensa no Intent como um bilhete que você manda para o Android dizendo:
            //"Ei Android, abre essa tela aqui pra mim!"

            val intent = Intent(this, FormularioActivity::class.java)
            intent.putExtra("email", email)
            startActivity(intent)
        }
    }
}