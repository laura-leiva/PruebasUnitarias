package cl.uc.estacionamiento;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;

class CalcularTarifasTest {
    @Test
    void calculaUnBloqueAutoDiaHabil() {
        LocalDateTime entrada = LocalDateTime.of(2025, 1, 6, 10, 0);
        LocalDateTime salida  = entrada.plusMinutes(30);

        int monto = CalcularTarifas.calcularMonto(
                TipoVehiculo.AUTO, entrada, salida);

        assertEquals(800, monto);
    }

    @Test
    void redondeaHaciaArribaBloques() {
        LocalDateTime entrada = LocalDateTime.of(2025, 1, 6, 10, 0);
        LocalDateTime salida  = entrada.plusMinutes(31);

        int monto = CalcularTarifas.calcularMonto(
                TipoVehiculo.MOTO, entrada, salida);

        assertEquals(1000, monto);
    }

    @Test
    void aplicaTopeDiarioDiaHabil() {
        LocalDateTime entrada = LocalDateTime.of(2025, 1, 6, 0, 0);
        LocalDateTime salida  = entrada.plusHours(24);

        int monto = CalcularTarifas.calcularMonto(
                TipoVehiculo.CAMIONETA, entrada, salida);

        assertEquals(15000, monto);
    }

    @Test
    void aplicaDescuentoFinDeSemana() {
        LocalDateTime entrada = LocalDateTime.of(2025, 1, 5, 10, 0);
        LocalDateTime salida  = entrada.plusMinutes(30);

        int monto = CalcularTarifas.calcularMonto(
                TipoVehiculo.AUTO, entrada, salida);

        assertEquals(720, monto);
    }

    @Test
    void aplicaTopeYDescuentoFinDeSemana() {
        LocalDateTime entrada = LocalDateTime.of(2025, 1, 5, 0, 0);
        LocalDateTime salida  = entrada.plusHours(24);

        int monto = CalcularTarifas.calcularMonto(
                TipoVehiculo.CAMIONETA, entrada, salida);
        assertEquals(13500, monto);
    }

    @Test
    void duracionCeroRetornaCero() {
        LocalDateTime ahora = LocalDateTime.of(2025, 1, 6, 10, 0);

        int monto = CalcularTarifas.calcularMonto(
                TipoVehiculo.AUTO, ahora, ahora);

        assertEquals(0, monto);
    }

    @Test
    void duracionNegativaRetornaCero() {
        LocalDateTime salida = LocalDateTime.of(2025, 1, 6, 9, 0);
        LocalDateTime entrada = salida.plusMinutes(10);

        int monto = CalcularTarifas.calcularMonto(
                TipoVehiculo.AUTO, entrada, salida);

        assertEquals(0, monto);
    }

    @Test
    void tipoVehiculoNuloLanzaExcepcion() {
        LocalDateTime entrada = LocalDateTime.of(2025, 1, 6, 10, 0);
        LocalDateTime salida  = entrada.plusMinutes(30);

        assertThrows(IllegalArgumentException.class, () ->
                CalcularTarifas.calcularMonto(null, entrada, salida)
        );
    }
}
