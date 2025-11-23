package org.example;

public class IMCService {

    /**
     * Calcula IMC dado peso (kg) e altura (m).
     * Lança IllegalArgumentException para entradas inválidas.
     */
    public double calcularIMC(double pesoKg, double alturaM) {
        if (Double.isNaN(pesoKg) || Double.isNaN(alturaM)) {
            throw new IllegalArgumentException("Peso ou altura inválidos (NaN).");
        }
        if (pesoKg <= 0) {
            throw new IllegalArgumentException("Peso deve ser maior que zero.");
        }
        if (alturaM <= 0) {
            throw new IllegalArgumentException("Altura deve ser maior que zero.");
        }
        // Proteção contra overflow não necessária em double para estes valores,
        // mas limite realista pode ser checado (ex.: peso <= 500, altura <= 3.5)
        return pesoKg / (alturaM * alturaM);
    }
}
