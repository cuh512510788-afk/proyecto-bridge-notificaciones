package mx.com.cuh.notificaciones.abstraccion;

import mx.com.cuh.notificaciones.implementacion.CanalSalida;

/**
 * Abstraccion refinada (RefinedAbstraction) para alertas criticas o urgentes.
 */
public class NotificacionUrgente extends Notificacion {
    private final String codigoEscalamiento;

    public NotificacionUrgente(CanalSalida canalSalida, String codigoEscalamiento) {
        super(canalSalida);
        this.codigoEscalamiento = codigoEscalamiento;
    }

    @Override
    public void notificar(String destinatario, String mensaje) {
        String encabezado = "ALERTA INMEDIATA [" + codigoEscalamiento + "] -> " + destinatario;
        String cuerpoEnriquecido = "[ACCION REQUERIDA] " + mensaje;
        canalSalida.enviarMensaje(encabezado, cuerpoEnriquecido, "URGENTE");
    }
}
