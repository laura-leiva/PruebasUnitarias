package cl.uc.estacionamiento;

import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDateTime;

public class CalcularTarifas {

    public static final int TARIFA_AUTO = 800;
    public static final int TARIFA_MOTO = 500;
    public static final int TARIFA_CAMIONETA = 1000;

    public static final int TOPE_DIARIO = 15000;

    public static int calcularMonto(
            TipoVehiculo tipo,
            LocalDateTime entrada,
            LocalDateTime salida
    ) {
        if (tipo == null) {
            throw new IllegalArgumentException("Tipo de vehículo no puede ser null");
        }

        long minutos = Duration.between(entrada, salida).toMinutes();

        if (minutos <= 0) {
            return 0;
        }

        long bloques = (long) Math.ceil(minutos / 30.0);

        int tarifaPorBloque;
        switch (tipo) {
            case AUTO:
                tarifaPorBloque = TARIFA_AUTO;
                break;
            case MOTO:
                tarifaPorBloque = TARIFA_MOTO;
                break;
            case CAMIONETA:
                tarifaPorBloque = TARIFA_CAMIONETA;
                break;
            default:
                throw new IllegalArgumentException("Tipo de vehículo no válido");
        }

        int monto = (int) (bloques * tarifaPorBloque);

        if (monto > TOPE_DIARIO) {
            monto = TOPE_DIARIO;
        }

        DayOfWeek dia = entrada.getDayOfWeek();
        boolean finDeSemana =
                dia == DayOfWeek.SATURDAY || dia == DayOfWeek.SUNDAY;

        if (finDeSemana) {
            monto = (int) Math.floor(monto * 0.9);
        }

        return monto;
    }
}
