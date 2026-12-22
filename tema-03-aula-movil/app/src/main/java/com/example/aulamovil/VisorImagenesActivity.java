package com.example.aulamovil;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.appcompat.app.AppCompatActivity;

public class VisorImagenesActivity extends AppCompatActivity {

    private ImageView imageViewVisor;
    private Button btnCambiarImagen, btnRestablecer;
    private CheckBox chkHabilitarBoton;
    private RadioGroup radioGroupVisibilidad;
    private RadioButton rbMostrar, rbOcultar;

    // Variable para controlar qué imagen se está mostrando actualmente
    private boolean esImagenUno = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_visor_imagenes);

        // Enlazar los componentes de la interfaz
        imageViewVisor = findViewById(R.id.imageViewVisor);
        btnCambiarImagen = findViewById(R.id.btnCambiarImagen);
        btnRestablecer = findViewById(R.id.btnRestablecer);
        chkHabilitarBoton = findViewById(R.id.chkHabilitarBoton);
        radioGroupVisibilidad = findViewById(R.id.radioGroupVisibilidad);
        rbMostrar = findViewById(R.id.rbMostrar);
        rbOcultar = findViewById(R.id.rbOcultar);

        // ESTADO INICIAL REQUERIDO: CheckBox marcado y opción "Mostrar" seleccionada
        restablecerEstadoInicial();

        // 1. Evento del botón "Cambiar imagen": alterna entre dos recursos gráficos
        btnCambiarImagen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (esImagenUno) {
                    imageViewVisor.setImageResource(android.R.drawable.ic_menu_camera);
                    esImagenUno = false;
                } else {
                    imageViewVisor.setImageResource(android.R.drawable.ic_menu_gallery);
                    esImagenUno = true;
                }
            }
        });

        // 2. Evento del CheckBox: habilita o deshabilita el botón de cambiar imagen
        chkHabilitarBoton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                boolean estaMarcado = chkHabilitarBoton.isChecked();
                btnCambiarImagen.setEnabled(estaMarcado);
            }
        });

        // 3. Evento del RadioGroup: muestra u oculta el ImageView según la opción
        radioGroupVisibilidad.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (checkedId == R.id.rbMostrar) {
                    imageViewVisor.setVisibility(View.VISIBLE);
                } else if (checkedId == R.id.rbOcultar) {
                    imageViewVisor.setVisibility(View.GONE); // Oculta y libera espacio
                }
            }
        });

        // 4. Evento del botón "Restablecer": devuelve los controles al estado inicial
        btnRestablecer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                restablecerEstadoInicial();
            }
        });
    }

    // Método auxiliar para configurar el estado inicial de la pantalla
    private void restablecerEstadoInicial() {
        chkHabilitarBoton.setChecked(true);
        btnCambiarImagen.setEnabled(true);
        rbMostrar.setChecked(true); // Esto activa automáticamente el listener del RadioGroup
        imageViewVisor.setImageResource(android.R.drawable.ic_menu_gallery);
        esImagenUno = true;
    }
}