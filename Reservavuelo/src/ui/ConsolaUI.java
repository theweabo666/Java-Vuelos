package ui;

import model.Reserva;
import service.ReservaService;
import java.util.Scanner;

public class ConsolaUI {

    private ReservaService service = new ReservaService();
    private Scanner input = new Scanner(System.in);

    public void iniciar() {
        int opcion;

        do {
            mostrarMenu();
            System.out.print("Seleccione una opción: ");

            while (!input.hasNextInt()) {
                System.out.println("Error: Debe ingresar un número.");
                input.nextLine();
            }

            opcion = input.nextInt();
            input.nextLine();

            switch (opcion) {
                case 1 -> mostrarReservas();
                case 2 -> crearReserva();
                case 3 -> editarReserva();
                case 4 -> eliminarReserva();
                case 5 -> System.out.println("¡Hasta luego!");
                default -> System.out.println("Opción inválida.");
            }

        } while (opcion != 5);
    }

    private void mostrarMenu() {
        System.out.println("\n=== SISTEMA DE RESERVA DE VUELOS ===");
        System.out.println("1. Ver reservas");
        System.out.println("2. Crear una nueva reserva");
        System.out.println("3. Editar reserva");
        System.out.println("4. Eliminar reserva");
        System.out.println("5. Salir");
    }

    private void mostrarReservas() {
        if (service.getReservas().isEmpty()) {
            System.out.println("No hay reservas registradas.");
            return;
        }

        int i = 1;
        for (Reserva r : service.getReservas()) {
            System.out.println("\n>>> Reserva #" + (i++) + " <<<");
            System.out.println(r);
        }
    }

    private void crearReserva() {
        System.out.println("\n--- CREAR RESERVA ---");

        System.out.print("Nombre del pasajero: ");
        String nombre = input.nextLine();

        System.out.print("Ciudad de origen: ");
        String origen = input.nextLine();

        System.out.print("Ciudad de destino: ");
        String destino = input.nextLine();

        System.out.print("Fecha del vuelo: ");
        String fecha = input.nextLine();

        System.out.print("Asiento: ");
        String asiento = input.nextLine();

        int cantidad = 0;
        while (cantidad < 1) {
            System.out.print("Cantidad de pasajeros: ");
            while (!input.hasNextInt()) {
                System.out.println("Debe ingresar un número válido.");
                input.nextLine();
            }
            cantidad = input.nextInt();
            input.nextLine();
        }

        double precio;

        switch (destino.toLowerCase()) {
            case "medellin", "medellín" -> precio = 100000;
            case "bogota", "bogotá" -> precio = 85000;
            case "barranquilla" -> precio = 65000;
            default -> precio = 200000;
        }

        Reserva nueva = new Reserva(nombre, origen, destino, fecha, asiento, cantidad, precio);

        nueva.aplicarRecargoFinDeSemana();
        nueva.aplicarDescuentoTemporada();
        nueva.recalcularCosto();

        service.agregarReserva(nueva);

        System.out.println("Reserva creada.");
        System.out.println("Total final: $" + nueva.getCostoTotal());
    }

    private void editarReserva() {
        mostrarReservas();

        if (service.getReservas().isEmpty()) return;

        System.out.print("Número de reserva a editar: ");
        int index = input.nextInt() - 1;
        input.nextLine();

        Reserva r = service.obtenerReserva(index);

        if (r == null) {
            System.out.println("Reserva no encontrada.");
            return;
        }

        System.out.print("Nuevo nombre (" + r.getNombrePasajero() + "): ");
        String nombre = input.nextLine();
        if (!nombre.isBlank()) r.setNombrePasajero(nombre);

        System.out.print("Nueva cantidad (" + r.getCantidadPasajeros() + "): ");
        String cantStr = input.nextLine();
        if (!cantStr.isBlank()) {
            try {
                r.setCantidadPasajeros(Integer.parseInt(cantStr));
            } catch (NumberFormatException e) {
                System.out.println("Cantidad inválida, se mantiene la anterior.");
            }
        }

        r.recalcularCosto();

        System.out.println("Reserva editada.");
    }

    private void eliminarReserva() {
        mostrarReservas();
        if (service.getReservas().isEmpty()) return;

        System.out.print("Número de reserva a eliminar: ");
        int index = input.nextInt() - 1;
        input.nextLine();

        if (service.eliminarReserva(index)) {
            System.out.println("Reserva eliminada.");
        } else {
            System.out.println("Índice inválido.");
        }
    }
}
