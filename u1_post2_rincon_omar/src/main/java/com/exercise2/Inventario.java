package com.exercise2;

// Inventario.java

import java.util.*;
import java.util.stream.Collectors;

public class Inventario {

    private final Map<String, Producto> productos;
    private final int umbralMinimo;

    public Inventario() {
        this(5); // Umbral por defecto
    }

    public Inventario(int umbralMinimo) {
        if (umbralMinimo < 0) {
            throw new IllegalArgumentException("El umbral mínimo no puede ser negativo");
        }
        this.productos = new HashMap<>();
        this.umbralMinimo = umbralMinimo;
    }

    public void agregarProducto(String nombre, double precio, int cantidad, String categoria) {

        if (productos.containsKey(nombre)) {
            throw new IllegalArgumentException("El producto ya existe");
        }

        Producto nuevo = new Producto(nombre, precio, cantidad, categoria);
        productos.put(nombre, nuevo);
    }

    public void vender(String nombre, int cantidad) {

        Producto producto = productos.get(nombre);

        if (producto == null) {
            throw new IllegalArgumentException("El producto no existe");
        }

        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que 0");
        }

        if (producto.getCantidad() < cantidad) {
            throw new IllegalArgumentException("Stock insuficiente");
        }

        producto.setCantidad(producto.getCantidad() - cantidad);
    }

    public void restock(String nombre, int cantidad) {

        Producto producto = productos.get(nombre);

        if (producto == null) {
            throw new IllegalArgumentException("El producto no existe");
        }

        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que 0");
        }

        producto.setCantidad(producto.getCantidad() + cantidad);
    }

    public int consultarStock(String nombre) {

        Producto producto = productos.get(nombre);

        if (producto == null) {
            throw new IllegalArgumentException("El producto no existe");
        }

        return producto.getCantidad();
    }

    public List<Producto> productosStockBajo() {

        return productos.values()
                .stream()
                .filter(p -> p.getCantidad() < umbralMinimo)
                .collect(Collectors.toList());
    }

    public double valorTotal() {

        return productos.values()
                .stream()
                .mapToDouble(p -> p.getPrecio() * p.getCantidad())
                .sum();
    }

    public void aplicarDescuento(String categoria, double porcentaje) {

        if (porcentaje < 0 || porcentaje > 50) {
            throw new IllegalArgumentException("El porcentaje debe estar entre 0 y 50");
        }

        boolean categoriaExiste = false;

        for (Producto p : productos.values()) {
            if (p.getCategoria().equals(categoria)) {
                categoriaExiste = true;
                double nuevoPrecio = p.getPrecio() * (1 - porcentaje / 100.0);
                p.setPrecio(nuevoPrecio);
            }
        }

        if (!categoriaExiste) {
            throw new IllegalArgumentException("La categoría no existe");
        }
    }
}
