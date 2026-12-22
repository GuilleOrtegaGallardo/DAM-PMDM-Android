// Autor: Guillermo Luis Ortega Gallardo
package com.example.agendadeeventosdeguillermoluisortegagallardo;

import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        View mainView = findViewById(R.id.main);
        if (mainView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainView, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(
                        v.getPaddingLeft() + systemBars.left,
                        v.getPaddingTop() + systemBars.top,
                        v.getPaddingRight() + systemBars.right,
                        v.getPaddingBottom() + systemBars.bottom
                );
                return insets;
            });
        }

        RecyclerView rvEventos = findViewById(R.id.rvEventos);
        int columnas = getResources().getInteger(R.integer.columnas_eventos);
        rvEventos.setLayoutManager(new GridLayoutManager(this, columnas));

        List<Evento> eventos = new ArrayList<>();
        eventos.add(new Evento(
                "Festival Acústico de Otoño",
                "18/10/2026",
                "Auditorio Central",
                "Conciertos íntimos con artistas locales y acústicos en directo.",
                R.drawable.evento1
        ));
        eventos.add(new Evento(
                "Jornada de Desarrollo Android",
                "25/10/2026",
                "Centro de Innovación",
                "Charlas y talleres prácticos sobre diseño adaptable y arquitectura.",
                R.drawable.evento2
        ));
        eventos.add(new Evento(
                "Carrera Solidaria de Invierno",
                "08/11/2026",
                "Parque del Río",
                "Recorrido popular de 5 km abierto a todas las edades.",
                R.drawable.evento3
        ));
        eventos.add(new Evento(
                "Exposición Fotografía Urbana",
                "19/11/2026",
                "Sala Municipal",
                "Muestra fotográfica centrada en la vida cotidiana de la ciudad.",
                R.drawable.evento4
        ));

        rvEventos.setAdapter(new EventoAdapter(eventos));
    }
}