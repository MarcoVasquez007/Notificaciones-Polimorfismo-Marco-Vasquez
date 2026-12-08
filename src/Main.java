public class Main {
    public static void main(String[] args) {
        // Todas se guardan como referencias del tipo abstracto Notificacion.
        Notificacion n1 = new NotificacionEmail(
                "ana@correo.com", "Entrega aprobada", "Resultado");
        Notificacion n2 = new NotificacionSMS(
                "0999999999", "Codigo: 1234", "Sistema");
        Notificacion n3 = new NotificacionPush(
                "usuario01", "Nueva version disponible", "AppMovil");

        // Notificacion n4 = new Notificacion("x", "y"); // Error: es abstracta

        GestorNotificaciones gestor = new GestorNotificaciones();
        gestor.agregar(n1);
        gestor.agregar(n2);
        gestor.agregar(n3);

        System.out.println("=== Previsualizacion (sin enviar) ===");
        System.out.println(gestor.previsualizarTodas());

        System.out.println("=== Envio polimorfico ===");
        System.out.println(gestor.enviarTodas());

        System.out.println("Total de notificaciones: " + gestor.contarNotificaciones());
    }
}
