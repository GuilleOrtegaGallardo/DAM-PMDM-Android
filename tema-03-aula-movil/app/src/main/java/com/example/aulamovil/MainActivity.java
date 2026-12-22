// Autor: Ortega Gallardo Guillermo Luis
package com.example.aulamovil;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Botón Ejercicio 1: Ficha de usuario
        Button btn1 = findViewById(R.id.btnEjercicio1);
        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, FichaUsuarioActivity.class);
                startActivity(intent);
            }
        });

        // 2. Botón Ejercicio 2: Calculadora
        Button btn2 = findViewById(R.id.btnEjercicio2);
        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, CalculadoraActivity.class);
                startActivity(intent);
            }
        });

        // 3. Botón Ejercicio 3: Gestión de cursos
        Button btn3 = findViewById(R.id.btnEjercicio3);
        btn3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, GestionCursosActivity.class);
                startActivity(intent);
            }
        });

        // 4. Botón Ejercicio 4: Visor de imágenes
        Button btn4 = findViewById(R.id.btnEjercicio4);
        btn4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, VisorImagenesActivity.class);
                startActivity(intent);
            }
        });
    }
}