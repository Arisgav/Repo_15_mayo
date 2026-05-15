package ni.edu.uam.arraylist;

import java.util.ArrayList;

public class Ejercicio3 {
    public static void main(String[] args) {
        ArrayList<String> productos = new ArrayList<>();


        productos.add("Laptop");
        productos.add("Teléfono");
        productos.add("Tablet");
        productos.add("Auriculares");


        System.out.println("Productos registrados: " + productos.size());


        System.out.println("Lista de productos: " + productos);
    }
}

