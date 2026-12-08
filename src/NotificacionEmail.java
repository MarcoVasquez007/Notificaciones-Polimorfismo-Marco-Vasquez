public class NotificacionEmail extends Notificacion {
    private String asunto;

    public NotificacionEmail(String destinatario, String mensaje, String asunto) {
        super(destinatario, mensaje);
        this.asunto = asunto;
    }

    public String getAsunto() {
        return asunto;
    }

    @Override
    public String enviar() {
        return "[EMAIL] Enviando a " + getDestinatario()
                + " | Asunto: " + asunto
                + " | Cuerpo: " + getMensaje();
    }
}
