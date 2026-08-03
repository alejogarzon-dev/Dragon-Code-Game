import java.util.Scanner;

public class CodigoDragon {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Personaje[] escuadron = null;
        int opcion = 0;

        do {
            System.out.println("\n=== MENÚ CÓDIGO DRAGÓN ===");
            System.out.println("1. Crear el escuadrón");
            System.out.println("2. Ver el escuadrón");
            System.out.println("3. Combate");
            System.out.println("4. Tienda");
            System.out.println("5. Estadísticas");
            System.out.println("6. Buscar héroe por nombre");
            System.out.println("7. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpieza

            switch (opcion) {
                case 1:
                    System.out.print("¿Cuántos héroes quieres crear? ");
                    int n = sc.nextInt();
                    sc.nextLine();
                    if (n <= 0) {
                        System.out.println("Número inválido.");
                        break;
                    }
                    escuadron = new Personaje[n];
                    for (int i = 0; i < n; i++) {
                        escuadron[i] = new Personaje();
                        System.out.println("--- Héroe " + i + " ---");
                        System.out.print("Nombre: ");
                        escuadron[i].nombre = sc.nextLine();
                        System.out.print("Clase: ");
                        escuadron[i].clase = sc.nextLine();
                        System.out.print("Nivel (entero): ");
                        escuadron[i].nivel = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Vida máxima: ");
                        escuadron[i].vidaMaxima = sc.nextInt();
                        sc.nextLine();
                        escuadron[i].vida = escuadron[i].vidaMaxima;
                        System.out.print("Ataque: ");
                        escuadron[i].ataque = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Defensa: ");
                        escuadron[i].defensa = sc.nextInt();
                        sc.nextLine();
                        escuadron[i].oro = 50; // inicial
                        escuadron[i].estaVivo = true;
                    }
                    break;

                case 2:
                    if (escuadron == null) {
                        System.out.println("Primero crea el escuadrón (opción 1).");
                        break;
                    }
                    System.out.println("--- ESCUADRÓN ---");
                    for (int i = 0; i < escuadron.length; i++) {
                        Personaje p = escuadron[i];
                        System.out.println("Índice " + i + ": " + p.nombre + " | Clase: " + p.clase + " | Nivel: " + p.nivel + " | Vida: " + p.vida + "/" + p.vidaMaxima + " | Oro: " + p.oro + " | Vivo: " + p.estaVivo);
                    }
                    break;

                case 3:
                    if (escuadron == null) {
                        System.out.println("Primero crea el escuadrón.");
                        break;
                    }
                    System.out.print("Elige índice del héroe para combatir: ");
                    int idx = sc.nextInt();
                    sc.nextLine();
                    if (idx < 0 || idx >= escuadron.length) {
                        System.out.println("Índice inválido.");
                        break;
                    }
                    Personaje h = escuadron[idx];
                    if (!h.estaVivo) {
                        System.out.println("Ese héroe está muerto.");
                        break;
                    }
                    // Crear enemigo simple
                    int vidaE = 60 + h.nivel * 5;
                    int atkE = 15 + h.nivel;
                    int defE = 5;

                    System.out.println("Comienza el combate: " + h.nombre + " vs Enemigo");
                    int turno = 1;
                    while (h.estaVivo && vidaE > 0) {
                        System.out.println("-- Turno " + turno + " --");
                        // Héroe ataca
                        int danioH = h.ataque - defE;
                        if (danioH < 1) danioH = 1;
                        vidaE -= danioH;
                        System.out.println(h.nombre + " golpea por " + danioH + ". Vida enemigo: " + Math.max(0, vidaE));

                        if (vidaE <= 0) {
                            System.out.println("Has vencido al enemigo!");
                            h.oro += 30;
                            break;
                        }

                        // Enemigo ataca
                        int danioE = atkE - h.defensa;
                        if (danioE < 1) danioE = 1;
                        h.vida -= danioE;
                        System.out.println("El enemigo golpea por " + danioE + ". Vida de " + h.nombre + ": " + Math.max(0, h.vida));
                        if (h.vida <= 0) {
                            h.estaVivo = false;
                            System.out.println(h.nombre + " ha caído en combate.");
                        }
                        turno++;
                    }
                    break;

                case 4:
                    if (escuadron == null) {
                        System.out.println("Primero crea el escuadrón.");
                        break;
                    }
                    System.out.print("Elige índice del héroe para usar la tienda: ");
                    int ti = sc.nextInt();
                    sc.nextLine();
                    if (ti < 0 || ti >= escuadron.length) {
                        System.out.println("Índice inválido.");
                        break;
                    }
                    Personaje t = escuadron[ti];
                    System.out.println("Tienda: poción (10 oro) cura 20 puntos");
                    if (t.oro >= 10) {
                        t.oro -= 10;
                        t.vida += 20;
                        if (t.vida > t.vidaMaxima) t.vida = t.vidaMaxima;
                        System.out.println("Has comprado una poción. Vida ahora: " + t.vida + "/" + t.vidaMaxima + ". Oro: " + t.oro);
                    } else {
                        System.out.println("No tienes suficiente oro.");
                    }
                    break;

                case 5:
                    if (escuadron == null) {
                        System.out.println("Primero crea el escuadrón.");
                        break;
                    }
                    int totalOro = 0;
                    int sumaVida = 0;
                    int vivos = 0;
                    int idxFuerte = -1;
                    int idxDebil = -1;
                    for (int i = 0; i < escuadron.length; i++) {
                        Personaje p = escuadron[i];
                        totalOro += p.oro;
                        sumaVida += p.vida;
                        if (p.estaVivo) vivos++;
                        if (idxFuerte == -1 || p.ataque > escuadron[idxFuerte].ataque) idxFuerte = i;
                        if (idxDebil == -1 || p.vida < escuadron[idxDebil].vida) idxDebil = i;
                    }
                    double vidaProm = (double) sumaVida / escuadron.length;
                    System.out.println("Total oro: " + totalOro);
                    System.out.println("Vida promedio: " + vidaProm);
                    System.out.println("El más fuerte: " + escuadron[idxFuerte].nombre + " (Ataque: " + escuadron[idxFuerte].ataque + ")");
                    System.out.println("El más débil (por vida): " + escuadron[idxDebil].nombre + " (Vida: " + escuadron[idxDebil].vida + ")");
                    System.out.println("Vivos: " + vivos);
                    break;

                case 6:
                    if (escuadron == null) {
                        System.out.println("Primero crea el escuadrón.");
                        break;
                    }
                    System.out.print("Nombre a buscar: ");
                    String nombre = sc.nextLine();
                    int encontrado = -1;
                    for (int i = 0; i < escuadron.length; i++) {
                        if (escuadron[i].nombre.equalsIgnoreCase(nombre)) {
                            encontrado = i;
                            break;
                        }
                    }
                    if (encontrado == -1) {
                        System.out.println("No existe ese héroe.");
                    } else {
                        Personaje ph = escuadron[encontrado];
                        System.out.println("Ficha: " + ph.nombre + " | Clase: " + ph.clase + " | Vida: " + ph.vida + "/" + ph.vidaMaxima + " | Oro: " + ph.oro + " | Ataque: " + ph.ataque + " | Defensa: " + ph.defensa + " | Vivo: " + ph.estaVivo);
                    }
                    break;

                case 7:
                    System.out.println("Saliendo y mostrando resumen final...");
                    if (escuadron != null) {
                        int vivosF = 0;
                        int totalO = 0;
                        for (int i = 0; i < escuadron.length; i++) {
                            if (escuadron[i].estaVivo) vivosF++;
                            totalO += escuadron[i].oro;
                        }
                        System.out.println("Héroes totales: " + escuadron.length + " | Vivos: " + vivosF + " | Oro total: " + totalO);
                    }
                    break;

                default:
                    System.out.println("Opción no válida.");
                    break;
            }

        } while (opcion != 7);

        sc.close();
    }
}

