package Nivel0;

public class FichaEstadisticas {
    public static void main(String[] args){
        String nombre = "Aria la Veloz";
        int vida = 100;
        int ataque = 25;
        int poderTotal = vida + ataque * 2;
        System.out.println("========================");
        System.out.println("   FICHA DEL HÉROE");
        System.out.println("========================");
        System.out.println("Nombre: " + nombre);
        System.out.println("Vida: " + vida);
        System.out.println("Ataque: " + ataque);
        System.out.println("Poder Total: " + poderTotal);
    }
}
