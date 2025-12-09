package cl.uc.estacionamiento;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EstacionamientoTicketTest {

    @Test
    public void testTicketAlIngresar() {
        Estacionamiento e = new Estacionamiento(2);
        Auto a = new Auto("AABB11", TipoVehiculo.AUTO);

        Ticket t = e.IngresarAuto(a);

        assertNotNull(t);
        assertEquals("AABB11", t.getAuto().getPatente());
        assertEquals(1, e.ContarAutos());
    }

    @Test
    public void testNoIngresaSiCompleto() {
        Estacionamiento e = new Estacionamiento(1);
        Auto a1 = new Auto("AABB11", TipoVehiculo.AUTO);
        Auto a2 = new Auto("BBXX22", TipoVehiculo.AUTO);

        e.IngresarAuto(a1);
        Ticket t2 = e.IngresarAuto(a2);

        assertNull(t2);
        assertEquals(1, e.ContarAutos());
    }

    @Test
    public void testRetirarAutoConTicket() {
        Estacionamiento e = new Estacionamiento(2);
        Auto a = new Auto("AABB11", TipoVehiculo.AUTO);

        e.IngresarAuto(a);
        boolean retirado = e.RetirarAuto("AABB11");

        assertTrue(retirado);
        assertEquals(0, e.ContarAutos());
    }

    @Test
    public void testBuscarTicket() {
        Estacionamiento e = new Estacionamiento(2);
        Auto a = new Auto("AABB11", TipoVehiculo.AUTO);

        Ticket t = e.IngresarAuto(a);
        Ticket encontrado = e.buscarTicket("AABB11");

        assertEquals(t, encontrado);
    }
}
