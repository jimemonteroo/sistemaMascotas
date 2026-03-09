import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<Mascota> mascotas = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    static int idMascota = 1;
    static int idUbicacion = 1;

    public static void main(String[] args) {

        int opcion;

        do {

            System.out.println("\n===== SISTEMA MASCOTAS =====");
            System.out.println("1. Registrar Mascota");
            System.out.println("2. Asociar Dispositivo");
            System.out.println("3. Registrar Ubicacion");
            System.out.println("4. Consultar Mascota");
            System.out.println("5. Salir");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {

                case 1:
                    registrarMascota();
                    break;

                case 2:
                    asociarDispositivo();
                    break;

                case 3:
                    registrarUbicacion();
                    break;

                case 4:
                    consultarMascota();
                    break;
            }

        } while (opcion != 5);
    }

    public static void registrarMascota() {

        System.out.println("Nombre:");
        String nombre = scanner.nextLine();

        System.out.println("Especie:");
        String especie = scanner.nextLine();

        System.out.println("Estado:");
        String estado = scanner.nextLine();

        Mascota mascota = new Mascota(idMascota++, nombre, especie, estado);
        mascotas.add(mascota);

        System.out.println("Mascota registrada.");
    }

    public static Mascota buscarMascota(int id) {

        for (Mascota m : mascotas) {
            if (m.getId() == id) {
                return m;
            }
        }

        return null;
    }

    public static void asociarDispositivo() {

        System.out.println("ID Mascota:");
        int id = scanner.nextInt();
        scanner.nextLine();

        Mascota mascota = buscarMascota(id);

        if (mascota == null) {
            System.out.println("Mascota no encontrada.");
            return;
        }

        System.out.println("Codigo dispositivo:");
        String codigo = scanner.nextLine();

        System.out.println("Estado dispositivo:");
        String estado = scanner.nextLine();

        Dispositivo dispositivo = new Dispositivo(codigo, estado, mascota);

        mascota.setDispositivo(dispositivo);

        System.out.println("Dispositivo asociado.");
    }

    public static void registrarUbicacion() {

        System.out.println("ID Mascota:");
        int id = scanner.nextInt();
        scanner.nextLine();

        Mascota mascota = buscarMascota(id);

        if (mascota == null || mascota.getDispositivo() == null) {
            System.out.println("Mascota o dispositivo no encontrado.");
            return;
        }

        System.out.println("Ubicacion:");
        String ubicacion = scanner.nextLine();

        RegistroUbicacion registro = new RegistroUbicacion(idUbicacion++, ubicacion);

        mascota.getDispositivo().agregarUbicacion(registro);

        System.out.println("Ubicacion registrada.");
    }

    public static void consultarMascota() {

        System.out.println("ID Mascota:");
        int id = scanner.nextInt();

        Mascota mascota = buscarMascota(id);

        if (mascota == null) {
            System.out.println("Mascota no encontrada.");
            return;
        }

        System.out.println(mascota);

        if (mascota.getDispositivo() != null) {

            System.out.println("\nDISPOSITIVO:");
            System.out.println(mascota.getDispositivo());

            System.out.println("\nUBICACIONES:");

            for (RegistroUbicacion r : mascota.getDispositivo().getUbicaciones()) {
                System.out.println(r);
                System.out.println();
            }
        }
    }
}