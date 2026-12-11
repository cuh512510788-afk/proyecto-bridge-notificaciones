package mx.com.cuh.notificaciones.cliente;

import mx.com.cuh.notificaciones.abstraccion.Notificacion;

/**
 * Cliente que despacha notificaciones utilizando la abstraccion configurada
 * con el canal correspondiente en tiempo de ejecucion.
 */
public class GestorEnvioNotificaciones {

    public void despachar(String descripcionCombinacion, Notificacion notificacion, String destinatario, String mensaje) {
        System.out.println("[Gestor] Ejecutando combinacion -> " + descripcionCombinacion);
        notificacion.notificar(destinatario, mensaje);
        System.out.println();
    }
}
