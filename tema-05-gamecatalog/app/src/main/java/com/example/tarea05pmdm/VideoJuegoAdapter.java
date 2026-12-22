// Autor: Guillermo Ortega Gallardo
package com.example.tarea05pmdm;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class VideoJuegoAdapter extends ArrayAdapter<VideoJuego> {

    public VideoJuegoAdapter(@NonNull Context context, @NonNull List<VideoJuego> juegos) {
        super(context, 0, juegos);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View filaView = convertView;
        if (filaView == null) {
            filaView = LayoutInflater.from(getContext()).inflate(R.layout.item_videojuego, parent, false);
        }

        VideoJuego juego = getItem(position);

        if (juego != null) {
            ImageView ivPortada = filaView.findViewById(R.id.ivItemPortada);
            TextView tvNombre = filaView.findViewById(R.id.tvItemNombre);
            TextView tvGenero = filaView.findViewById(R.id.tvItemGenero);
            TextView tvPlataforma = filaView.findViewById(R.id.tvItemPlataforma);

            ivPortada.setImageResource(juego.getImagenResId());
            tvNombre.setText(juego.getNombre());
            tvGenero.setText("Género: " + juego.getGenero());
            tvPlataforma.setText("Plataforma: " + juego.getPlataforma());
        }

        return filaView;
    }
}