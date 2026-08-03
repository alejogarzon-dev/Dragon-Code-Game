package Nivel4;

import java.util.Scanner;

public class Inventario {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] pociones = new int[5];
        String[] nombres = {"Poción menor", "Poción media", "Poción mayor", "Elixir", "Antídoto"};

        // 1. LLENAR el array pidiendo datos
        System.out.println("=== CARGA DE INVENTARIO ===");
        for (int i = 0; i < pociones.length; i++) {
            System.out.print("¿Cuántas unidades de " + nombres[i] + "? ");
            pociones[i] = sc.nextInt();
        }

        // 2. RECORRER para mostrar
        System.out.println();
        System.out.println("=== TU MOCHILA ===");
        for (int i = 0; i < pociones.length; i++) {
            System.out.println("[" + i + "] " + nombres[i] + " x" + pociones[i]);
        }

        // 3. RECORRER para calcular
        int totalObjetos = 0;
        for (int i = 0; i < pociones.length; i++) {
            totalObjetos += pociones[i];
        }

        System.out.println();
        System.out.println("Tipos distintos : " + pociones.length);
        System.out.println("Objetos totales : " + totalObjetos);

        // 4. Modificar una posición concreta
        System.out.print("¿Qué posición quieres vaciar (0 a 4)? ");
        int pos = sc.nextInt();

        if (pos >= 0 && pos < pociones.length) {
            pociones[pos] = 0;
            System.out.println(nombres[pos] + " descartada.");
        } else {
            System.out.println("Esa posición no existe en la mochila.");
        }

        sc.close();
    }
}