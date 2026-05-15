package ni.edu.uam.LinkedList;

import java.util.LinkedList;

public class Ejercicio3 {
    public static void main(String[] args) {
        LinkedList<String> productos = new LinkedList<>();

        productos.add("Samsung Galaxy Book4 Ultra");
        productos.add("Razer DeathAdder V3 Pro");
        productos.add("Teclado AULA Win60 HE");

        productos.remove("Razer DeathAdder V3 Pro");

        System.out.println("Lista de productos actualizada: " + productos);
    }
}