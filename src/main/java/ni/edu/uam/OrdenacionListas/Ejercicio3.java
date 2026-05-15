package ni.edu.uam.OrdenacionListas;

import java.util.ArrayList;
import java.util.Collections;

public class Ejercicio3 {
    public static void main(String[] args) {
        ArrayList<Integer> numeros = new ArrayList<>();

        numeros.add(15);
        numeros.add(3);
        numeros.add(27);
        numeros.add(9);
        numeros.add(42);

        Collections.sort(numeros, Collections.reverseOrder());

        System.out.println("Números en orden descendente: " + numeros);
    }
}

