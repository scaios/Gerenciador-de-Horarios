package com.example.app_gerenciar_horarios_aula;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class Cadastro_sucesso extends AppCompatActivity {

    private AppCompatButton btnVoltarLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro_sucesso);

        btnVoltarLogin = findViewById(R.id.btnVoltarLogin);

        btnVoltarLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Cadastro_sucesso.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }
}
