package cl.uc.estacionamiento;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Ticket {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    
    private int idTicket;
    private Vehiculo vehiculo;
    private LocalDateTime fechaHoraEntrada;
    private LocalDateTime fechaHoraSalida;
    private EstadoTicket estado;
    private int montoCobrado;

    public Ticket(int idTicket, Vehiculo vehiculo, LocalDateTime fechaHoraEntrada) {
        if (vehiculo == null) {
            throw new IllegalArgumentException("El vehículo no puede ser nulo");
        }
        if (fechaHoraEntrada == null) {
            throw new IllegalArgumentException("La fecha de entrada no puede ser nula");
        }
        
        this.idTicket = idTicket;
        this.vehiculo = vehiculo;
        this.fechaHoraEntrada = fechaHoraEntrada;
        this.estado = EstadoTicket.ABIERTO;
        this.montoCobrado = 0;
    }

    public int getIdTicket() {
        return idTicket;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public String getPatente() {
        return vehiculo.getPatente();
    }

    public TipoVehiculo getTipoVehiculo() {
        return vehiculo.getTipo();
    }

    public LocalDateTime getFechaHoraEntrada() {
        return fechaHoraEntrada;
    }

    public LocalDateTime getFechaHoraSalida() {
        return fechaHoraSalida;
    }

    public EstadoTicket getEstado() {
        return estado;
    }

    public int getMontoCobrado() {
        return montoCobrado;
    }

    public void cerrar(LocalDateTime fechaHoraSalida, int montoCobrado) {
        if (this.estado == EstadoTicket.CERRADO) {
            throw new IllegalStateException("El ticket ya está cerrado");
        }
        if (fechaHoraSalida == null) {
            throw new IllegalArgumentException("La fecha de salida no puede ser nula");
        }
        if (fechaHoraSalida.isBefore(fechaHoraEntrada)) {
            throw new IllegalArgumentException("La fecha de salida no puede ser anterior a la fecha de entrada");
        }
        if (montoCobrado < 0) {
            throw new IllegalArgumentException("El monto cobrado no puede ser negativo");
        }
        
        this.fechaHoraSalida = fechaHoraSalida;
        this.montoCobrado = montoCobrado;
        this.estado = EstadoTicket.CERRADO;
    }

    public long getMinutosEstacionado() {
        if (fechaHoraSalida == null) {
            return 0;
        }
        return Duration.between(fechaHoraEntrada, fechaHoraSalida).toMinutes();
    }

    public boolean estaAbierto() {
        return estado == EstadoTicket.ABIERTO;
    }

    public boolean estaCerrado() {
        return estado == EstadoTicket.CERRADO;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("Ticket #").append(idTicket)
        .append(" | Patente: ").append(vehiculo.getPatente())
        .append(" | Tipo: ").append(vehiculo.getTipo())
        .append(" | Estado: ").append(estado)
        .append(" | Entrada: ").append(fechaHoraEntrada.format(FORMATTER));

        if (estaCerrado()) {
            sb.append(" | Salida: ").append(fechaHoraSalida.format(FORMATTER))
            .append(" | Tiempo: ").append(getMinutosEstacionado()).append(" min")
            .append(" | Monto: $").append(montoCobrado);
        }
        return sb.toString();
    }

}