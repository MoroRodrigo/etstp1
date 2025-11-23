package org.example;

import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
import static org.assertj.core.api.Assertions.assertThat;

class IMCServiceMockitoTest {

    @Test
    void calculaIMCUtilizandoRepositorioMock() {

        MeasurementRepository repo = mock(MeasurementRepository.class);

        when(repo.getPesoByUserId("u1")).thenReturn(80.0);
        when(repo.getAlturaByUserId("u1")).thenReturn(1.80);

        IMCServiceWithRepo service = new IMCServiceWithRepo(repo);

        double imc = service.calcularParaUsuario("u1");

        assertThat(imc).isEqualTo(80.0 / (1.8 * 1.8));

        verify(repo, times(1)).getPesoByUserId("u1");
        verify(repo, times(1)).getAlturaByUserId("u1");
    }
}
