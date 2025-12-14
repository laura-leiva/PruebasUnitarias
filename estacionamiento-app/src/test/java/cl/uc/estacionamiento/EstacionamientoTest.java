package cl.uc.estacionamiento;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class EstacionamientoTest {

    private Estacionamiento estacionamiento;

    @BeforeEach
    void setUp() {
        estacionamiento = new Estacionamiento(new CalcularTarifas());
    }

    @Test
    void registrarEntradaCreaTicketAbierto() {
        Ticket ticket = estacionamiento.registrarEntrada(
                "ABCD12",
                TipoVehiculo.AUTO,
                LocalDateTime.now()
        );

        assertNotNull(ticket);
        assertTrue(ticket.estaAbierto());
    }

    @Test
    void registrarSalidaCierraTicket() {
        Ticket ticket = estacionamiento.registrarEntrada(
                "WXYZ34",
                TipoVehiculo.MOTO,
                LocalDateTime.now().minusMinutes(40)
        );

        Ticket cerrado = estacionamiento.registrarSalida(
                ticket.getIdTicket(),
                LocalDateTime.now()
        );

        assertTrue(cerrado.estaCerrado());
        assertTrue(cerrado.getMontoCobrado() > 0);
    }

    @Test
    void noPermiteCerrarTicketInexistente() {
        assertThrows(IllegalArgumentException.class, () ->
                estacionamiento.registrarSalida(999, LocalDateTime.now())
        );
    }

    @Test
    void totalRecaudadoDelDia() {
        LocalDateTime lunes = LocalDateTime.of(2025, 12, 15, 10, 0);
    
        Ticket t1 = estacionamiento.registrarEntrada(
                "AAAA11",
                TipoVehiculo.AUTO,
                lunes.minusMinutes(30)
        );
    
        estacionamiento.registrarSalida(
                t1.getIdTicket(),
                lunes
        );
    
        int total = estacionamiento.totalRecaudadoDelDia(lunes.toLocalDate());
    
        assertEquals(800, total);
    }    
}
