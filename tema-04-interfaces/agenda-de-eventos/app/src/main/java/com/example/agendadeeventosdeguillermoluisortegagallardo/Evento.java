package com.example.agendadeeventosdeguillermoluisortegagallardo;

public class Evento {
    private final String nombre;
    private final String fecha;
    private final String lugar;
    private final String descripcion;
    private final int iconoResId;

    public Evento(String nombre, String fecha, String lugar, String descripcion, int iconoResId) {
        this.nombre = nombre;
        this.fecha = fecha;
        this.lugar = lugar;
        this.descripcion = descripcion;
        this.iconoResId = iconoResId;
    }

    public String getNombre() {
        return nombre;
    }

    public String getFecha() {
        return fecha;
    }

    public String getLugar() {
        return lugar;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getIconoResId() {
        return iconoResId;
    }
}