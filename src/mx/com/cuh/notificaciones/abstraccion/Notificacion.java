package mx.com.cuh.notificaciones.abstraccion;

import mx.com.cuh.notificaciones.implementacion.CanalSalida;

/**
 * Abstraccion (Abstraction) del patron Bridge.
 * Mantiene una referencia a CanalSalida mediante composicion y delega el envio real.
 */
public abstract class Notificacion {
    protected final CanalSalida canalSalida;

    protected Notificacion(CanalSalida canalSalida) {
        this.canalSalida = canalSalida;
    }

    public abstract void notificar(String destinatario, String mensaje);
}
