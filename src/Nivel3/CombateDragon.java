package Nivel3;

import java.util.Scanner;

public class CombateDragon {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int vidaHeroe = 100;
        int vidaDragon = 120;
        int ataqueHeroe = 25;
        int ataqueDragon = 18;

        int turno = 1;
        int danioTotalHecho = 0;

        System.out.println("=== ¡COMIENZA EL COMBATE! ===");

        while (vidaHeroe > 0 && vidaDragon > 0) {

            System.out.println();
            System.out.println("--- TURNO " + turno + " ---");

            // El héroe ataca
            vidaDragon -= ataqueHeroe;
            danioTotalHecho += ataqueHeroe;
            System.out.println("Golpeas al dragón por " + ataqueHeroe + ". Le quedan " + vidaDragon);

            // Si el dragón sigue vivo, contraataca
            if (vidaDragon > 0) {
                vidaHeroe -= ataqueDragon;
                System.out.println("El dragón te quema por " + ataqueDragon + ". Te quedan " + vidaHeroe);
            }

            turno++;
        }

        System.out.println();
        System.out.println("=== FIN DEL COMBATE ===");

        if (vidaHeroe > 0) {
            System.out.println("¡VICTORIA! Vida restante: " + vidaHeroe);
        } else {
            System.out.println("DERROTA. El dragón te venció.");
        }

        System.out.println("Turnos jugados: " + (turno - 1));
        System.out.println("Daño total infligido: " + danioTotalHecho);

        sc.close();
    }
}