package Inventario;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Venta {
    public String codigoProducto;
    public int cantidadVendida;
    public LocalDateTime fechaHora;
    public double total;

    public Venta(String codigoProducto, int cantidadVendida, double precioUnitario) {
        this.codigoProducto = codigoProducto;
        this.cantidadVendida = cantidadVendida;
        this.fechaHora = LocalDateTime.now();
        this.total = cantidadVendida * precioUnitario;
    }

    public String getFechaHoraFormateada() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return fechaHora.format(formatter);
    }
}