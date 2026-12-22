package com.example.agendadeeventosdeguillermoluisortegagallardo;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class EventoAdapter extends RecyclerView.Adapter<EventoAdapter.EventoViewHolder> {

    private final List<Evento> listaEventos;

    public EventoAdapter(List<Evento> listaEventos) {
        this.listaEventos = listaEventos;
    }

    @NonNull
    @Override
    public EventoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_evento, parent, false);
        return new EventoViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull EventoViewHolder holder, int position) {
        Evento evento = listaEventos.get(position);
        Context context = holder.itemView.getContext();

        holder.tvNombreEvento.setText(evento.getNombre());
        holder.tvFechaEvento.setText(context.getString(R.string.label_fecha) + " " + evento.getFecha());
        holder.tvLugarEvento.setText(context.getString(R.string.label_lugar) + " " + evento.getLugar());
        holder.tvDescripcionEvento.setText(evento.getDescripcion());
        holder.ivIconoEvento.setImageResource(evento.getIconoResId());
    }

    @Override
    public int getItemCount() {
        return listaEventos.size();
    }

    static class EventoViewHolder extends RecyclerView.ViewHolder {
        ImageView ivIconoEvento;
        TextView tvNombreEvento;
        TextView tvFechaEvento;
        TextView tvLugarEvento;
        TextView tvDescripcionEvento;

        EventoViewHolder(@NonNull View itemView) {
            super(itemView);
            ivIconoEvento = itemView.findViewById(R.id.ivIconoEvento);
            tvNombreEvento = itemView.findViewById(R.id.tvNombreEvento);
            tvFechaEvento = itemView.findViewById(R.id.tvFechaEvento);
            tvLugarEvento = itemView.findViewById(R.id.tvLugarEvento);
            tvDescripcionEvento = itemView.findViewById(R.id.tvDescripcionEvento);
        }
    }
}