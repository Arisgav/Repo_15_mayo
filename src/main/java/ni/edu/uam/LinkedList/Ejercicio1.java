package ni.edu.uam.LinkedList;

import java.util.LinkedList;

public class Ejercicio1 {
    public static void main(String[] args) {
        LinkedList<Integer> numeros = new LinkedList<>();

        numeros.add(8);
        numeros.add(16);
        numeros.add(24);
        numeros.add(32);

        System.out.println("Elementos en la lista: " + numeros);
    }
}