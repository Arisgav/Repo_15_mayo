package ni.edu.uam.arraylist;

import java.util.ArrayList;

public class Ejercicio2 {
    public static void main(String[] args) {
        ArrayList<String> estudiantes = new ArrayList<>();


        estudiantes.add("Ana");
        estudiantes.add("Luis");
        estudiantes.add("María");
        estudiantes.add("Carlos");


        estudiantes.remove("Luis");


        System.out.println("Lista de estudiantes: " + estudiantes);
    }
}
