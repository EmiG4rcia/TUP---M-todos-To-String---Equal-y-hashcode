package Actividad4y5;

import java.util.Objects;

public class Producto {
    private String codigo;
    private String nombre;
    private double precio;

    public Producto (String codigo, String nombre, double precio){
        this.codigo=codigo;
        this.nombre=nombre;
        this.precio=precio;
    }

    @Override
    public boolean equals(Object o){
        //Si es la misma referencia -> true
        if(this==o) return true;
        //Si el objeto es null o de otra clase -> false
        if(!(o instanceof Producto)) return false;
        //Convertimos el Object o a Producto
        Producto p = (Producto) o;
        //Comparamos los atributos que definen igualdad
        return (this.codigo.equals(p.codigo) && this.nombre.equals(p.nombre) && this.precio==p.precio);
    }

    @Override
    public int hashCode(){
        return Objects.hash(codigo,nombre,precio);
    }

    @Override
    public String toString() {
        return "Producto{" +
                "codigo='" + codigo + '\'' +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                '}';
    }
}
