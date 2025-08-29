package Actividad4y5;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class main {
    public static void main(String[] args) {
        List<Producto> productos =new ArrayList<>();

        Producto producto1 = new Producto("AT77","Aceite",7899);
        Producto producto2 = new Producto("WE51","Harina",8499);
        Producto producto3 = new Producto("TY46","Azúcar",9700);
        Producto producto4 = new Producto("AT77","Aceite",7899);

        productos.add(producto1);
        if(!(productos.contains(producto2)))productos.add(producto2);
        if(!(productos.contains(producto3)))productos.add(producto3);
        if(!(productos.contains(producto4)))productos.add(producto4);

        System.out.println("Lista de Productos: \n"+productos+"\n");

        HashSet<Producto> productoHashSet = new HashSet<>();

        productoHashSet.add(producto1);
        productoHashSet.add(producto2);
        productoHashSet.add(producto3);
        productoHashSet.add(producto4);

        System.out.println("HashSet de productos: \n"+productoHashSet+"\n");






    }
}
