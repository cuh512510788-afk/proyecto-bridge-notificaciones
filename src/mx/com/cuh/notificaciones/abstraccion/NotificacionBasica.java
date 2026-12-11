package mx.com.cuh.notificaciones.abstraccion;

import mx.com.cuh.notificaciones.implementacion.CanalSalida;

/**
 * Abstraccion refinada (RefinedAbstraction) para notificaciones informativas estandar.
 */
public class NotificacionBasica extends Notificacion {

    public NotificacionBasica(CanalSalida canalSalida) {
        super(canalSalida);
    }

    @Override
    public void notificar(String destinatario, String mensaje) {
        String encabezado = "Aviso general para " + destinatario;
        canalSalida.enviarMensaje(encabezado, mensaje, "NORMAL");
    }
}
