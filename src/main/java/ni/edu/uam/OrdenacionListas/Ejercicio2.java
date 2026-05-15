package ni.edu.uam.OrdenacionListas;

import java.util.ArrayList;
import java.util.Collections;

public class Ejercicio2 {
    public static void main(String[] args) {
        ArrayList<String> nombres = new ArrayList<>();

        nombres.add("Pedro");
        nombres.add("Ana");
        nombres.add("Lucía");
        nombres.add("Carlos");
        nombres.add("María");

        Collections.sort(nombres);

        System.out.println("Nombres ordenados: " + nombres);
    }
}

