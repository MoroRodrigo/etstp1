package org.example;

import java.util.Scanner;

public class CalculoIMC {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        IMCService service = new IMCService();
        System.out.println("=== Cálculo de IMC ===");

        try {
            System.out.print("Peso (kg): ");
            String pesoStr = sc.nextLine().trim().replace(',', '.');
            System.out.print("Altura (m): ");
            String alturaStr = sc.nextLine().trim().replace(',', '.');

            double peso = Double.parseDouble(pesoStr);
            double altura = Double.parseDouble(alturaStr);

            double imc = service.calcularIMC(peso, altura);
            System.out.printf("IMC = %.2f%n", imc);
            System.out.println(classificarIMC(imc));
        } catch (NumberFormatException e) {
            System.err.println("Entrada inválida: insira números válidos para peso e altura.");
        } catch (IllegalArgumentException e) {
            System.err.println("Erro: " + e.getMessage());
        } finally {
            sc.close();
        }
    }

    private static String classificarIMC(double imc) {
        if (imc < 18.5) return "Abaixo do peso";
        if (imc < 25.0) return "Peso normal";
        if (imc < 30.0) return "Sobrepeso";
        return "Obesidade";
    }
}
