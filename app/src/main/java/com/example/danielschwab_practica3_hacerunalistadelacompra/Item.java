package com.example.danielschwab_practica3_hacerunalistadelacompra;

import java.io.Serializable;

/**
 * Modelo de un artículo de la lista de la compra.
 * Guarda el nombre, la cantidad y la imagen (id del drawable) del artículo.
 * Implementa Serializable para poder guardar la lista al girar la pantalla.
 */
public class Item implements Serializable {

    private String nombre;
    private int cantidad;
    private int imagenResId; // R.drawable.xxx

    public Item(String nombre, int cantidad, int imagenResId) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.imagenResId = imagenResId;
    }

    /** Constructor "básico" del enunciado (nombre y cantidad) con imagen por defecto. */
    public Item(String nombre, int cantidad) {
        this(nombre, cantidad, R.drawable.ic_producto);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public int getImagenResId() {
        return imagenResId;
    }

    public void setImagenResId(int imagenResId) {
        this.imagenResId = imagenResId;
    }
}

