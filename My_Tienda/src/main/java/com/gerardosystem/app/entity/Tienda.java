package com.gerardosystem.app.entity;

public class Tienda {
    private String producto;
    private String descripcion;
    private double precio;

    public Tienda(String producto, String descripcion, double precio) {
        this.producto = producto;
        this.descripcion = descripcion;
        this.precio = precio;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
    public String toString(){
        return "Producto: " + producto + ", Descripcion: " + descripcion + ", Precio: " + precio;
    }
    
}
