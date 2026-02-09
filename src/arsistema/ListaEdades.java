package arsistema;

import java.util.ArrayList;
import java.util.List;

import arsistema.utilidades.Util;

public class ListaEdades {
    public static void main(String[] args) {
        // Crear una lista de edades
        List<Integer> edades = new ArrayList<>(
            List.of(21, 17, 19, 21, 15, 14, 23, 23, 17, 15, 16, 28, 27, 17, 30)
        );

        Util.linea(50);
        System.out.println("Cantidad de edades es: " + edades.size());
        Util.linea(50);
        System.out.println("La tercera edad es: " + edades.get(2));
        Util.linea(50);
        System.out.println("La quinta edad es: " + edades.get(4));
        Util.linea(50);
        System.out.println("La ultima edad es: " + edades.getLast());
        Util.linea(50);
        edades.add(13);
        edades.addAll(List.of(21, 16, 14, 33));
        System.out.println(edades);
        Util.linea(50);
        var porcion = edades.subList(2, 6);
        System.out.println(porcion);
        
        Util.encabezado("Ver lista de edades (for i)", 50);
        for (int i = 0; i < edades.size(); i++) {
            System.out.printf("La edad %d es: %d años %n", i, edades.get(i));
        }
        Util.encabezado("Ver lista de edades (forEach)", 50);
        for (Integer edad : edades) {
            System.out.printf("La edad es: %d años %n", edad);
        }
        Util.encabezado("Ver lista de edades (streams)", 50);
        edades.stream().forEach((edad) -> System.out.println("La edad es: " + edad));
    }
}
