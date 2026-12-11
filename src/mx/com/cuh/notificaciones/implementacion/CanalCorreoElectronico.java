package mx.com.cuh.notificaciones.implementacion;

/**
 * Implementacion concreta (ConcreteImplementor) para envio por correo electronico.
 */
public class CanalCorreoElectronico implements CanalSalida {
    private final String servidorSmtp;

    public CanalCorreoElectronico(String servidorSmtp) {
        this.servidorSmtp = servidorSmtp;
    }

    @Override
    public void enviarMensaje(String encabezado, String cuerpo, String prioridad) {
        System.out.println("  [Canal Correo | SMTP: " + servidorSmtp + "]");
        System.out.println("    Asunto   : [" + prioridad + "] " + encabezado);
        System.out.println("    Contenido: " + cuerpo);
    }

    @Override
    public String getNombreCanal() {
        return "CORREO_ELECTRONICO";
    }
}
