package com.gerardosystem.app.entity;

public class Animal {
    private String nombre;
    private int año;
    private String color;

    public Animal() {
    }

    public String getNombre() {
        return nombre;
    }

    public int getAño() {
        return año;
    }

    public String getColor() {
        return color;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setAño(int año) {
        this.año = año;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public String toString() {
        return "Animal{" +
                "nombre='" + nombre + '\'' +
                ", año=" + año +
                ", color='" + color + '\'' +
                '}';
    }
}
