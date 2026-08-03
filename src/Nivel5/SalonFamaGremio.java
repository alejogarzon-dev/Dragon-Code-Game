package Nivel5;

import java.util.Scanner;

public class SalonFamaGremio {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] nombres = {"Aria", "Kael", "Nyx", "Doran", "Selene"};
        int[] puntajes = new int[5];

        for (int i = 0; i < nombres.length; i++) {
            System.out.print("Puntaje de " + nombres[i] + ": ");
            puntajes[i] = sc.nextInt();
        }

        int suma = 0;
        for (int i = 0; i < puntajes.length; i++) {
            suma += puntajes[i];
        }
        double promedio = (double) suma / puntajes.length;

        int maximo = puntajes[0];
        int minimo = puntajes[0];
        int posMax = 0;
        int posMin = 0;

        for (int i = 1; i < puntajes.length; i++) {
            if (puntajes[i] > maximo) {
                maximo = puntajes[i];
                posMax = i;
            }
            if (puntajes[i] < minimo) {
                minimo = puntajes[i];
                posMin = i;
            }
        }

        int sobrePromedio = 0;
        for (int i = 0; i < puntajes.length; i++) {
            if (puntajes[i] > promedio) {
                sobrePromedio++;
            }
        }

        System.out.println();
        System.out.println("===== SALÓN DE LA FAMA =====");
        System.out.println("Promedio del gremio : " + promedio);
        System.out.println("Campeón : " + nombres[posMax] + " con " + maximo);
        System.out.println("Ultimo : " + nombres[posMin] + " con " + minimo);
        System.out.println("Sobre el promedio: " + sobrePromedio + " miembros");

        sc.nextLine();
        System.out.print("⸘A quién buscas?");
        String buscado = sc.nextLine();

        int posicion = -1;
        for (int i = 0; i < nombres.length; i++) {
            if (nombres[i].equalsIgnoreCase(buscado)) {
                posicion = i;
                break;
            }
        }
        if (posicion != -1) {
            System.out.println(nombres[posicion] + " está en el puesto " + (posicion + 1) + " con " + puntajes[posicion] + " puntos ");
        } else {
            System.out.println("Ese héroe no pertenece al gremio");
        }

        sc.close();
    }
}
