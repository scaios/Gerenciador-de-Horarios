package com.example.app_gerenciar_horarios_aula;

import android.content.ContentValues;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Cadastro_usuario extends AppCompatActivity {

    private EditText etNome, etEmail, etSenha;
    private Button btnCadastrar;
    private TextView tvVoltarLogin;
    private SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro_usuario);

        etNome = findViewById(R.id.etNome);
        etEmail = findViewById(R.id.etEmail);
        etSenha = findViewById(R.id.etSenha);
        btnCadastrar = findViewById(R.id.btnCadastrar);
        tvVoltarLogin = findViewById(R.id.TvVoltarLogin);

        db = openOrCreateDatabase("meuapp.db", MODE_PRIVATE, null);
        db.execSQL("CREATE TABLE IF NOT EXISTS usuario (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nome VARCHAR(50), " +
                "email VARCHAR(75), " +
                "senha VARCHAR(12));");

        btnCadastrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nome = etNome.getText().toString().trim();
                String email = etEmail.getText().toString().trim();
                String senha = etSenha.getText().toString().trim();

                if (nome.isEmpty() || email.isEmpty() || senha.isEmpty()) {
                    Toast.makeText(Cadastro_usuario.this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show();
                } else {
                    ContentValues values = new ContentValues();
                    values.put("nome", nome);
                    values.put("email", email);
                    values.put("senha", senha);

                    long resultado = db.insert("usuario", null, values);

                    if (resultado != -1) {
                        Toast.makeText(Cadastro_usuario.this, "Cadastro realizado com sucesso!", Toast.LENGTH_SHORT).show();
                        // Volta para a tela de login
                        Intent intent = new Intent(Cadastro_usuario.this, MainActivity.class);
                        startActivity(intent);
                        finish();
                    } else {
                        Toast.makeText(Cadastro_usuario.this, "Erro ao cadastrar usuário.", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });

        tvVoltarLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Fecha a tela atual e volta para o Login
                finish();
            }
        });
    }

    @Override
    protected void onDestroy() {
        if (db != null) {
            db.close();
        }
        super.onDestroy();
    }
}