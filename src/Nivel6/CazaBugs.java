package Nivel6;

public class CazaBugs {
    public static void main(String[] args) {

        Heroe h1 = new Heroe();
        h1.nombre = "Aria";
        h1.vida = 100;

        Heroe h2 = new Heroe();
        h2.nombre = "Kael";
        h2.vida = 150;

        Heroe h3 = new Heroe();
        h3.nombre = "Nyx";

        System.out.println("h1: " + h1.nombre + " - " + h1.vida);
        System.out.println("h2: " + h2.nombre + " - " + h2.vida);
    }
}