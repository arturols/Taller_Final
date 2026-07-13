import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;

        do {
            Menu.mostrarMenu();
            opcion = Menu.leerOpcion(scanner);

            switch (opcion) {
                case 1:
                    Operaciones.agendar(scanner);
                    break;
                case 2:
                    Operaciones.listar();
                    break;
                case 3:
                    Operaciones.cancelar(scanner);
                    break;
                case 4:
                    Operaciones.reporte();
                    break;
                case 5:
                    System.out.println("Adios!");
                    break;
                default:
                    System.out.println("Opcion invalida, escriba un numero del 1 al 5");
            }
        } while (opcion != 5);
    }
}
