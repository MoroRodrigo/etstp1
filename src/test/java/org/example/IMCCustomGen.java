package org.example;

import net.jqwik.api.*;

public class IMCCustomGen {

    @Provide
    public Arbitrary<Double> alturasExtremas() {
        return Arbitraries.of(0.1, 0.5, 3.0, 3.5); // extremos/incomuns
    }

    @Provide
    public Arbitrary<Double> pesosExtremos() {
        return Arbitraries.of(1.0, 20.0, 150.0, 400.0, 500.0);
    }
}
