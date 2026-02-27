package com.exercise2;

// Producto.java

public class Producto {

    private final String nombre;
    private double precio;
    private int cantidad;
    private final String categoria;

    public Producto(String nombre, double precio, int cantidad, String categoria) {

        // Validar invariantes
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede ser nulo o vacío");
        }

        if (categoria == null || categoria.trim().isEmpty()) {
            throw new IllegalArgumentException("La categoría no puede ser nula o vacía");
        }

        if (Double.isNaN(precio) || precio <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor que 0");
        }

        if (cantidad < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa");
        }

        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
        this.categoria = categoria;
    }

    // Getters

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public String getCategoria() {
        return categoria;
    }

    // Setters con validación

    public void setPrecio(double precio) {
        if (Double.isNaN(precio) || precio <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor que 0");
        }
        this.precio = precio;
    }

    public void setCantidad(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa");
        }
        this.cantidad = cantidad;
    }
}