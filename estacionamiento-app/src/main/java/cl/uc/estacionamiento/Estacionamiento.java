package cl.uc.estacionamiento;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Estacionamiento {

    private int capacidad;
    private List<Ticket> tickets;

    public Estacionamiento(int capacidad) {
        this.capacidad = capacidad;
        this.tickets = new ArrayList<>();
    }

    public Ticket IngresarAuto(Auto auto) {
        if (tickets.size() >= capacidad) {
            return null;
        }

        Ticket ticket = new Ticket(auto);
        tickets.add(ticket);
        return ticket;
    }

    public boolean RetirarAuto(String patente) {
        return tickets.removeIf(t -> t.getAuto().getPatente().equals(patente));
    }

    public int ContarAutos() {
        return tickets.size();
    }

    public Ticket buscarTicket(String patente) {
        return tickets.stream()
                .filter(t -> t.getAuto().getPatente().equals(patente))
                .findFirst()
                .orElse(null);
    }
    private Map<TipoVehiculo, Integer> tarifas = new HashMap<>();

    public Estacionamiento() {
        tarifas.put(TipoVehiculo.AUTO, 800);
        tarifas.put(TipoVehiculo.MOTO, 500);
        tarifas.put(TipoVehiculo.CAMIONETA, 1000);
    }

}
