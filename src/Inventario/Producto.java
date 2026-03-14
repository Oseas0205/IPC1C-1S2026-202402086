package Inventario;

public class Producto {
    public String codigo;
    public String nombre;
    public String categoria;
    public double precio;
    public int cantidad;

    public Producto(String codigo, String nombre, String categoria, double precio, int cantidad) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.cantidad = cantidad;
    }
}