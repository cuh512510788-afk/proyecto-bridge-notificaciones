package mx.com.cuh.notificaciones;

import mx.com.cuh.notificaciones.abstraccion.Notificacion;
import mx.com.cuh.notificaciones.abstraccion.NotificacionBasica;
import mx.com.cuh.notificaciones.abstraccion.NotificacionUrgente;
import mx.com.cuh.notificaciones.cliente.GestorEnvioNotificaciones;
import mx.com.cuh.notificaciones.implementacion.CanalConsola;
import mx.com.cuh.notificaciones.implementacion.CanalCorreoElectronico;
import mx.com.cuh.notificaciones.implementacion.CanalSalida;

public class Main {
    public static void main(String[] args) {
        System.out.println("=================================================================");
        System.out.println("    DEMOSTRACION PATRON BRIDGE - SISTEMA DE NOTIFICACIONES       ");
        System.out.println("=================================================================\n");

        CanalSalida canalCorreo = new CanalCorreoElectronico("smtp.cuh.edu.mx");
        CanalSalida canalConsola = new CanalConsola("System.out");
        GestorEnvioNotificaciones gestor = new GestorEnvioNotificaciones();

        // Combinacion 1: Notificacion Basica + Canal Correo Electronico
        Notificacion basicaCorreo = new NotificacionBasica(canalCorreo);
        gestor.despachar(
            "NotificacionBasica + CanalCorreoElectronico",
            basicaCorreo,
            "valeria.mendoza@cuh.edu.mx",
            "Recordatorio: mantenimiento programado del campus el domingo a las 02:00."
        );

        // Combinacion 2: Notificacion Basica + Canal Consola
        Notificacion basicaConsola = new NotificacionBasica(canalConsola);
        gestor.despachar(
            "NotificacionBasica + CanalConsola",
            basicaConsola,
            "operador-turno-1",
            "Respaldo diario de base de datos completado sin incidencias."
        );

        // Combinacion 3: Notificacion Urgente + Canal Correo Electronico
        Notificacion urgenteCorreo = new NotificacionUrgente(canalCorreo, "ESC-SEG-09");
        gestor.despachar(
            "NotificacionUrgente + CanalCorreoElectronico",
            urgenteCorreo,
            "seguridad.ti@cuh.edu.mx",
            "Se detectaron multiples intentos fallidos de autenticacion en el portal."
        );

        // Combinacion 4: Notificacion Urgente + Canal Consola
        Notificacion urgenteConsola = new NotificacionUrgente(canalConsola, "ESC-INF-01");
        gestor.despachar(
            "NotificacionUrgente + CanalConsola",
            urgenteConsola,
            "guardia-infraestructura",
            "Latencia critica detectada en el nodo principal de aplicaciones."
        );
    }
}
