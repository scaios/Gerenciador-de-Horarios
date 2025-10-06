package com.example.app_gerenciar_horarios_aula;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

public class GerenciarHorarios extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gerenciar_horarios);

        LinearLayout linearCadastrarHorario = findViewById(R.id.LinearCadastrarHorario);
        LinearLayout linearHorarios = findViewById(R.id.LinearHorarios);
        LinearLayout linearSobre = findViewById(R.id.LinearSobre);

        linearCadastrarHorario.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(GerenciarHorarios.this, CadastrarHorario.class);
                startActivity(intent);
            }
        });

        linearHorarios.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(GerenciarHorarios.this, VerHorario.class);
                startActivity(intent);
            }
        });

        linearSobre.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(GerenciarHorarios.this, Sobre.class);
                startActivity(intent);
            }
        });
    }
}