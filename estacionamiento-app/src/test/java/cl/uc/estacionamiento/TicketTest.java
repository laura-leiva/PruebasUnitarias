package cl.uc.estacionamiento;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TicketTest {
    @Test
    public void testTicketGuardaAuto() {
        Auto a = new Auto("AAA111");
        Ticket t = new Ticket(a);

        assertEquals(a, t.getAuto());
    }

    @Test
    public void testTicketGeneraHoraEntrada() {
        Auto a = new Auto("AABB11");
        Ticket t = new Ticket(a);

        assertNotNull(t.getEntrada());
    }
}
