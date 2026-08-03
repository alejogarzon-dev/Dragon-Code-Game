package Nivel3;

public class Entrenamiento {
    public static void main(String[] args) {

        int experiencia = 0;
        int sesiones = 0;

        while (experiencia<100) {
            experiencia += 5;
            sesiones++;
            System.out.println("Sesion " + sesiones + " → XP: " + experiencia);
        }
        System.out.println("Nivel3.Entrenamiento completo en " + sesiones + " Sesiones" );
    }


}