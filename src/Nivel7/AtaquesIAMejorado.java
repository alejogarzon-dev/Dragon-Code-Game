package Nivel7;

import java.util.Scanner;

public class AtaquesIAMejorado {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cantidad = 0;

        while (cantidad <= 0) {
            System.out.print("¿Cuántos héroes deseas registrar? (Mínimo 1): ");
            if (sc.hasNextInt()) {
                cantidad = sc.nextInt();
                if (cantidad <= 0) {
                    System.out.println("❌ Debe ser un número mayor a 0.");
                }
            } else {
                System.out.println("❌ Entrada inválida. Ingresa un número entero.");
                sc.next();
            }
        }
        sc.nextLine();

        Heroe[] ejercito = new Heroe[cantidad];

        for (int i = 0; i < ejercito.length; i++) {
            ejercito[i] = new Heroe();
            System.out.print("Nombre del héroe " + (i + 1) + ": ");
            ejercito[i].nombre = sc.nextLine();

            int vidaValida = -1;
            while (vidaValida < 0) {
                System.out.print("Vida del héroe (mayor o igual a 0): ");
                if (sc.hasNextInt()) {
                    vidaValida = sc.nextInt();
                    if (vidaValida < 0) {
                        System.out.println("❌ La vida no puede ser negativa.");
                    }
                } else {
                    System.out.println("❌ Entrada inválida. Ingresa un número.");
                    sc.next();
                }
            }
            sc.nextLine();
            ejercito[i].vida = vidaValida;
        }

        double sumaVida = 0;
        for (int i = 0; i < ejercito.length; i++) {
            sumaVida += ejercito[i].vida;
        }

        System.out.println("--- Resumen Seguro ---");
        System.out.println("Promedio de vida: " + (sumaVida / ejercito.length));

        sc.close();
    }
}