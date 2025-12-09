package cl.uc.estacionamiento;

public class Prueba {
    public static void main(String[] args) {

        System.out.println("Auto existe? " + Auto.class);
        System.out.println("Ticket existe? " + Ticket.class);
        System.out.println("Enum existe? " + TipoVehiculo.class);

        // También probemos crear objetos
        Auto a = new Auto("ABC123", TipoVehiculo.AUTO);
        Ticket t = new Ticket(a);

        System.out.println("Todo se creó bien:");
        System.out.println("Patente: " + a.getPatente());
        System.out.println("Tipo: " + a.getTipo());
        System.out.println("Entrada: " + t.getEntrada());
    }
}
