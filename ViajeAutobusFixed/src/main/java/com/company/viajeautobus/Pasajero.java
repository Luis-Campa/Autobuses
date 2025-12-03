package com.company.viajeautobus;

public class Pasajero {
    private String nombre;
    private String origen;
    private String destino;
    private double precio;
    private int numeroAsiento;

    public Pasajero(String nombre, String origen, String destino, double precio, int numeroAsiento) {
        this.nombre = nombre;
        this.origen = origen;
        this.destino = destino;
        this.precio = precio;
        this.numeroAsiento = numeroAsiento;
    }

    public String getNombre() { return nombre; }
    public String getOrigen() { return origen; }
    public String getDestino() { return destino; }
    public double getPrecio() { return precio; }
    public int getNumeroAsiento() { return numeroAsiento; }

    @Override
    public String toString() {
        return nombre + " | Origen: " + origen + " | Destino: " + destino +
               " | Precio: $" + precio + " | Asiento: " + numeroAsiento;
    }
}
