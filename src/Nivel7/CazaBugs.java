package Nivel7;

public class CazaBugs {
    public static void main(String[] args) {

        Heroe[] equipo = new Heroe[3];

        for (int i = 0; i < equipo.length; i++) {
            equipo[i] = new Heroe();
            equipo[i].nombre = "Héroe " + i;
            equipo[i].vida = 100;
        }

        for (int i = 0; i < equipo.length; i++) {
            System.out.println(equipo[i].nombre);
        }
    }
}
