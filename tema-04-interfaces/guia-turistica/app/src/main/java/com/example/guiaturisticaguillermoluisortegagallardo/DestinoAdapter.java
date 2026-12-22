package com.example.guiaturisticaguillermoluisortegagallardo;

import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.text.DateFormat;
import java.text.NumberFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class DestinoAdapter extends RecyclerView.Adapter<DestinoAdapter.DestinoViewHolder> {

    private final Context context;
    private final List<Destino> listaDestinos;
    private final Locale localeActual;

    public DestinoAdapter(Context context, List<Destino> listaDestinos) {
        this.context = context;
        this.listaDestinos = listaDestinos;
        this.localeActual = obtenerLocaleActual(context);
    }

    private Locale obtenerLocaleActual(Context ctx) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            return ctx.getResources().getConfiguration().getLocales().get(0);
        } else {
            return ctx.getResources().getConfiguration().locale;
        }
    }

    @NonNull
    @Override
    public DestinoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(context).inflate(R.layout.item_destino, parent, false);
        return new DestinoViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull DestinoViewHolder holder, int position) {
        Destino destino = listaDestinos.get(position);

        NumberFormat formatoMoneda = NumberFormat.getCurrencyInstance(localeActual);
        DateFormat formatoFecha = DateFormat.getDateInstance(DateFormat.MEDIUM, localeActual);

        String precioFormateado = formatoMoneda.format(destino.getPrecio());
        String fechaFormateada = formatoFecha.format(new Date(destino.getFechaMillis()));

        holder.ivIcono.setImageResource(destino.getIconoResId());
        holder.tvNombre.setText(destino.getNombre());
        holder.tvPais.setText(context.getString(R.string.label_pais) + " " + destino.getPais());
        holder.tvPrecio.setText(context.getString(R.string.label_precio) + " " + precioFormateado);
        holder.tvFecha.setText(context.getString(R.string.label_fecha) + " " + fechaFormateada);
        holder.tvDescripcion.setText(destino.getDescripcion());
    }

    @Override
    public int getItemCount() {
        return listaDestinos.size();
    }

    public static class DestinoViewHolder extends RecyclerView.ViewHolder {
        ImageView ivIcono;
        TextView tvNombre, tvPais, tvPrecio, tvFecha, tvDescripcion;

        public DestinoViewHolder(@NonNull View itemView) {
            super(itemView);
            ivIcono = itemView.findViewById(R.id.ivIconoDestino);
            tvNombre = itemView.findViewById(R.id.tvNombreDestino);
            tvPais = itemView.findViewById(R.id.tvPaisDestino);
            tvPrecio = itemView.findViewById(R.id.tvPrecioDestino);
            tvFecha = itemView.findViewById(R.id.tvFechaDestino);
            tvDescripcion = itemView.findViewById(R.id.tvDescripcionDestino);
        }
    }
}