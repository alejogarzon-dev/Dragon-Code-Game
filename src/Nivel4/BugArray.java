package Nivel4;

public class BugArray {
    public static void main(String[] args){

        int[] vidas = {100, 85, 60, 40};

        for (int i = 0; i < vidas.length; i++) {
            System.out.println("Héroe " + i + ": " + vidas[i]);
        }

        System.out.println("Total de héroes: " + vidas.length);
    }
}
