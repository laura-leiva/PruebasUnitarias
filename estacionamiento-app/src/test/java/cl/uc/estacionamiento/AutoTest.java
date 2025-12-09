package cl.uc.estacionamiento;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AutoTest {

    @Test
    public void testCrearAuto() {
        Auto auto = new Auto("ABC123");
        assertEquals("ABC123", auto.getPatente());
    }
}
