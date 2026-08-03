package Nivel1;

import java.util.Scanner;
public class CreacionHeroe {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== CÓDIGO DRAGÓN: creación de personaje ===");

        System.out.println("nombre de tu héroe: ");
        String nombre = sc.nextLine();

        System.out.print("Edad del héroe: ");
        int edad = sc.nextInt();

        System.out.print("Vida inicial: ");
        int vida = sc.nextInt();

        System.out.print("Oro inicial: ");
        double oro = sc.nextDouble();

        sc.nextLine();

        System.out.print("Reino del origen: ");
        String reino = sc.nextLine();

        int poder = vida + edad * 2;

        System.out.println();
        System.out.println("=======FICHA=========");
        System.out.println("Héroe : " + nombre);
        System.out.println("Reino : " + reino);
        System.out.println("Edad : " + edad);
        System.out.println("Vida : " + vida);
        System.out.println("Oro : " + oro);
        System.out.println("Poder : " + poder);
        System.out.println("====================");

        sc.close();
    }

}


