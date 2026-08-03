package Nivel7;

import java.util.Scanner;

public class Escuadron {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("¿Cuántos héroes tendrá tu escuadrón? ");
        int cantidad = sc.nextInt();
        sc.nextLine();

        Heroe[] equipo = new Heroe[cantidad];

        for (int i = 0; i < equipo.length; i++) {

            equipo[i] = new Heroe();

            System.out.println();
            System.out.println("--- Héroe " + (i + 1) + " ---");

            System.out.print("Nombre: ");
            equipo[i].nombre = sc.nextLine();

            System.out.print("Vida: ");
            equipo[i].vida = sc.nextInt();

            System.out.print("Ataque: ");
            equipo[i].ataque = sc.nextInt();

            System.out.print("Oro: ");
            equipo[i].oro = sc.nextDouble();
            sc.nextLine();

            equipo[i].estaVivo = true;
        }

        System.out.println();
        System.out.println("========= ESCUADRÓN =========");
        for (int i = 0; i < equipo.length; i++) {
            System.out.println("[" + i + "] " + equipo[i].nombre + " | vida " + equipo[i].vida + " | ataque " + equipo[i].ataque + " | oro " + equipo[i].oro);
        }

        int sumaVida = 0;
        int posMasFuerte = 0;
        double oroTotal = 0;

        for (int i = 0; i < equipo.length; i++) {
            sumaVida += equipo[i].vida;
            oroTotal += equipo[i].oro;

            if (equipo[i].ataque > equipo[posMasFuerte].ataque) {
                posMasFuerte = i;
            }
        }
        double vidaPromedio = (double) sumaVida / equipo.length;

        System.out.println();
        System.out.println("Vida promedio : " + vidaPromedio);
        System.out.println("Oro del grupo : " + oroTotal);
        System.out.println("Más fuerte : " + equipo[posMasFuerte].nombre + " (ataque " + equipo[posMasFuerte].ataque + ")");

        System.out.print("Daño del ataque enemigo en área: ");
        int danioArea = sc.nextInt();

        int caidos = 0;

        for (int i = 0; i < equipo.length; i++) {
            equipo[i].vida -= danioArea;

            if (equipo[i].vida <= 0) {
                equipo[i].vida = 0;
                equipo[i].estaVivo = false;
                caidos++;
                System.out.println(equipo[i].nombre + " ha caído.");
            } else {
                System.out.println(equipo[i].nombre + " resiste con " + equipo[i].vida);
            }
        }
        System.out.println("Sobrevivientes: " + (equipo.length - caidos) + " de " + equipo.length);

        sc.close();
    }
}