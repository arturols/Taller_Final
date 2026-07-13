public class Validador {

    // la hora tiene que estar entre 8 y 17
    public static boolean horaValida(int hora) {
        if (hora >= 8 && hora <= 17) {
            return true;
        } else {
            return false;
        }
    }

    // el nombre no puede estar vacio
    public static boolean nombreValido(String nombre) {
        if (nombre.equals("")) {
            return false;
        } else {
            return true;
        }
    }

    // el servicio tiene que ser 1, 2 o 3
    public static boolean servicioValido(int servicio) {
        if (servicio == 1 || servicio == 2 || servicio == 3) {
            return true;
        } else {
            return false;
        }
    }
}
