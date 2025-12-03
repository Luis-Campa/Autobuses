package com.company.viajeautobus;

public class Asiento {
    private int numero;
    private boolean disponible;
    private Pasajero pasajero;

    public Asiento(int numero) {
        this.numero = numero;
        this.disponible = true;
        this.pasajero = null;
    }

    public boolean estaDisponible() { return disponible; }

    public void ocupar(Pasajero p) {
        this.pasajero = p;
        this.disponible = false;
    }

    public void liberar() {
        this.pasajero = null;
        this.disponible = true;
    }

    public int getNumero() { return numero; }
    public Pasajero getPasajero() { return pasajero; }
}
