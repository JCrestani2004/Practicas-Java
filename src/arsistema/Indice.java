package arsistema;

import arsistema.utilidades.Util;

public class Indice {
    public static void main(String[] args) {
        //Definir variables
        double peso = 0;
        double altura = 0;
        double imc = 0;

        Util.encabezado("calculadora indice de masa corporar", 50);
        peso = Util.leerNumeroDecimal("Ingresa tu peso (kg)");
        altura = Util.leerNumeroDecimal("Ingresa tu altura (mts)");

        imc = calcularIMC(peso, altura);

        Util.linea(50);
        var msj = "El indice de masa corporar es";
        System.out.printf("%s %.2f (%s) %n", msj, imc, statusIMC(imc).toUpperCase());
        Util.linea(50);
    }

    public static double calcularIMC(double peso, double altura) {
        return peso / Math.pow(altura, 2);
    }

    public static String statusIMC(double imc) {
        if (imc < 18.5) {
            return "bajo peso";
        } else if (imc >= 18.5 && imc < 24.99) {
            return "peso normal";
        } else if (imc >= 24.99 && imc < 29.99) {
            return "sobrepeso";
        } else {
            return "obesidad";
        }
    }
}
