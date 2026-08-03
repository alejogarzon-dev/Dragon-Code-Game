package Nivel7;

import Nivel6.Personaje;
import java.util.Scanner;

public class MiembroGremio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("¿Cuántos miembros tiene el gremio? ");
        int cantidad = sc.nextInt();
        sc.nextLine();

        Personaje[] gremio = new Personaje[cantidad];

        for (int i = 0; i < gremio.length; i++) {
            gremio[i] = new Personaje();

            System.out.println("\n--- Registro Miembro " + (i + 1) + " ---");
            System.out.print("Nombre: ");
            gremio[i].nombre = sc.nextLine();

            System.out.print("Nivel: ");
            gremio[i].nivel = sc.nextInt();

            System.out.print("Vida: ");
            gremio[i].vida = sc.nextInt();

            System.out.print("Oro: ");
            gremio[i].oro = sc.nextDouble();
            sc.nextLine();
        }

        if (gremio.length == 0) {
            System.out.println("El gremio está vacío.");
            sc.close();
            return;
        }


        System.out.println("================ TABLA DEL GREMIO ================");
        for (int i = 0; i < gremio.length; i++) {
            System.out.println("[" + i + "] " + gremio[i].nombre
                    + " | Nivel: " + gremio[i].nivel
                    + " | Vida: " + gremio[i].vida
                    + " | Oro: " + gremio[i].oro);
        }


        double oroTotal = 0;
        double sumaNivel = 0;
        int posMasVida = 0;
        int posMenosVida = 0;

        for (int i = 0; i < gremio.length; i++) {
            oroTotal += gremio[i].oro;
            sumaNivel += gremio[i].nivel;


            if (gremio[i].vida > gremio[posMasVida].vida) {
                posMasVida = i;
            }
            if (gremio[i].vida < gremio[posMenosVida].vida) {
                posMenosVida = i;
            }
        }

        double oroPromedio = oroTotal / gremio.length;
        double nivelPromedio = sumaNivel / gremio.length;


        int sobrePromedioNivel = 0;
        for (int i = 0; i < gremio.length; i++) {
            if (gremio[i].nivel > nivelPromedio) {
                sobrePromedioNivel++;
            }
        }

        System.out.println("================ ESTADÍSTICAS ================");
        System.out.println("Oro total del gremio: " + oroTotal);
        System.out.println("Oro promedio por miembro: " + oroPromedio);
        System.out.println("Nivel promedio del gremio: " + nivelPromedio);
        System.out.println("Miembro con MÁS vida: " + gremio[posMasVida].nombre + " (" + gremio[posMasVida].vida + " HP)");
        System.out.println("Miembro con MENOS vida: " + gremio[posMenosVida].nombre + " (" + gremio[posMenosVida].vida + " HP)");
        System.out.println("Miembros por encima del nivel promedio: " + sobrePromedioNivel);

        System.out.println("================ BÚSQUEDA ================");
        System.out.print("Ingrese el nombre del miembro a buscar: ");
        String nombreBuscado = sc.nextLine();

        boolean encontrado = false;
        for (int i = 0; i < gremio.length; i++) {
            if (gremio[i].nombre.equalsIgnoreCase(nombreBuscado)) {
                System.out.println("¡Miembro encontrado!");
                System.out.println("Ficha completa: " + gremio[i].nombre
                        + " | Nivel " + gremio[i].nivel
                        + " | Vida " + gremio[i].vida
                        + " | Oro " + gremio[i].oro);
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("El personaje '" + nombreBuscado + "' no pertenece al gremio.");
        }

        System.out.println("================ EVENTO DE SUBSIDIO ================");
        int beneficiados = 0;
        for (int i = 0; i < gremio.length; i++) {
            if (gremio[i].nivel < 5) {
                gremio[i].oro += 50;
                beneficiados++;
            }
        }
        System.out.println("Se otorgó un subsidio de 50 de oro a " + beneficiados + " miembro(s) de nivel menor a 5.");

        sc.close();
    }
}
