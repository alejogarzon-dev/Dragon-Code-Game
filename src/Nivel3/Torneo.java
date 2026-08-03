package Nivel3;

import java.util.Scanner;

public class Torneo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Pista 1: Las inicializaciones van antes del 'do'
        int vida = 100;
        int oro = 0;
        int peleasGanadas = 0;
        int opcion = 0;

        // 2. Bucle principal con 'do-while'
        do {
            // Mostrar menú
            System.out.println("\n--- MENÚ DEL TORNEO ---");
            System.out.println("1. Pelear   2. Descansar   3. Ver estado   4. Retirarse");
            System.out.print("Selecciona una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    // 3. Pelear: Aumenta el contador de peleas
                    peleasGanadas++;

                    // BONUS CREATIVO: Cada 3 peleas ganadas aparece un jefe (%)
                    if (peleasGanadas % 3 == 0) {
                        vida -= 40;
                        oro += 150;
                        System.out.println("\n¡¡APARECIÓ UN JEFE!! Perdiste 40 de vida y ganaste 150 de oro.");
                    } else {
                        // Pelea normal
                        vida -= 15;
                        oro += 40;
                        System.out.println("\n¡Pelea ganada! Perdiste 15 de vida y ganaste 40 de oro.");
                    }
                    break;

                case 2:
                    // 4. Descansar: Verifica si hay suficiente oro (al menos 10)
                    if (oro >= 10) {
                        oro -= 10;
                        vida += 20;

                        // Control de tope de vida (máximo 100)
                        if (vida > 100) {
                            vida = 100;
                        }
                        System.out.println("\nDescansaste. Recuperaste vida (Tope: 100) y gastaste 10 de oro.");
                    } else {
                        System.out.println("\nNo tienes suficiente oro para descansar.");
                    }
                    break;

                case 3:
                    // 5. Ver estado
                    System.out.println("\n=== ESTADO DEL HÉROE ===");
                    System.out.println("Vida: " + vida);
                    System.out.println("Oro: " + oro);
                    System.out.println("Peleas ganadas: " + peleasGanadas);
                    break;

                case 4:
                    System.out.println("\nDecidiste retirarte del torneo.");
                    break;

                default:
                    System.out.println("\nOpción no válida.");
                    break;
            }

            // 6. Validación de eliminación si la vida llega a 0 o menos
            if (vida <= 0) {
                System.out.println("\nHas sido eliminado del torneo");
            }

            // Pista 2: La condición del while exige salir si eligen 4 o si la vida es <= 0
        } while (opcion != 4 && vida > 0);

        // 7. Resumen final al salir
        System.out.println("\n=== RESUMEN FINAL ===");
        System.out.println("Peleas ganadas: " + peleasGanadas);
        System.out.println("Oro final: " + oro);
        System.out.println("Vida final: " + (vida < 0 ? 0 : vida));

        sc.close();
    }
}
