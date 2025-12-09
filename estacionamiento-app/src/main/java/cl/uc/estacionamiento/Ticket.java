package cl.uc.estacionamiento;

import java.time.Duration;
import java.time.LocalDateTime;

public class Ticket {

    private Auto auto;
    private LocalDateTime entrada;
    private LocalDateTime salida;

    public Ticket(Auto auto) {
        this.auto = auto;
        this.entrada = LocalDateTime.now();
    }

    public Auto getAuto() {
        return auto;
    }

    public LocalDateTime getEntrada() {
        return entrada;
    }

    public LocalDateTime getSalida() {
        return salida;
    }

    public void cerrar() {
        this.salida = LocalDateTime.now();
    }

    public long getMinutosEstacionado() {
        if (salida == null) {
            return 0;
        }
        return Duration.between(entrada, salida).toMinutes();
    }

    public long calcularCosto(int tarifa) {
        if (salida == null) return 0;
    
        long cantTiempo = (long) Math.ceil(getMinutosEstacionado() / 30.0);
        return cantTiempo * tarifa;
    }   
}
