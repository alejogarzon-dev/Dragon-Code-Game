package Nivel6;

public class EstacionIA_Luchador {
    public static void main(String[] args) {

        // Instanciación con new vacío y asignación con punto
        Luchador luchador1 = new Luchador();
        luchador1.nombre = "Aria";
        luchador1.vida = 100;

        Luchador luchador2 = new Luchador();
        luchador2.nombre = "Kael";
        luchador2.vida = 150;

        // Impresión accediendo directamente a los atributos con el punto
        System.out.println(luchador1.nombre + " tiene " + luchador1.vida + " de vida.");
        System.out.println(luchador2.nombre + " tiene " + luchador2.vida + " de vida.");
    }
}