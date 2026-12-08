public class NotificacionPush extends Notificacion {
    private String aplicacionOrigen;

    public NotificacionPush(String destinatario, String mensaje, String aplicacionOrigen) {
        super(destinatario, mensaje);
        this.aplicacionOrigen = aplicacionOrigen;
    }

    public String getAplicacionOrigen() {
        return aplicacionOrigen;
    }

    @Override
    public String enviar() {
        return "[PUSH] " + aplicacionOrigen + " -> dispositivo de " + getDestinatario()
                + " | Alerta: " + getMensaje();
    }
}
