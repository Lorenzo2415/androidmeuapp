package com.example.meuapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Organização de IDs: Identificando os componentes do layout
        val txtConfiguracoes = findViewById<TextView>(R.id.textView)
        val editAparelho = findViewById<EditText>(R.id.editTextText2)
        val btnConfirmar = findViewById<Button>(R.id.button)

        // Ação de Clique: Ouvinte do botão
        btnConfirmar.setOnClickListener {
            val nomeAparelho = editAparelho.text.toString().trim()

            // Validação de Campo Vazio
            if (nomeAparelho.isEmpty()) {
                // Toast de Erro
                Toast.makeText(this, "Por favor, insira o nome de um aparelho!", Toast.LENGTH_SHORT).show()
            } else {
                // Feedback de Sucesso:

                // 1. Altera o texto do TextView dinamicamente
                txtConfiguracoes.text = "Configurações: $nomeAparelho"

                // 2. Exibe o Toast de sucesso
                Toast.makeText(this, "Aparelho salvo com sucesso! 🎉", Toast.LENGTH_SHORT).show()

                // 3. Limpa o campo de texto (EditText) automaticamente
                editAparelho.text.clear()
            }
        }
    }
}