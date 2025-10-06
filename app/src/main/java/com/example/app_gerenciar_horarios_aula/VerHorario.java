package com.example.app_gerenciar_horarios_aula;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class VerHorario extends AppCompatActivity {

    private SQLiteDatabase db;
    private Spinner spDiaSemana;
    private ListView lvHorarios;
    private TextView tvHorariosTitle;
    private ArrayAdapter<String> horariosAdapter;
    private List<String> listaHorarios;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ver_horario);

        spDiaSemana = findViewById(R.id.spDiaSemana);
        lvHorarios = findViewById(R.id.lvHorarios);
        tvHorariosTitle = findViewById(R.id.tvHorariosTitle);

        db = openOrCreateDatabase("meuapp.db", MODE_PRIVATE, null);

        listaHorarios = new ArrayList<>();
        horariosAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listaHorarios);
        lvHorarios.setAdapter(horariosAdapter);

        setupDiaSemanaSpinner();

        spDiaSemana.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String diaSelecionado = (String) parent.getItemAtPosition(position);
                if (diaSelecionado != null && !diaSelecionado.equals("Selecione o Dia")) {
                    carregarHorarios(diaSelecionado);
                } else {
                    // Limpa a lista se "Selecione o Dia" for escolhido
                    tvHorariosTitle.setVisibility(View.GONE);
                    listaHorarios.clear();
                    horariosAdapter.notifyDataSetChanged();
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Não faz nada
            }
        });

        findViewById(R.id.btnVoltar).setOnClickListener(v -> finish());
    }

    private void setupDiaSemanaSpinner() {
        Set<String> diasUnicos = new HashSet<>();
        Cursor cursor = db.rawQuery("SELECT DISTINCT dia_semana FROM horarios", null);

        if (cursor != null && cursor.moveToFirst()) {
            do {
                diasUnicos.add(cursor.getString(0));
            } while (cursor.moveToNext());
            cursor.close();
        }

        List<String> diasOrdenados = new ArrayList<>(diasUnicos);
        diasOrdenados.add(0, "Selecione o Dia"); // Adiciona o item de placeholder

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, diasOrdenados);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spDiaSemana.setAdapter(adapter);
    }

    private void carregarHorarios(String dia) {
        listaHorarios.clear();
        Cursor cursor = db.rawQuery("SELECT horario, sala, professor FROM horarios WHERE dia_semana = ? ORDER BY horario", new String[]{dia});

        if (cursor != null && cursor.moveToFirst()) {
            tvHorariosTitle.setVisibility(View.VISIBLE);
            do {
                String horario = cursor.getString(0);
                String sala = cursor.getString(1);
                String professor = cursor.getString(2);
                listaHorarios.add("Horário: " + horario + " | Sala: " + sala + " | Professor: " + professor);
            } while (cursor.moveToNext());
            cursor.close();
        } else {
            Toast.makeText(this, "Nenhum horário cadastrado para este dia.", Toast.LENGTH_SHORT).show();
            tvHorariosTitle.setVisibility(View.GONE);
        }

        horariosAdapter.notifyDataSetChanged();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (db != null && db.isOpen()) {
            db.close();
        }
    }
}