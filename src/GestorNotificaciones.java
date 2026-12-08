import java.util.ArrayList;

// Agrega notificaciones creadas fuera (agregacion) y las procesa
// de forma polimorfica, sin instanceof ni if/else por tipo.
public class GestorNotificaciones {
    private ArrayList<Notificacion> notificaciones;

    public GestorNotificaciones() {
        notificaciones = new ArrayList<>();
    }

    public void agregar(Notificacion notificacion) {
        notificaciones.add(notificacion);
    }

    public String enviarTodas() {
        String resultado = "";
        for (Notificacion n : notificaciones) {
            // Misma llamada, implementacion distinta segun el objeto real.
            resultado += n.enviar() + "\n";
        }
        return resultado;
    }

    // Desafio
    public int contarNotificaciones() {
        return notificaciones.size();
    }

    // Desafio: muestra la informacion sin enviar.
    public String previsualizarTodas() {
        String resultado = "";
        for (Notificacion n : notificaciones) {
            resultado += n.mostrarInformacion() + "\n";
        }
        return resultado;
    }
}
