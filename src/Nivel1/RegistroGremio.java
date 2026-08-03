package Nivel1;

import java.util.Scanner;

public class RegistroGremio {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Registro del aventurero
        System.out.print("Nombre completo: ");
        String nombre = sc.nextLine();

        System.out.print("Edad: ");
        int edad = sc.nextInt();

        System.out.print("Vida base: ");
        int vida = sc.nextInt();

        System.out.print("Ataque base: ");
        int ataque = sc.nextInt();

        System.out.print("Defensa base: ");
        int defensa = sc.nextInt();

        System.out.print("Oro inicial: ");
        double oro = sc.nextDouble();

        sc.nextLine(); // Limpiar el buffer

        System.out.print("Clase del personaje (Guerrero, Mago o Arquero): ");
        String clase = sc.nextLine();

        // Cálculos
        int poderCombate = ataque * 3 + defensa * 2;
        int nivelEstimado = vida / 10;
        double oroRestante = oro - 50;

        // Crear barra de vida
        int barras = vida / 10;
        String barraVida = "";

        for (int i = 0; i < barras; i++) {
            barraVida += "|";
        }

        // Ficha del aventurero
        System.out.println();
        System.out.println("**********************************************");
        System.out.println("*          FICHA DEL AVENTURERO              *");
        System.out.println("**********************************************");
        System.out.println("* Nombre: " + nombre);
        System.out.println("* Clase: " + clase);
        System.out.println("* Edad: " + edad);
        System.out.println("* Vida: [" + barraVida + "] " + vida);
        System.out.println("* Ataque: " + ataque);
        System.out.println("* Defensa: " + defensa);
        System.out.println("* Oro inicial: " + oro);
        System.out.println("*--------------------------------------------*");
        System.out.println("* Poder de combate: " + poderCombate);
        System.out.println("* Nivel estimado: " + nivelEstimado);
        System.out.println("* Oro tras inscripción: " + oroRestante);
        System.out.println("**********************************************");

        sc.close();
    }
}