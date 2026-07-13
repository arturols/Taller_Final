import java.util.Scanner;

public class Menu {

    public static void mostrarMenu() {
        System.out.println("");
        System.out.println("--- MARTA PELUQUERIA ---");
        System.out.println("1. Agendar una reserva");
        System.out.println("2. Listar reservas del dia");
        System.out.println("3. Cancelar una reserva");
        System.out.println("4. Ver el reporte del dia");
        System.out.println("5. Salir");
    }

    public static int leerOpcion(Scanner scanner) {
        System.out.print("Ingrese una opcion: ");
        int opcion = scanner.nextInt();
        return opcion;
    }
}
