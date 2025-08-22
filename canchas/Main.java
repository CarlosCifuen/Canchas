import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        SistemaReservas sistema = new SistemaReservas(
                10, 200, 200, 100   // maxCanchas, maxSolicitudes, maxReservas, maxEspera
        );
        ReservaController controller = new ReservaController(sistema);

        // canchas iniciales (4 mínimas)
        sistema.agregarcancha(new Cancha(1, "futbol", 22, 200, 200));
        sistema.agregarcancha(new Cancha(2, "baloncesto", 10, 150, 200));
        sistema.agregarcancha(new Cancha(3, "tenis", 4, 120, 200));
        sistema.agregarcancha(new Cancha(4, "futbol", 22, 220, 200));

        int opc;
        do {
            System.out.println("\n=== sistema de reservas ===");
            System.out.println("1) nueva solicitud");
            System.out.println("2) cancelar reserva");
            System.out.println("3) listar reservas por cancha");
            System.out.println("4) listar todas las reservas");
            System.out.println("0) salir");
            System.out.print("opcion: ");
            opc = leerEntero(in);

            switch (opc) {
                case 1 -> crearSolicitud(in, controller);
                case 2 -> cancelar(in, controller);
                case 3 -> listarPorCancha(in, sistema);
                case 4 -> listarTodas(sistema);
                case 0 -> System.out.println("adios!");
                default -> System.out.println("opcion invalida");
            }
        } while (opc != 0);

        in.close();
    }

    private static void crearSolicitud(Scanner in, ReservaController controller) {
        System.out.println("\n-- nueva solicitud --");
        System.out.print("id evento: ");
        int id = leerEntero(in);
        System.out.print("responsable: ");
        String responsable = in.nextLine();
        System.out.print("nombre del evento: ");
        String nombre = in.nextLine();
        System.out.print("tipo de evento (opcional, p.ej. futbol/tenis): ");
        String tipoE = in.nextLine();
        System.out.print("fecha (ej. 2025-08-21): ");
        String fecha = in.nextLine();
        System.out.print("hora inicio (entero 6..22): ");
        int hi = leerEntero(in);
        System.out.print("hora fin (entero > inicio): ");
        int hf = leerEntero(in);
        System.out.print("participantes: ");
        int part = leerEntero(in);

        Evento e = new Evento(id, responsable, nombre, tipoE, fecha, hi, hf, part);

        System.out.print("numero de cancha preferida (0 si ninguna): ");
        int preferida = leerEntero(in);
        System.out.print("fecha de la solicitud (texto): ");
        String fs = in.nextLine();
        System.out.print("deposito pagado? (s/n): ");
        boolean pagado = in.nextLine().trim().equalsIgnoreCase("s");

        Solicitud s = new Solicitud(generarIdSolicitud(), e, preferida, fs, pagado, "PENDIENTE");

        boolean asignada = controller.recibirsolicitud(s, tipoE);
        if (asignada) {
            System.out.println("✓ solicitud asignada");
        } else {
            if ("EN_ESPERA".equals(s.getestado())) {
                System.out.println("↺ no hay disponibilidad; solicitud en espera");
            } else if ("RECHAZADA".equals(s.getestado())) {
                System.out.println("✗ solicitud rechazada por reglas");
            } else {
                System.out.println("✗ no se pudo procesar la solicitud");
            }
        }
    }

    private static void cancelar(Scanner in, ReservaController controller) {
        System.out.print("\n-- cancelar -- id de la reserva: ");
        int id = leerEntero(in);
        boolean ok = controller.cancelarreserva(id);
        System.out.println(ok ? "✓ reserva cancelada" : "✗ no se encontró o ya estaba cancelada");
    }

    private static void listarPorCancha(Scanner in, SistemaReservas sistema) {
        System.out.print("\n-- listar por cancha -- numero: ");
        int num = leerEntero(in);
        Reserva[] arr = sistema.listarreservasporcancha(num);
        if (arr.length == 0) {
            System.out.println("(sin reservas)");
            return;
        }
        for (Reserva r : arr) {
            imprimirReserva(r);
        }
    }

    private static void listarTodas(SistemaReservas sistema) {
        System.out.println("\n-- todas las reservas --");
        Reserva[] arr = sistema.getreservas();
        if (arr.length == 0) {
            System.out.println("(sin reservas)");
            return;
        }
        for (Reserva r : arr) {
            imprimirReserva(r);
        }
    }

    // utilidades de impresión (solo aquí)
    private static void imprimirReserva(Reserva r) {
        Evento e = r.getevento();
        System.out.println(
            "reserva #" + r.getid() +
            " | cancha " + r.getcancha().getnumero() +
            " | " + e.getfecha() + " " + e.gethorainicio() + "-" + e.gethorafin() +
            " | evento: " + e.getnombre() +
            " | estado: " + r.getestado() +
            " | costo: " + r.getcostototal()
        );
    }

    private static int leerEntero(Scanner in) {
        while (true) {
            String line = in.nextLine();
            try { return Integer.parseInt(line.trim()); }
            catch (Exception ex) { System.out.print("ingresa un entero: "); }
        }
    }

    private static int contadorSolicitud = 1;
    private static int generarIdSolicitud() { return contadorSolicitud++; }
}
