package cl.uc.estacionamiento;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;

public class CalcularTarifasTest {

    @Test
    public void test30MinAuto() {
        LocalDateTime entrada = LocalDateTime.of(2025, 1, 10, 10, 0);
        LocalDateTime salida = LocalDateTime.of(2025, 1, 10, 10, 30);

        int monto = new CalcularTarifas().calcularMonto("AUTO", entrada, salida);

        assertEquals(800, monto);
    }

    @Test
    public void test31MinAutoSonDosBloques() {
        LocalDateTime entrada = LocalDateTime.of(2025, 1, 10, 10, 0);
        LocalDateTime salida = LocalDateTime.of(2025, 1, 10, 10, 31);

        int monto = new CalcularTarifas().calcularMonto("AUTO", entrada, salida);
        assertEquals(1600, monto);
    }

    @Test
    public void testFinDeSemana() {
        LocalDateTime entrada = LocalDateTime.of(2025, 1, 11, 10, 0);
        LocalDateTime salida = LocalDateTime.of(2025, 1, 11, 10, 30);

        int monto = new CalcularTarifas().calcularMonto("AUTO", entrada, salida);
        assertEquals(720, monto);
    }

    @Test
    public void testTopeDiario() {
        LocalDateTime entrada = LocalDateTime.of(2025, 1, 10, 10, 0);
        LocalDateTime salida = LocalDateTime.of(2025, 1, 10, 20, 0);

        int monto = new CalcularTarifas().calcularMonto("CAMIONETA", entrada, salida);
        assertEquals(15000, monto);
    }
}
