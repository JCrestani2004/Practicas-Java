package arsistema;

import arsistema.utilidades.Alumno;
import arsistema.utilidades.Util;

public class Registro {
    public static void main(String[] args) {
        Alumno alumno = new Alumno(
                "24.156.788",
                "veronica",
                "rodriguez",
                23,
                1.69,
                1245.66,
                true,
                3);

        verDatos(alumno);
    }

    private static void verDatos(Alumno alumno) {
        Util.encabezado("Mostrar datos del alumno", 46);
        System.out.println("Cédula: " + alumno.getCedula());
        var nombreCompleto = alumno.getNombre().toUpperCase() + " " + alumno.getApellido().toUpperCase();
        System.out.println("Nombre completo: " + nombreCompleto);
        System.out.printf("Edad: %d años %n",alumno.getEdad());
        System.out.printf("Altura: %.2f metros %n",alumno.getAltura());
        System.out.printf("Costo de la matricula: %.2f$ %n",alumno.getMatricula());
        System.out.println("Sexo: " + obtenerSexo(alumno.isSexo()));
        System.out.println("El turno del alumno es: " + obtenerTurno(alumno.getTurno()));
        Util.linea(46);
    }

    private static String obtenerSexo(boolean sexo) {
        if (sexo) {
            return "femenino";
        } else {
            return "masculino";
        }
    }

    private static String obtenerTurno(int turno) {
        String valor = switch (turno) {
            case 1 -> "Mañana";
            case 2 -> "Tarde";
            case 3 -> "Noche";
            default -> "No tiene turno";
        };
        return valor;
    }
}
