package Nivel6;

import java.util.Scanner;

public class Aventura {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Personaje p1 = new Personaje();
        p1.nombre = "Cedric";
        p1.clase = "Guerrero";
        p1.nivel = 10;
        p1.vida = 100;
        p1.vidaMaxima = 100;
        p1.ataque = 25;
        p1.defensa = 15;
        p1.oro = 50.0;
        p1.estaVivo = true;

        Personaje p2 = new Personaje();
        p2.nombre = "Gandalf";
        p2.clase = "Mago";
        p2.nivel = 12;
        p2.vida = 80;
        p2.vidaMaxima = 80;
        p2.ataque = 35;
        p2.defensa = 8;
        p2.oro = 120.0;
        p2.estaVivo = true;

        Personaje p3 = new Personaje();
        System.out.println("=== CREA TU PERSONAJE ===");
        System.out.print("Nombre: ");
        p3.nombre = sc.nextLine();
        System.out.print("Clase: ");
        p3.clase = sc.nextLine();
        System.out.print("Nivel: ");
        p3.nivel = sc.nextInt();
        System.out.print("Vida actual: ");
        p3.vida = sc.nextInt();
        System.out.print("Vida máxima: ");
        p3.vidaMaxima = sc.nextInt();
        System.out.print("Ataque: ");
        p3.ataque = sc.nextInt();
        System.out.print("Defensa: ");
        p3.defensa = sc.nextInt();
        System.out.print("Oro: ");
        p3.oro = sc.nextDouble();
        p3.estaVivo = p3.vida > 0;

        System.out.println("=== FICHAS DE PERSONAJES ===");
        System.out.println("P1: " + p1.nombre + " (" + p1.clase + ") | Niv: " + p1.nivel + " | Vida: " + p1.vida + "/" + p1.vidaMaxima + " | Atq: " + p1.ataque + " | Def: " + p1.defensa + " | Oro: " + p1.oro);
        System.out.println("P2: " + p2.nombre + " (" + p2.clase + ") | Niv: " + p2.nivel + " | Vida: " + p2.vida + "/" + p2.vidaMaxima + " | Atq: " + p2.ataque + " | Def: " + p2.defensa + " | Oro: " + p2.oro);
        System.out.println("P3: " + p3.nombre + " (" + p3.clase + ") | Niv: " + p3.nivel + " | Vida: " + p3.vida + "/" + p3.vidaMaxima + " | Atq: " + p3.ataque + " | Def: " + p3.defensa + " | Oro: " + p3.oro);

        int poder1 = p1.ataque * 3 + p1.defensa * 2 + p1.nivel * 10;
        int poder2 = p2.ataque * 3 + p2.defensa * 2 + p2.nivel * 10;
        int poder3 = p3.ataque * 3 + p3.defensa * 2 + p3.nivel * 10;

        System.out.println("=== PODER DE CADA PERSONAJE ===");
        System.out.println(p1.nombre + " poder: " + poder1);
        System.out.println(p2.nombre + " poder: " + poder2);
        System.out.println(p3.nombre + " poder: " + poder3);

        if (poder1 >= poder2 && poder1 >= poder3) {
            System.out.println("El personaje con el poder más alto es: " + p1.nombre);
        } else if (poder2 >= poder1 && poder2 >= poder3) {
            System.out.println("El personaje con el poder más alto es: " + p2.nombre);
        } else {
            System.out.println("El personaje con el poder más alto es: " + p3.nombre);
        }

        System.out.println("=== SIMULACIÓN DE ATAQUE ===");
        int danioReal = p1.ataque - p3.defensa;
        if (danioReal < 0) {
            danioReal = 0;
        }

        p3.vida -= danioReal;
        if (p3.vida <= 0) {
            p3.vida = 0;
            p3.estaVivo = false;
        }

        System.out.println(p1.nombre + " ataca a " + p3.nombre + " causando " + danioReal + " de daño.");

        System.out.println("=== ESTADO TRAS EL ATAQUE ===");
        System.out.println("P1 Vida: " + p1.vida + " (Sin cambios)");
        System.out.println("P2 Vida: " + p2.vida + " (Sin cambios)");
        System.out.println("P3 Vida: " + p3.vida + " | ¿Está vivo?: " + p3.estaVivo);

        System.out.println("\n=== CURACIÓN DE " + p3.nombre.toUpperCase() + " ===");
        p3.vida += 30;
        if (p3.vida > p3.vidaMaxima) {
            p3.vida = p3.vidaMaxima;
        }
        if (p3.vida > 0) {
            p3.estaVivo = true;
        }

        System.out.println(p3.nombre + " ha sido curado. Vida actual: " + p3.vida + "/" + p3.vidaMaxima);

        sc.close();
    }
}