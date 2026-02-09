package com.example.osmdroid4ejercicio;

public class GeoPunto {

    private String nombre;
    private double lat;
    private double lon;
    private boolean seleccionado;

    public GeoPunto(String nombre, double lat, double lon) {
        this.nombre = nombre;
        this.lat = lat;
        this.lon = lon;
        this.seleccionado = false;
    }

    public String getNombre() { return nombre; }
    public double getLat() { return lat; }
    public double getLon() { return lon; }

    public boolean isSeleccionado() { return seleccionado; }
    public void setSeleccionado(boolean seleccionado) {
        this.seleccionado = seleccionado;
    }
}
