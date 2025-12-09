package com.example.gestionrestaurante;

public class Plato {
    /*Estoy pensando que debería hacer un menú que se cargue para todas las mesas, no va a ser que
    * una mesa tenga unos platos y otra otros.*/
    private String nombre;
    private String descripcion;
    private double precio;

    public Plato(String nombre, String descripcion, double precio) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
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

    @Override
    public String toString() {
        return   nombre +": " + descripcion + ". " + precio +   " €";
    }
}
