package com.example.aulamovil;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class GestionCursosActivity extends AppCompatActivity {

    private RadioGroup radioGroupCursos;
    private CheckBox chkAnticipada, chkEstudiante;
    private Button btnCalcularCurso;
    private TextView textResultadoCurso;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gestion_cursos);

        // Enlazar controles
        radioGroupCursos = findViewById(R.id.radioGroupCursos);
        chkAnticipada = findViewById(R.id.chkAnticipada);
        chkEstudiante = findViewById(R.id.chkEstudiante);
        btnCalcularCurso = findViewById(R.id.btnCalcularCurso);
        textResultadoCurso = findViewById(R.id.textResultadoCurso);

        // Evento del botón Calcular mediante listener en Java
        btnCalcularCurso.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int idCursoSeleccionado = radioGroupCursos.getCheckedRadioButtonId();

                // Validación: Si no se ha seleccionado ningún curso
                if (idCursoSeleccionado == -1) {
                    Toast.makeText(GestionCursosActivity.this, "Por favor, selecciona un curso antes de calcular.", Toast.LENGTH_LONG).show();
                    textResultadoCurso.setText("");
                    return;
                }

                double precioBase = 0;
                String nombreCurso = "";

                // Identificar el curso seleccionado y asignar su precio base
                if (idCursoSeleccionado == R.id.rbAndroid) {
                    precioBase = 180.0;
                    nombreCurso = "Curso de Android";
                } else if (idCursoSeleccionado == R.id.rbJava) {
                    precioBase = 150.0;
                    nombreCurso = "Curso de Java";
                } else if (idCursoSeleccionado == R.id.rbBasesDatos) {
                    precioBase = 120.0;
                    nombreCurso = "Curso de Bases de Datos";
                }

                double descuentoTotal = 0;

                // Comprobar descuentos opcionales (pueden combinarse)
                if (chkAnticipada.isChecked()) {
                    descuentoTotal += 0.10; // 10%
                }
                if (chkEstudiante.isChecked()) {
                    descuentoTotal += 0.05; // 5%
                }

                // Cálculo del precio final aplicando la suma de descuentos
                double importeFinal = precioBase - (precioBase * descuentoTotal);

                // Mostrar el resultado formateado
                String resultado = "Curso: " + nombreCurso + "\nImporte final: " + String.format("%.2f", importeFinal) + " €";
                textResultadoCurso.setText(resultado);

                // Mostrar también el mensaje por Toast como pide la tarea
                Toast.makeText(GestionCursosActivity.this, nombreCurso + " - Total: " + String.format("%.2f", importeFinal) + " €", Toast.LENGTH_LONG).show();
            }
        });
    }
}