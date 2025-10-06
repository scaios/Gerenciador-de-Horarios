package com.example.app_gerenciar_horarios_aula;

import android.content.ContentValues;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CadastrarHorario extends AppCompatActivity {

    private Spinner spDiaSemana;
    private EditText etHorario, etSala, etProfessor;
    private Button btnCadastrar, btnLimpar, btnVoltar;
    private SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastrar_horario);

        spDiaSemana = findViewById(R.id.spDiaSemana);
        etHorario = findViewById(R.id.etHorario);
        etSala = findViewById(R.id.etSala);
        etProfessor = findViewById(R.id.etProfessor);
        btnCadastrar = findViewById(R.id.btnCadastrar);
        btnLimpar = findViewById(R.id.btnLimpar);
        btnVoltar = findViewById(R.id.btnVoltar);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.dias_da_semana,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spDiaSemana.setAdapter(adapter);

        db = openOrCreateDatabase("meuapp.db", MODE_PRIVATE, null);
        db.execSQL("CREATE TABLE IF NOT EXISTS horarios (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "dia_semana VARCHAR(15), " +
                "horario VARCHAR(5), " +
                "sala VARCHAR(4), " +
                "professor VARCHAR(30));");

        btnCadastrar.setOnClickListener(v -> {
            String diaSemana = spDiaSemana.getSelectedItem().toString();
            String horario = etHorario.getText().toString().trim();
            String sala = etSala.getText().toString().trim();
            String professor = etProfessor.getText().toString().trim();

            if (diaSemana.isEmpty() || horario.isEmpty() || sala.isEmpty() || professor.isEmpty()) {
                Toast.makeText(this, "Por favor, preencha todos os campos.", Toast.LENGTH_SHORT).show();
            } else {
                ContentValues values = new ContentValues();
                values.put("dia_semana", diaSemana);
                values.put("horario", horario);
                values.put("sala", sala);
                values.put("professor", professor);

                long resultado = db.insert("horarios", null, values);
                if (resultado != -1) {
                    Toast.makeText(this, "Horário cadastrado com sucesso!", Toast.LENGTH_SHORT).show();
                    limparCampos();
                } else {
                    Toast.makeText(this, "Erro ao cadastrar horário.", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnLimpar.setOnClickListener(v -> limparCampos());

        // Listener do botão Voltar
        btnVoltar.setOnClickListener(v -> finish());
    }

    private void limparCampos() {
        etHorario.setText("");
        etSala.setText("");
        etProfessor.setText("");
        spDiaSemana.setSelection(0);
    }
}