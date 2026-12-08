// Clase abstracta base. No puede instanciarse con new Notificacion(...),
// porque no sabe como enviarse: cada canal define su propio enviar().
public abstract class Notificacion {
    private String destinatario;
    private String mensaje;

    public Notificacion(String destinatario, String mensaje) {
        this.destinatario = destinatario;
        this.mensaje = mensaje;
    }

    public String getDestinatario() {
        return destinatario;
    }

    public String getMensaje() {
        return mensaje;
    }

    // Metodo abstracto: obliga a cada subclase concreta a implementarlo.
    public abstract String enviar();

    public String mostrarInformacion() {
        return "Para: " + destinatario + " - Mensaje: " + mensaje;
    }
}
