public class NotificacionSMS extends Notificacion {
    private String numeroRemitente;

    public NotificacionSMS(String destinatario, String mensaje, String numeroRemitente) {
        super(destinatario, mensaje);
        this.numeroRemitente = numeroRemitente;
    }

    public String getNumeroRemitente() {
        return numeroRemitente;
    }

    @Override
    public String enviar() {
        return "[SMS] De " + numeroRemitente + " al " + getDestinatario()
                + " | Texto: " + getMensaje();
    }
}
