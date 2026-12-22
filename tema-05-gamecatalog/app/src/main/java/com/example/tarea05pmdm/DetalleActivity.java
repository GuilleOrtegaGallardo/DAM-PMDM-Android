// Autor: Guillermo Ortega Gallardo
package com.example.tarea05pmdm;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetalleActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle);

        ImageView ivImagen = findViewById(R.id.ivDetalleImagen);
        TextView tvNombre = findViewById(R.id.tvDetalleNombre);
        TextView tvGenero = findViewById(R.id.tvDetalleGenero);
        TextView tvPlataforma = findViewById(R.id.tvDetallePlataforma);
        TextView tvAnio = findViewById(R.id.tvDetalleAnio);
        TextView tvDescripcion = findViewById(R.id.tvDetalleDescripcion);
        Button btnVolver = findViewById(R.id.btnVolver);

        String nombre = getIntent().getStringExtra(MainActivity.EXTRA_NOMBRE);
        String genero = getIntent().getStringExtra(MainActivity.EXTRA_GENERO);
        String plataforma = getIntent().getStringExtra(MainActivity.EXTRA_PLATAFORMA);
        int anio = getIntent().getIntExtra(MainActivity.EXTRA_ANIO, 0);
        int imagenResId = getIntent().getIntExtra(MainActivity.EXTRA_IMAGEN, R.drawable.fornite);
        String descripcion = getIntent().getStringExtra(MainActivity.EXTRA_DESCRIPCION);

        tvNombre.setText(nombre != null ? nombre : "");
        tvGenero.setText("Género: " + (genero != null ? genero : ""));
        tvPlataforma.setText("Plataforma: " + (plataforma != null ? plataforma : ""));
        tvAnio.setText("Año: " + anio);
        tvDescripcion.setText(descripcion != null ? descripcion : "");
        ivImagen.setImageResource(imagenResId);

        btnVolver.setOnClickListener(v -> finish());
    }
}