import java.util.Scanner;

public class Operaciones {

    static final int CUPO_MAXIMO = 10;

    // arreglos paralelos, el indice une los datos de una misma reserva
    static String[] clientes = new String[CUPO_MAXIMO];
    static int[] horas = new int[CUPO_MAXIMO];
    static int[] servicios = new int[CUPO_MAXIMO];
    static int contador = 0;

    public static void agendar(Scanner scanner) {
        // 1. revisar si hay cupo
        if (contador == CUPO_MAXIMO) {
            System.out.println("La agenda esta llena");
            return;
        }

        // 2. pedir el nombre
        scanner.nextLine(); // limpiar el enter que quedo pendiente
        System.out.print("Nombre del cliente: ");
        String nombre = scanner.nextLine();
        if (!Validador.nombreValido(nombre)) {
            System.out.println("El nombre no puede estar vacio");
            return;
        }

        // 3. pedir la hora
        System.out.print("Hora (de 8 a 17): ");
        int hora = scanner.nextInt();
        if (!Validador.horaValida(hora)) {
            System.out.println("Hora invalida, debe ser entre 8 y 17");
            return;
        }

        // 4. revisar si la hora ya esta ocupada
        if (horaOcupada(hora)) {
            System.out.println("Esa hora ya esta ocupada");
            return;
        }

        // 5. pedir el servicio
        System.out.println("1. Corte de cabello - $25000");
        System.out.println("2. Tinte - $60000");
        System.out.println("3. Manicure - $30000");
        System.out.print("Servicio: ");
        int servicio = scanner.nextInt();
        if (!Validador.servicioValido(servicio)) {
            System.out.println("Servicio invalido, debe ser 1, 2 o 3");
            return;
        }

        // 6. guardar la reserva y aumentar el contador
        clientes[contador] = nombre;
        horas[contador] = hora;
        servicios[contador] = servicio;
        contador++;

        System.out.println("Reserva agendada!");
    }

    public static void listar() {
        if (contador == 0) {
            System.out.println("Aun no hay reservas");
            return;
        }

        System.out.println("--- RESERVAS DEL DIA ---");
        for (int i = 0; i < contador; i++) {
            System.out.println((i + 1) + ". " + clientes[i] + " - " + horas[i] + ":00 - " + nombreServicio(servicios[i]));
        }
    }

    public static void cancelar(Scanner scanner) {
        if (contador == 0) {
            System.out.println("No hay reservas para cancelar");
            return;
        }

        listar();
        System.out.print("Numero de la reserva a cancelar: ");
        int numero = scanner.nextInt();

        if (numero < 1 || numero > contador) {
            System.out.println("Ese numero no existe");
            return;
        }

        // correr los elementos un lugar para atras para tapar el hueco
        for (int i = numero - 1; i < contador - 1; i++) {
            clientes[i] = clientes[i + 1];
            horas[i] = horas[i + 1];
            servicios[i] = servicios[i + 1];
        }
        contador--;

        System.out.println("Reserva cancelada");
    }

    public static void reporte() {
        int total = 0;
        for (int i = 0; i < contador; i++) {
            total = total + precioServicio(servicios[i]);
        }

        System.out.println("--- REPORTE DEL DIA ---");
        System.out.println("Total de citas: " + contador);
        System.out.println("Dinero facturado: $" + total);
    }

    // busca si la hora ya esta en alguna reserva
    public static boolean horaOcupada(int hora) {
        for (int i = 0; i < contador; i++) {
            if (horas[i] == hora) {
                return true;
            }
        }
        return false;
    }

    // pasa el codigo del servicio a su nombre
    public static String nombreServicio(int codigo) {
        if (codigo == 1) {
            return "Corte de cabello";
        } else if (codigo == 2) {
            return "Tinte";
        } else {
            return "Manicure";
        }
    }

    // devuelve el precio de cada servicio
    public static int precioServicio(int codigo) {
        if (codigo == 1) {
            return 25000;
        } else if (codigo == 2) {
            return 60000;
        } else {
            return 30000;
        }
    }
}
