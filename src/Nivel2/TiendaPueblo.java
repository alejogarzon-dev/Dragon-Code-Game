package Nivel2;

import java.util.Scanner;

public class TiendaPueblo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== TIENDA DEL PUEBLO ===");

        System.out.print("Ingrese el oro del héroe: ");
        int oro = sc.nextInt();

        System.out.print("Ingrese la vida del héroe (máximo 150): ");
        int vida = sc.nextInt();

        int ataque = 20; // Ataque inicial

        System.out.println("\n===== MENÚ =====");
        System.out.println("1. Poción pequeña (20 oro)  +30 vida");
        System.out.println("2. Poción grande  (50 oro)  +80 vida");
        System.out.println("3. Elixir de fuerza (120 oro) +10 ataque");
        System.out.println("4. Salir");
        System.out.print("Seleccione una opción: ");

        int opcion = sc.nextInt();

        switch (opcion) {

            case 1:
                if (oro >= 20) {
                    oro = oro - 20;
                    vida = vida + 30;

                    if (vida > 150) {
                        vida = 150;
                        System.out.println("Vida al máximo");
                    }

                    System.out.println("Compraste una Poción pequeña.");
                } else {
                    System.out.println("No tienes suficiente oro.");
                    System.out.println("Te faltan " + (20 - oro) + " monedas.");
                }
                break;

            case 2:
                if (oro >= 50) {
                    oro = oro - 50;
                    vida = vida + 80;

                    if (vida > 150) {
                        vida = 150;
                        System.out.println("Vida al máximo");
                    }

                    System.out.println("Compraste una Poción grande.");
                } else {
                    System.out.println("No tienes suficiente oro.");
                    System.out.println("Te faltan " + (50 - oro) + " monedas.");
                }
                break;

            case 3:
                if (oro >= 120) {
                    oro = oro - 120;
                    ataque = ataque + 10;
                    System.out.println("Compraste un Elixir de fuerza.");
                } else {
                    System.out.println("No tienes suficiente oro.");
                    System.out.println("Te faltan " + (120 - oro) + " monedas.");
                }
                break;

            case 4:
                System.out.println("Has salido de la tienda.");
                break;

            default:
                System.out.println("Opción no válida.");
        }

        System.out.println("\n===== ESTADO FINAL =====");
        System.out.println("Oro: " + oro);
        System.out.println("Vida: " + vida);
        System.out.println("Ataque: " + ataque);

        sc.close();
    }
}