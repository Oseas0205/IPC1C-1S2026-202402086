package Inventario;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Bitacora {
    public LocalDateTime fechaHora;
    public String tipoAccion;
    public boolean esCorrecta;
    public String usuario;

    public Bitacora(String tipoAccion, boolean esCorrecta, String usuario) {
        this.fechaHora = LocalDateTime.now();
        this.tipoAccion = tipoAccion;
        this.esCorrecta = esCorrecta;
        this.usuario = usuario;
    }

    public String getFechaHoraFormateada() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return fechaHora.format(formatter);
    }
}