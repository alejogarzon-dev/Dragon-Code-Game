package Nivel5;

public class CazaBugs {
    public static void main(String[] args) {

        int[] temperaturas = {-5, -12, -3, -7};

        int maximo = temperaturas[0];
        int suma = 0;

        for (int i = 0; i < temperaturas.length; i++) {
            if (temperaturas[i] > maximo) {
                maximo = temperaturas[i];
            }
            suma += temperaturas[i];
        }

        double promedio = (double) suma / temperaturas.length;

        System.out.println("Máximo: " + maximo);
        System.out.println("Promedio: " + promedio);
    }
}
