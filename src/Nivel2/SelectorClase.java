package Nivel2;

import java.util.Scanner;

public class SelectorClase {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== ELIGE TU CLASE ===");
        System.out.println("1. Guerrero   2. Mago   3. Arquero");
        System.out.print("Opción: ");
        int opcion = sc.nextInt();

        int vida = 0;
        int ataque = 0;
        String nombreClase = "";

        switch (opcion) {
            case 1:
                nombreClase = "Guerrero";
                vida = 150;
                ataque = 15;
                break;

            case 2:
                nombreClase = "Mago";
                vida = 80;
                ataque = 35;
                break;

            case 3:
                nombreClase = "Arquero";
                vida = 110;
                ataque = 25;
                break;

            default:
                nombreClase = "Aldeano";
                vida = 50;
                ataque = 5;
        }

        System.out.println("Eres un " + nombreClase +
                " (vida = " + vida + ", ataque = " + ataque + ")");

        // Ahora, el golpe crítico
        System.out.print("Tira el dado (1 a 20): ");
        int dado = sc.nextInt();

        int danio;

        if (dado == 20) {
            danio = ataque * 3;
            System.out.println("¡CRÍTICO PERFECTO! Daño x3");
        } else if (dado >= 15) {
            danio = ataque * 2;
            System.out.println("¡Golpe crítico! Daño x2");
        } else if (dado >= 5) {
            danio = ataque;
            System.out.println("Golpe normal");
        } else {
            danio = 0;
            System.out.println("¡Fallaste el ataque!");
        }

        System.out.println("Daño infligido: " + danio);

        sc.close();
    }
}