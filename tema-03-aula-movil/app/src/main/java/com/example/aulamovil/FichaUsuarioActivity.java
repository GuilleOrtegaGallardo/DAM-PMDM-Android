package com.example.aulamovil;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class FichaUsuarioActivity extends AppCompatActivity {

    private EditText editNombre, editApellidos, editEdad, editCorreo;
    private Button btnMostrar, btnLimpiar;
    private TextView textResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ficha_usuario);

        // Enlazar componentes de la interfaz
        editNombre = findViewById(R.id.editNombre);
        editApellidos = findViewById(R.id.editApellidos);
        editEdad = findViewById(R.id.editEdad);
        editCorreo = findViewById(R.id.editCorreo);
        btnMostrar = findViewById(R.id.btnMostrar);
        btnLimpiar = findViewById(R.id.btnLimpiar);
        textResultado = findViewById(R.id.textResultado);

        // Listener para el botón "Mostrar"
        btnMostrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nombre = editNombre.getText().toString().trim();
                String apellidos = editApellidos.getText().toString().trim();
                String edad = editEdad.getText().toString().trim();
                String correo = editCorreo.getText().toString().trim();

                // Comprobar si algún campo obligatorio está vacío
                if (nombre.isEmpty() || apellidos.isEmpty() || edad.isEmpty() || correo.isEmpty()) {
                    // Mostrar Toast informativo y no presentar la ficha (requisito)
                    Toast.makeText(FichaUsuarioActivity.this, "Por favor, completa todos los campos obligatorios.", Toast.LENGTH_SHORT).show();
                    textResultado.setText(""); // Limpiar resultado anterior si faltan datos
                } else {
                    // Si los datos son válidos, mostrarlos en el TextView en azul y 20sp
                    String resultado = "Ficha de Usuario:\n" +
                            "• Nombre: " + nombre + "\n" +
                            "• Apellidos: " + apellidos + "\n" +
                            "• Edad: " + edad + " años\n" +
                            "• Correo: " + correo;
                    textResultado.setText(resultado);
                }
            }
        });

        // Listener para el botón "Limpiar"
        btnLimpiar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Vaciar los campos de texto y el resultado
                editNombre.setText("");
                editApellidos.setText("");
                editEdad.setText("");
                editCorreo.setText("");
                textResultado.setText("");

                Toast.makeText(FichaUsuarioActivity.this, "Campos limpiados", Toast.LENGTH_SHORT).show();
            }
        });
    }
}