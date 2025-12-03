package com.company.viajeautobus;

public class Ruta {
    private String[] terminales = {"Navojoa","Obregón","Empalme","Guaymas","Hermosillo",
                                  "Santa Ana","Magdalena","Imuris","Nogales"};
    private int indiceActual = 0;

    // precios por tramo entre terminal i -> i+1
    private double[] tramoPrecios = {120,90,70,250,200,90,70,100};

    public String getTerminalActual() {
        return terminales[indiceActual];
    }

    public int getIndiceActual() {
        return indiceActual;
    }

    public String[] getTerminales() {
        return terminales;
    }

    public boolean esUltima() {
        return indiceActual == terminales.length - 1;
    }

    public void avanzar() {
        if (!esUltima()) indiceActual++;
    }

    // calcula precio desde origenIndex hasta destinoIndex (destinoIndex > origenIndex)
    public double calcularPrecio(int origenIndex, int destinoIndex) {
        if (origenIndex < 0 || destinoIndex <= origenIndex || destinoIndex >= terminales.length) return 0;
        double suma = 0;
        for (int i = origenIndex; i < destinoIndex; i++) {
            suma += tramoPrecios[i];
        }
        return suma;
    }
}
