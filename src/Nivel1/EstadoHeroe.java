package Nivel1;

import java.util.Scanner;

public class EstadoHeroe {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la vida del héroe: ");
        int vida = sc.nextInt();

        if (vida > 80) {
            System.out.println("Estado: EXCELENTE");
        } else if (vida > 50) {
            System.out.println("Estado: HERIDO");
        } else if (vida > 0) {
            System.out.println("Estado: CRÍTICO");
        } else {
            System.out.println("Estado: DERROTADO");
        }

        sc.close();
    }
}