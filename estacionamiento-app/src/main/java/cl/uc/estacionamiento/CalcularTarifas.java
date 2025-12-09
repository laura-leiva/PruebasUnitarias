package cl.uc.estacionamiento;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.DayOfWeek;

public class CalcularTarifas {

    public static final int TARIFA_AUTO = 800;
    public static final int TARIFA_MOTO = 500;
    public static final int TARIFA_CAMIONETA = 1000;

    public static final int TOPE_DIARIO = 15000;

    public int calcularMonto(String tipo, LocalDateTime entrada, LocalDateTime salida) {

        long minutos = Duration.between(entrada, salida).toMinutes();

        if (minutos <= 0) {
            return 0;
        }

        long bloques = (long) Math.ceil(minutos / 30.0);

        int tarifa;
        switch (tipo) {
            case "AUTO":
                tarifa = TARIFA_AUTO;
                break;
            case "MOTO":
                tarifa = TARIFA_MOTO;
                break;
            case "CAMIONETA":
                tarifa = TARIFA_CAMIONETA;
                break;
            default:
                throw new IllegalArgumentException("Tipo no válido: " + tipo);
        }

        int monto = (int) (bloques * tarifa);

        if (monto > TOPE_DIARIO) {
            monto = TOPE_DIARIO;
        }

        DayOfWeek dia = entrada.getDayOfWeek();
        boolean finDeSemana = (dia == DayOfWeek.SATURDAY || dia == DayOfWeek.SUNDAY);

        if (finDeSemana) {
            monto = (int) Math.floor(monto * 0.9);
        }

        return monto;
    }
}
