package com.gerardosystem.app.entity;

public class Moto {

    private String marca;
    private int cilindraje;
    private String color;
    private double precio;
    public Moto(String marca, String color, int cilindraje, double precio) {
        this.marca = marca;
        this.color = color;
        this.cilindraje = cilindraje;
        this.precio = precio;
    }

    public int getCilindraje() {
        return cilindraje;
    }

    public void setCilindraje(int cilindraje) {
        this.cilindraje = cilindraje;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String toString() {
        return marca + " - " + color + " - " + cilindraje + "cc - $" + precio;
    }

}
