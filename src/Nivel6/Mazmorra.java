package Nivel6;

public class Mazmorra {
    public static void main(String[] args) {

        Enemigo goblin = new Enemigo();
        goblin.nombre = "Goblin";
        goblin.vida = 125;
        goblin.ataque = 30;
        goblin.recompensaOro = 200.0;
        goblin.esJefe = false;

        Enemigo dragon = new Enemigo();
        dragon.nombre = "Chimuelo";
        dragon.vida = 300;
        dragon.ataque = 40;
        dragon.recompensaOro = 500.0;
        dragon.esJefe = true;

        System.out.println("Enemigos de la mazmorra: ");
        System.out.println("- " + goblin.nombre + "(vida " + goblin.vida + ")");
        System.out.println("- " + dragon.nombre + "(vida " + dragon.vida + ")");

        if (dragon.esJefe) {
            System.out.println(dragon.nombre + " es un JEFE. ¡Cuidado!");
        }

    }
}
