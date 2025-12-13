package cl.uc.estacionamiento;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        CalcularTarifas calculadora = new CalcularTarifas();
        Estacionamiento estacionamiento = new Estacionamiento(calculadora);

        int opcion;

        do {
            System.out.println("\nMENÚ PRINCIPAL");
            System.out.println("1. Registrar entrada de vehículo");
            System.out.println("2. Registrar salida de vehículo");
            System.out.println("3. Listar tickets abiertos");
            System.out.println("4. Listar tickets cerrados");
            System.out.println("5. Mostrar detalle de un ticket");
            System.out.println("6. Mostrar total recaudado del día");
            System.out.println("7. Salir");
            System.out.print("Opción: ");

            try {
                opcion = scanner.nextInt();
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("Debes ingresar un número");
                scanner.nextLine();
                opcion = -1;
                continue;
            }

            switch (opcion) {

                case 1 -> {
                    System.out.print("Patente (AAAA99): ");
                    String patente = scanner.nextLine().toUpperCase();
                    if (!patenteValida(patente)) {
                        System.out.println("Patente inválida. Formato esperado: AAAA99");
                        break;
                    }

                    System.out.println("Tipo de vehículo:");
                    System.out.println("1. Auto");
                    System.out.println("2. Moto");
                    System.out.println("3. Camioneta");
                    System.out.print("Opción: ");

                    int tipoOp;
                    try {
                        tipoOp = scanner.nextInt();
                        scanner.nextLine();
                    } catch (Exception e) {
                        System.out.println("Ingresar un número (1, 2 o 3)");
                        scanner.nextLine();
                        break;
                    }
                    TipoVehiculo tipo = switch (tipoOp) {
                        case 1 -> TipoVehiculo.AUTO;
                        case 2 -> TipoVehiculo.MOTO;
                        case 3 -> TipoVehiculo.CAMIONETA;
                        default -> {
                            System.out.println("Tipo inválido, se asigna AUTO por defecto");
                            yield TipoVehiculo.AUTO;
                        }
                    };

                    Ticket ticket = estacionamiento.registrarEntrada(
                            patente,
                            tipo,
                            LocalDateTime.now()
                    );
                    System.out.println("Ticket creado con ID: " + ticket.getIdTicket());
                }

                case 2 -> {
                    System.out.print("ID del ticket: ");
                    int id;
                    try {
                        id = scanner.nextInt();
                        scanner.nextLine();
                    } catch (Exception e) {
                        System.out.println("ID inválido");
                        scanner.nextLine();
                        break;
                    }

                    try {
                        Ticket ticket = estacionamiento.registrarSalida(
                                id,
                                LocalDateTime.now()
                        );
                        System.out.println("Ticket cerrado");
                        System.out.println("Monto a pagar: " + ticket.getMontoCobrado());
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }

                case 3 -> {
                    var abiertos = estacionamiento.listarAbiertos();
                    if (abiertos.isEmpty()) {
                        System.out.println("No hay tickets abiertos.");
                    } else {
                        abiertos.forEach(System.out::println);
                    }
                }

                case 4 -> {
                    var cerrados = estacionamiento.listarCerrados();
                
                    if (cerrados.isEmpty()) {
                        System.out.println("No hay tickets cerrados.");
                    } else {
                        cerrados.forEach(System.out::println);
                    }
                }
                
                case 5 -> {
                    System.out.print("ID del ticket: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    estacionamiento.buscarPorId(id)
                            .ifPresentOrElse(
                                    System.out::println,
                                    () -> System.out.println("Ticket no encontrado")
                            );
                }

                case 6 -> {
                    int total = estacionamiento.totalRecaudadoDelDia(LocalDate.now());
                    System.out.println("Total recaudado hoy: " + total);
                }

                case 7 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida");
            }

        } while (opcion != 7);

        scanner.close();
    }
    private static boolean patenteValida(String patente) {
        return patente != null && patente.matches("^[A-Z]{4}[0-9]{2}$");
    }
}
