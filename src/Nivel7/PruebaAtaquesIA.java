package Nivel7;

import java.util.Scanner;

public class PruebaAtaquesIA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("¿Cuántos héroes deseas registrar? ");
        int cantidad = sc.nextInt();
        sc.nextLine();

        Heroe[] ejercito = new Heroe[cantidad];

        for (int i = 0; i < ejercito.length; i++) {
            ejercito[i] = new Heroe();
            System.out.print("Nombre del héroe " + (i + 1) + ": ");
            ejercito[i].nombre = sc.nextLine();
            System.out.print("Vida del héroe: ");
            ejercito[i].vida = sc.nextInt();
            sc.nextLine();
        }

        double sumaVida = 0;
        for (int i = 0; i < ejercito.length; i++) {
            sumaVida += ejercito[i].vida;
        }

        System.out.println("\n--- Resumen ---");
        System.out.println("Promedio de vida: " + (sumaVida / ejercito.length));
        sc.close();
    }
}
