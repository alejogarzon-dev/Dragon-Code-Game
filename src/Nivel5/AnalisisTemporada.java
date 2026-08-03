package Nivel5;

import java.util.Scanner;

public class AnalisisTemporada {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] oro = new int[12];

        for (int i = 0; i < oro.length; i++) {
            System.out.print("Ingrese el oro del mes " + (i + 1) + ": ");
            oro[i] = sc.nextInt();
        }

        int total = 0;

        int mayor = oro[0];
        int menor = oro[0];

        int posMayor = 0;
        int posMenor = 0;

        for (int i = 0; i < oro.length; i++) {
            total += oro[i];
            if (oro[i] > mayor) {
                mayor = oro[i];
                posMayor = i;
            }

            if (oro[i] < menor) {
                menor = oro[i];
                posMenor = i;
            }

        }

        double promedio = (double) total / oro.length;

        int sobrePromedio = 0;
        for (int i = 0; i < oro.length; i++) {
            if (oro[i] > promedio) {
                sobrePromedio++;
            }

        }

        System.out.print("¿Qué cantidad de oro deseas buscar? ");
        int buscado = sc.nextInt();

        int posicion = -1;
        for (int i = 0; i < oro.length; i++) {
            if (oro[i] == buscado) {
                posicion = i;
                break;
            }

        }

        int diferencia = mayor - menor;

        System.out.println("====== ANÁLISIS DE LA TEMPORADA ======");
        System.out.println("Total anual: " + total);
        System.out.println("Promedio mensual: " + promedio);
        System.out.println("Mejor mes: " + (posMayor + 1) + " con " + mayor + " de oro.");
        System.out.println("Peor mes: " + (posMenor + 1) + " con " + menor + " de oro.");
        System.out.println("Meses por encima del promedio: " + sobrePromedio);

        if (posicion != -1) {
            System.out.println("La cantidad " + buscado +
                    " apareció en el mes " + (posicion + 1));
        } else {
            System.out.println("Esa cantidad nunca apareció.");
        }

        System.out.println("Diferencia entre el mejor y el peor mes: " + diferencia);

        sc.close();
    }
}