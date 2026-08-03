package Nivel4;

import java.util.Scanner;

public class MisionSalas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] oro = new int[7];
        int oroTotal = 0;
        int salasVacias = 0;

        // 1. Pida el oro encontrado en cada una de las 7 salas
        System.out.println("=== EXPLORACIÓN DE LA MAZMORRA ===");
        for (int i = 0; i < oro.length; i++) {
            System.out.print("Ingrese el oro encontrado en la Sala " + (i + 1) + ": ");
            oro[i] = sc.nextInt();
        }

        // 2. Muestre la bitácora completa
        System.out.println("\n=== BITÁCORA DE EXPLORACIÓN ===");
        for (int i = 0; i < oro.length; i++) {
            System.out.println("Sala " + (i + 1) + ": " + oro[i] + " de oro");
        }

        // 3. Calcule el oro total y 5. cuente las salas vacías
        for (int i = 0; i < oro.length; i++) {
            oroTotal += oro[i];

            if (oro[i] == 0) {
                salasVacias++;
            }
        }

        System.out.println("\n=== RESUMEN ===");
        System.out.println("Oro total encontrado: " + oroTotal);
        System.out.println("Salas vacías: " + salasVacias);

        // 4. Pregunte por el número de una sala (1 a 7) y valide la entrada
        System.out.print("\n¿De qué sala quieres consultar el oro (1 a 7)? ");
        int salaConsulta = sc.nextInt();

        if (salaConsulta >= 1 && salaConsulta <= 7) {
            // Conversión de número de sala a índice del arreglo (sala - 1)
            int indice = salaConsulta - 1;
            System.out.println("En la Sala " + salaConsulta + " había " + oro[indice] + " de oro.");
        } else {
            System.out.println("Número de sala inválido. Debe ser entre 1 y 7.");
        }

        // BONUS CREATIVO: Gráfico de barras en texto (# por cada 10 de oro)
        System.out.println("\n=== GRÁFICO DE BARRAS DE ORO ===");
        for (int i = 0; i < oro.length; i++) {
            System.out.print("Sala " + (i + 1) + " | ");

            // Dibuja un '#' por cada 10 unidades de oro
            int numHashtags = oro[i] / 10;
            for (int j = 0; j < numHashtags; j++) {
                System.out.print("#");
            }

            System.out.println(); // Salto de línea para la siguiente sala
        }

        sc.close();
    }
}