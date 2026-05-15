package ni.edu.uam.LinkedList;

import java.util.LinkedList;

public class Ejercicio2 {
    public static void main(String[] args) {
        LinkedList<String> nombres = new LinkedList<>();

        nombres.add("Aris");
        nombres.add("Guillermo");

        nombres.addFirst("Yahir");
        nombres.addLast("Fernando");

        System.out.println("Lista de nombres: " + nombres);
    }
}