package com.example.guiaturisticaguillermoluisortegagallardo;

public class Destino {
    private final String nombre;
    private final String pais;
    private final String descripcion;
    private final double precio;
    private final long fechaMillis;
    private final int iconoResId;

    public Destino(String nombre, String pais, String descripcion, double precio, long fechaMillis, int iconoResId) {
        this.nombre = nombre;
        this.pais = pais;
        this.descripcion = descripcion;
        this.precio = precio;
        this.fechaMillis = fechaMillis;
        this.iconoResId = iconoResId;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPais() {
        return pais;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    public long getFechaMillis() {
        return fechaMillis;
    }

    public int getIconoResId() {
        return iconoResId;
    }
}