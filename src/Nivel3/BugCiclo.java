package Nivel3;

public class BugCiclo {
    public static void main(String[] args) {
        int i = 1;
        int suma = 0;

        while (i <= 10) {
            suma += i;
            // Incrementar la variable de control para que el bucle progrese
            i++;
        }
        System.out.println("La suma: " + suma);
    }
}
