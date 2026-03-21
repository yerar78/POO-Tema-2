package com.gerardosystem.app.entity;

public class Ropa {
    private String ropa;
    private String color;
    private String talla;

    public Ropa(String ropa, String color, String talla) {
        this.ropa = ropa;
        this.color = color;
        this.talla = talla;
    }

    public String getRopa() {
        return ropa;
    }

    public void setRopa(String ropa) {
        this.ropa = ropa;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getTalla() {
        return talla;
    }

    public void setTalla(String talla) {
        this.talla = talla;
    }
    
    @Override
    public String toString() {
        return "Ropa: " + ropa + ", Color: " + color + ", Talla: " + talla;
    }
    
}
