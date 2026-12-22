// Autor: Guillermo Ortega Gallardo
package com.example.tarea05pmdm;

public class VideoJuego {
    private String nombre;
    private String genero;
    private String plataforma;
    private int anio;
    private int imagenResId;
    private String descripcion;

    public VideoJuego(String nombre, String genero, String plataforma, int anio, int imagenResId, String descripcion) {
        this.nombre = nombre;
        this.genero = genero;
        this.plataforma = plataforma;
        this.anio = anio;
        this.imagenResId = imagenResId;
        this.descripcion = descripcion;
    }

    public String getNombre() {
        return nombre;
    }

    public String getGenero() {
        return genero;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public int getAnio() {
        return anio;
    }

    public int getImagenResId() {
        return imagenResId;
    }

    public String getDescripcion() {
        return descripcion;
    }
}