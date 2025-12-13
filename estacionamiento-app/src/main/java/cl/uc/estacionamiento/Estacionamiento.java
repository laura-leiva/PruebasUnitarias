package cl.uc.estacionamiento;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Estacionamiento {

    private final List<Ticket> tickets;
    private int contadorIdTicket;

    public Estacionamiento(CalcularTarifas calculadora) {
        this.tickets = new ArrayList<>();
        this.contadorIdTicket = 1;
    }

    public Ticket registrarEntrada(String patente, TipoVehiculo tipo, LocalDateTime fechaHoraEntrada) {
        Vehiculo vehiculo = new Vehiculo(patente, tipo);
        Ticket ticket = new Ticket(contadorIdTicket++, vehiculo, fechaHoraEntrada);
        tickets.add(ticket);
        return ticket;
    }

    public Ticket registrarSalida(int idTicket, LocalDateTime fechaHoraSalida) {
        Ticket ticket = buscarPorId(idTicket)
            .orElseThrow(() -> new IllegalArgumentException("Ticket con ID " + idTicket + " no existe"));

        if (ticket.estaCerrado()) {
            throw new IllegalStateException("El ticket con ID " + idTicket + " ya está cerrado");
        }

        int monto = CalcularTarifas.calcularMonto(
            ticket.getTipoVehiculo(),
            ticket.getFechaHoraEntrada(),
            fechaHoraSalida
        );

        ticket.cerrar(fechaHoraSalida, monto);

        return ticket;
    }

    public List<Ticket> listarAbiertos() {
        return tickets.stream()
            .filter(Ticket::estaAbierto)
            .collect(Collectors.toList());
    }

    public List<Ticket> listarCerrados() {
        return tickets.stream()
            .filter(Ticket::estaCerrado)
            .collect(Collectors.toList());
    }

    public Optional<Ticket> buscarPorId(int idTicket) {
        return tickets.stream()
            .filter(t -> t.getIdTicket() == idTicket)
            .findFirst();
    }

    public int totalRecaudadoDelDia(LocalDate fecha) {
        return tickets.stream()
            .filter(t -> t.estaCerrado())
            .filter(t -> t.getFechaHoraEntrada().toLocalDate().equals(fecha))
            .mapToInt(Ticket::getMontoCobrado)
            .sum();
    }

    public List<Ticket> getTickets() {
        return new ArrayList<>(tickets);
    }

    public int contarTicketsAbiertos() {
        return (int) tickets.stream()
            .filter(Ticket::estaAbierto)
            .count();
    }

    public int contarTicketsCerrados() {
        return (int) tickets.stream()
            .filter(Ticket::estaCerrado)
            .count();
    }

    public void limpiar() {
        tickets.clear();
        contadorIdTicket = 1;
    }
}