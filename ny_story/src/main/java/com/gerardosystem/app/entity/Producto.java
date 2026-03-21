package com.gerardosystem.app.entity;

import javafx.animation.PauseTransition;

public class Producto {

    
    private int codigo;
    private String descripcion;
    private int stock;
    private double compra;
    private double ventas;

    public Producto() {
    }

    public Producto(int codigo, String descripcion, int stock, double compra, double ventas) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.stock = stock;
        this.compra = compra;
        this.ventas = ventas;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public double getCompra() {
        return compra;
    }

    public void setCompra(double compra) {
        this.compra = compra;
    }

    public double getVentas() {
        return ventas;
    }

public void setVentas(double ventas) {
    this.ventas = ventas;
    }
    public String toString() {
        return "codigo: " + this.codigo + " - descripcion: " + 
        this.descripcion + " - stock: " + this.stock + " - compra: " + this.compra + " - ventas: " + this.ventas;
    }

    public Object setText(String string) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setText'");
    }
    
}
