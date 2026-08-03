package Nivel6;

import java.util.Scanner;

public class Juego {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Heroe h1 = new Heroe();
        h1.nombre = "Aria la veloz";
        h1.clase = "Arquero";
        h1.vida = 110;
        h1.ataque = 25;
        h1.oro = 300.0;
        h1.estaVivo = true;

        Heroe h2 = new Heroe();

        System.out.print("Nombre de tu héroe: ");
        h2.nombre = sc.nextLine();

        System.out.print("clase: ");
        h2.clase = sc.nextLine();

        System.out.print("Vida: ");
        h2.vida = sc.nextInt();

        System.out.print("Ataque: ");
        h2.ataque = sc.nextInt();

        System.out.print("Oro: ");
        h2.oro = sc.nextDouble();

        h2.estaVivo = true;

        System.out.println();
        System.out.println("===== GREMIO =====");
        System.out.println(h1.nombre + " (" + h1.clase + ") - vida " + h1.vida + ", ataque " + h1.ataque);
        System.out.println(h2.nombre + " (" + h2.clase + ") - vida " + h2.vida + ", ataque " + h2.ataque);

        if (h1.ataque > h2.ataque) {
            System.out.println("El más fuerte es " + h1.nombre);
        } else if (h2.ataque > h1.ataque) {
            System.out.println("El más fuerte es " + h2.nombre);
        } else {
            System.out.println("Están empatados en ataque");
        }

        System.out.println();
        System.out.println(h2.nombre + " recibe un golpe de " + h1.ataque);
        h2.vida -= h1.ataque;

        if (h2.vida <= 0) {
            h2.vida = 0;
            h2.estaVivo = false;
            System.out.println(h2.nombre + " ha caído.");
        } else {
            System.out.println("Le quedan " + h2.vida + " de vida");
        }

        System.out.println("Vida de " + h1.nombre + ": " + h1.vida + " (intacta, es otro objeto)");

        sc.close();
    }
}