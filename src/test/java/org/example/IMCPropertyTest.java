package org.example;

import net.jqwik.api.*;
import static org.assertj.core.api.Assertions.assertThat;

class IMCPropertyTest {

    IMCService service = new IMCService();

    @Property
    void imcNuncaDeveSerNegativo(
            @ForAll("pesoValido") double peso,
            @ForAll("alturaValida") double altura) {

        double imc = service.calcularIMC(peso, altura);
        assertThat(imc).isGreaterThanOrEqualTo(0.0);
    }

    @Provide
    Arbitrary<Double> pesoValido() {
        return Arbitraries.doubles().between(0.001, 500.0);
    }

    @Provide
    Arbitrary<Double> alturaValida() {
        return Arbitraries.doubles().between(0.5, 3.5);
    }

    @Property
    void imcNaoDeveLancarParaEntradasValidas(
            @ForAll("pesosValidos") double peso,
            @ForAll("alturasValidas") double altura) {

        double imc = service.calcularIMC(peso, altura);
        assertThat(imc).isFinite();
    }

    @Provide
    Arbitrary<Double> pesosValidos() {
        return Arbitraries.doubles().between(0.1, 500.0);
    }

    @Provide
    Arbitrary<Double> alturasValidas() {
        return Arbitraries.doubles().between(0.5, 3.5);
    }

    @Example
    void exemploIMC() {
        double imc = service.calcularIMC(80, 1.80);
        assertThat(imc).isBetween(20.0, 27.0);
    }
}
