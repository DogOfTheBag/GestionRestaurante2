package com.example.gestionrestaurante;

import java.util.ArrayList;

public class Mesa {
    private String nombre;
    private ArrayList<Plato> platos;
    private int MAX_PLATOS;
    private final int MIN_PLATOS = 0;
    private double cuentaTotal;
    private int numPlatos;
    //este arrayList lo vamos a usar para guardar los platos pedidos para borrarlos despues
    private ArrayList<Plato> pedidos = new ArrayList<>();


    public Mesa(String nombre, ArrayList<Plato> platos, int MAX_PLATOS) {
        this.nombre = nombre;
        this.platos = platos;
        this.MAX_PLATOS = MAX_PLATOS;
        numPlatos = 0;
        cuentaTotal = 0;
    }
    //igual que la que hicimos pero cuando añadimos le metemos al arraylist el plato pedido
    public int agregarPlato(Plato p){
        if (numPlatos >= MAX_PLATOS) {
            return -1;
        }
        pedidos.add(p);
        numPlatos++;
        return numPlatos;
    }
    //lo mismo pero eliminando
    public int eliminarPlato(int index){
        if (numPlatos <= MIN_PLATOS) {
            return -1;
        }
        pedidos.remove(index);
        numPlatos--;
        return numPlatos;
    }

    public int getNumPlatos() {
        return numPlatos;
    }

    public void setNumPlatos(int numPlatos) {
        this.numPlatos = numPlatos;
    }

    public double getCuentaTotal() {
        return cuentaTotal;
    }

    public void setCuentaTotal(double cuentaTotal) {
        this.cuentaTotal = cuentaTotal;
    }

    public int getMIN_PLATOS() {
        return MIN_PLATOS;
    }

    public int getMAX_PLATOS() {
        return MAX_PLATOS;
    }

    public void setMAX_PLATOS(int MAX_PLATOS) {
        this.MAX_PLATOS = MAX_PLATOS;
    }

    public ArrayList<Plato> getPlatos() {
        return platos;
    }

    public void setPlatos(ArrayList<Plato> platos) {
        this.platos = platos;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ArrayList<Plato> getPedidos() {
        return pedidos;
    }

    @Override
    public String toString() {
        return nombre +  ", platos: " + platos + ", numPlatos: " + numPlatos + ", cuentaTotal: " + cuentaTotal;
    }
}
