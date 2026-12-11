package mx.com.cuh.notificaciones.implementacion;

/**
 * Interfaz de Implementacion (Implementor) del patron Bridge.
 * Define las operaciones de bajo nivel para enviar un mensaje por un canal concreto.
 */
public interface CanalSalida {
    void enviarMensaje(String encabezado, String cuerpo, String prioridad);
    String getNombreCanal();
}
