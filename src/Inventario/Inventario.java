package Inventario;

public class Inventario {
    private static Inventario instancia;
    
    public Producto[] productos = new Producto[50];
    public Venta[] ventas = new Venta[50];
    public Bitacora[] acciones = new Bitacora[200];

    public int contadorProductos = 0;
    public int contadorVentas = 0;
    public int contadorAcciones = 0;
    
    private Inventario() {}
    
    public static Inventario getInstancia() {
        if (instancia == null) {
            instancia = new Inventario();
        }
        return instancia;
    }
    
    public boolean agregarProducto(Producto producto) {
        if(contadorProductos < productos.length) {
            productos[contadorProductos] = producto;
            contadorProductos++;
            return true;
        }
        return false;
    }
    
    public boolean agregarVenta(Venta venta) {
        if(contadorVentas < ventas.length) {
            ventas[contadorVentas] = venta;
            contadorVentas++;
            return true;
        }
        return false;
    }
    
    public boolean agregarAccion(Bitacora bitacora) {
        if(contadorAcciones < acciones.length) {
            acciones[contadorAcciones] = bitacora;
            contadorAcciones++;
            return true;
        }
        return false;
    }
}