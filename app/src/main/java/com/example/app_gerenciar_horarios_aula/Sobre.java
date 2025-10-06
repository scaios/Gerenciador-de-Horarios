package com.example.app_gerenciar_horarios_aula;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;


public class Sobre extends AppCompatActivity {

    private Button btnVoltar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sobre);

        btnVoltar = findViewById(R.id.btnVoltar);

        Button backButton = findViewById(R.id.btnVoltar);

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Sobre.this, GerenciarHorarios.class);
                startActivity(intent);
                finish();
            }
        });
    }
}