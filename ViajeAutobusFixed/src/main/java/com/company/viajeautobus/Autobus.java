package com.company.viajeautobus;

import java.util.ArrayList;
import java.util.List;

public class Autobus {
    private Asiento[] asientos;
    private Ruta ruta;
    private List<Pasajero> pasajerosTotales;
    private double totalGanancias;

    public Autobus() {
        asientos = new Asiento[20];
        for (int i = 0; i < 20; i++) asientos[i] = new Asiento(i+1);
        ruta = new Ruta();
        pasajerosTotales = new ArrayList<>();
        totalGanancias = 0;
    }

    public Ruta getRuta() { return ruta; }

    public Asiento[] getAsientos() { return asientos; }

    public boolean venderBoleto(String nombre, String destino, int numeroAsiento) {
        int origenIdx = ruta.getIndiceActual();
        String origen = ruta.getTerminalActual();
        String[] terminals = ruta.getTerminales();
        int destinoIdx = -1;
        for (int i = 0; i < terminals.length; i++) {
            if (terminals[i].equalsIgnoreCase(destino)) { destinoIdx = i; break; }
        }
        if (destinoIdx == -1 || destinoIdx <= origenIdx) {
            System.out.println("Destino inválido o anterior al origen.");
            return false;
        }
        double precio = ruta.calcularPrecio(origenIdx, destinoIdx);
        Asiento a = asientos[numeroAsiento-1];
        if (!a.estaDisponible()) {
            System.out.println("Asiento no disponible");
            return false;
        }
        Pasajero p = new Pasajero(nombre, origen, destino, precio, numeroAsiento);
        a.ocupar(p);
        pasajerosTotales.add(p);
        totalGanancias += precio;
        System.out.println("Boleto vendido: " + p);
        return true;
    }

    // avanzar terminal, liberar asientos y retornar cuántos bajaron
    public int avanzarTerminal() {
        if (ruta.esUltima()) {
            System.out.println("El autobús ya está en la última terminal (" + ruta.getTerminalActual() + ")");
            return 0;
        }
        ruta.avanzar();
        String actual = ruta.getTerminalActual();
        int bajaron = 0;
        for (Asiento a : asientos) {
            if (!a.estaDisponible()) {
                Pasajero p = a.getPasajero();
                if (p.getDestino().equalsIgnoreCase(actual)) {
                    a.liberar();
                    bajaron++;
                }
            }
        }
        System.out.println("Se bajaron " + bajaron + " pasajeros en " + actual + ".");
        return bajaron;
    }

    public void mostrarReporteFinal() {
        System.out.println("\n--- REPORTE FINAL DEL VIAJE ---");
        System.out.println("Origen actual: " + ruta.getTerminalActual());
        for (Pasajero p : pasajerosTotales) {
            System.out.println(p);
        }
        System.out.println("Total ganancias: $" + totalGanancias);
    }

    public double getTotalGanancias() { return totalGanancias; }
}
