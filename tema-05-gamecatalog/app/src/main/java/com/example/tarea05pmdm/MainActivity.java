// Autor: Guillermo Ortega Gallardo
package com.example.tarea05pmdm;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    public static final String EXTRA_NOMBRE = "extra_nombre";
    public static final String EXTRA_GENERO = "extra_genero";
    public static final String EXTRA_PLATAFORMA = "extra_plataforma";
    public static final String EXTRA_ANIO = "extra_anio";
    public static final String EXTRA_IMAGEN = "extra_imagen";
    public static final String EXTRA_DESCRIPCION = "extra_descripcion";

    private List<VideoJuego> listaVideojuegos;
    private VideoJuegoAdapter adapter;
    private ListView lvVideojuegos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbarMain);
        setSupportActionBar(toolbar);

        lvVideojuegos = findViewById(R.id.lvVideojuegos);

        cargarCatalogo();
        adapter = new VideoJuegoAdapter(this, listaVideojuegos);
        lvVideojuegos.setAdapter(adapter);

        registerForContextMenu(lvVideojuegos);

        lvVideojuegos.setOnItemClickListener((parent, view, position, id) -> {
            VideoJuego seleccionado = listaVideojuegos.get(position);
            abrirDetalle(seleccionado);
        });
    }

    private void cargarCatalogo() {
        listaVideojuegos = new ArrayList<>();
        listaVideojuegos.add(new VideoJuego(
                "Fortnite",
                "Battle Royale / Acción",
                "PC / Consolas / Móvil",
                2017,
                R.drawable.fornite,
                "Juego multijugador de supervivencia y construcción con modos Battle Royale y distintas experiencias."
        ));
        listaVideojuegos.add(new VideoJuego(
                "Minecraft",
                "Sandbox / Supervivencia",
                "PC / Consolas / Móvil",
                2011,
                R.drawable.minecraft,
                "Mundo abierto formado por bloques para explorar, recolectar recursos, construir y sobrevivir."
        ));
    }

    public void abrirDetalle(VideoJuego juego) {
        Intent intent = new Intent(MainActivity.this, DetalleActivity.class);
        intent.putExtra(EXTRA_NOMBRE, juego.getNombre());
        intent.putExtra(EXTRA_GENERO, juego.getGenero());
        intent.putExtra(EXTRA_PLATAFORMA, juego.getPlataforma());
        intent.putExtra(EXTRA_ANIO, juego.getAnio());
        intent.putExtra(EXTRA_IMAGEN, juego.getImagenResId());
        intent.putExtra(EXTRA_DESCRIPCION, juego.getDescripcion());
        startActivity(intent);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        int colorGrisClaro = Color.parseColor("#E6E1E5");
        for (int i = 0; i < menu.size(); i++) {
            MenuItem item = menu.getItem(i);
            SpannableString spanString = new SpannableString(item.getTitle().toString());
            spanString.setSpan(new ForegroundColorSpan(colorGrisClaro), 0, spanString.length(), 0);
            item.setTitle(spanString);
        }
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.opcion_acerca_de) {
            new AlertDialog.Builder(this)
                    .setTitle("Acerca de")
                    .setMessage("Aplicación: GameCatalog\nVersión: 1.0\nAutor: Guillermo Ortega Gallardo")
                    .setPositiveButton("Aceptar", null)
                    .show();
            return true;
        } else if (id == R.id.opcion_ayuda) {
            new AlertDialog.Builder(this)
                    .setTitle("Ayuda")
                    .setMessage("Pulsa sobre un videojuego del catálogo para ver sus detalles, o mantén pulsado un elemento para abrir el menú contextual.")
                    .setPositiveButton("Entendido", null)
                    .show();
            return true;
        } else if (id == R.id.opcion_salir) {
            finishAffinity();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        if (v.getId() == R.id.lvVideojuegos) {
            getMenuInflater().inflate(R.menu.menu_contextual_videojuego, menu);
            AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;
            VideoJuego juego = listaVideojuegos.get(info.position);
            menu.setHeaderTitle(juego.getNombre());
        }
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
        if (info == null) {
            return super.onContextItemSelected(item);
        }

        VideoJuego seleccionado = listaVideojuegos.get(info.position);
        int id = item.getItemId();

        if (id == R.id.ctx_ver_detalles) {
            abrirDetalle(seleccionado);
            return true;
        } else if (id == R.id.ctx_compartir) {
            Toast.makeText(this, "Compartiendo: " + seleccionado.getNombre(), Toast.LENGTH_SHORT).show();
            return true;
        }

        return super.onContextItemSelected(item);
    }
}