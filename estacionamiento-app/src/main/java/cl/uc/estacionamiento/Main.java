package cl.uc.estacionamiento;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("MENÚ PRINCIPAL");
            System.out.println("1. Registrar entrada de vehículo");
            System.out.println("2. Registrar salida de vehículo");
            System.out.println("3. Listar tickets abiertos");
            System.out.println("4. Listar tickets cerrados");
            System.out.println("5. Mostrar detalle de un ticket");
            System.out.println("6. Mostrar total recaudado del día");
            System.out.println("7. Salir");
            System.out.print("Elige una opción: ");

            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Registrando auto...");
                    break;
                case 2:
                    System.out.println("Calculando cobro");
                    break;
                case 3:
                    System.out.println("Tickets abiertos");
                    break;
                case 4:
                    System.out.println("Tickets cerrados");
                    break;
                case 5:
                    System.out.println("Detalle de ticket");
                    break;
                case 6:
                    System.out.println("Total recaudado del día");
                    break;
                case 7:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción inválida. Intenta de nuevo.");
            }

            System.out.println(); 
        } 
        while (opcion != 7);
        scanner.close();
    }
}
