package com.example.aulamovil;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class CalculadoraActivity extends AppCompatActivity {

    private EditText editOp1, editOp2;
    private TextView textResultadoCalc;
    private Button btnSuma, btnResta, btnMultiplicacion, btnDivision;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculadora);

        // Enlazar los componentes de la interfaz
        editOp1 = findViewById(R.id.editOp1);
        editOp2 = findViewById(R.id.editOp2);
        textResultadoCalc = findViewById(R.id.textResultadoCalc);

        btnSuma = findViewById(R.id.btnSuma);
        btnResta = findViewById(R.id.btnResta);
        btnMultiplicacion = findViewById(R.id.btnMultiplicacion);
        btnDivision = findViewById(R.id.btnDivision);

        // CREACIÓN DE LA ÚNICA CLASE MANEJADORA DE EVENTOS (REQUISITO OBLIGATORIO)
        View.OnClickListener manejadorCalculadora = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String sOp1 = editOp1.getText().toString().trim();
                String sOp2 = editOp2.getText().toString().trim();

                // 1. Comprobar que ambos operandos contienen valores
                if (sOp1.isEmpty() || sOp2.isEmpty()) {
                    Toast.makeText(CalculadoraActivity.this, "Por favor, introduce ambos operandos.", Toast.LENGTH_SHORT).show();
                    return;
                }

                try {
                    // Conversión a valores reales (double)
                    double num1 = Double.parseDouble(sOp1);
                    double num2 = Double.parseDouble(sOp2);
                    double resultado = 0;

                    // 2. Identificar qué botón se ha pulsado mediante el identificador (getId)
                    int idBoton = v.getId();

                    if (idBoton == R.id.btnSuma) {
                        resultado = num1 + num2;
                    } else if (idBoton == R.id.btnResta) {
                        resultado = num1 - num2;
                    } else if (idBoton == R.id.btnMultiplicacion) {
                        resultado = num1 * num2;
                    } else if (idBoton == R.id.btnDivision) {
                        // 3. Controlar la división por cero
                        if (num2 == 0) {
                            Toast.makeText(CalculadoraActivity.this, "Error: No se puede dividir entre cero.", Toast.LENGTH_SHORT).show();
                            textResultadoCalc.setText("Resultado: Error (División por cero)");
                            return;
                        }
                        resultado = num1 / num2;
                    }

                    // 4. Mostrar el resultado en la interfaz
                    textResultadoCalc.setText("Resultado: " + resultado);

                } catch (NumberFormatException e) {
                    // Control de entradas no válidas
                    Toast.makeText(CalculadoraActivity.this, "Introduce números válidos.", Toast.LENGTH_SHORT).show();
                }
            }
        };

        // Asignar la MISMA instancia manejadora a los cuatro botones
        btnSuma.setOnClickListener(manejadorCalculadora);
        btnResta.setOnClickListener(manejadorCalculadora);
        btnMultiplicacion.setOnClickListener(manejadorCalculadora);
        btnDivision.setOnClickListener(manejadorCalculadora);
    }
}