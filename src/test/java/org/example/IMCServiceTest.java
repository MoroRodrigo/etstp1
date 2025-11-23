package org.example;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class IMCServiceTest {

    IMCService service = new IMCService();

    @Test
    void calculaIMCParaValoresValidos() {
        double imc = service.calcularIMC(70.0, 1.75);
        assertThat(imc).isCloseTo(22.8571, within(0.0001));
    }

    @Test
    void lancarSeAlturaZero() {
        assertThrows(IllegalArgumentException.class, () -> service.calcularIMC(70.0, 0.0));
    }

    @Test
    void lancarSePesoNegativo() {
        assertThrows(IllegalArgumentException.class, () -> service.calcularIMC(-5.0, 1.70));
    }

    // helper method for precision with assertj:
    private org.assertj.core.data.Offset<Double> within(double delta) {
        return org.assertj.core.data.Offset.offset(delta);
    }
}
