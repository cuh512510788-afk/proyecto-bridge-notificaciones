package mx.com.cuh.notificaciones.implementacion;

/**
 * Implementacion concreta (ConcreteImplementor) para salida directa en consola.
 */
public class CanalConsola implements CanalSalida {
    private final String flujoSalida;

    public CanalConsola(String flujoSalida) {
        this.flujoSalida = flujoSalida;
    }

    @Override
    public void enviarMensaje(String encabezado, String cuerpo, String prioridad) {
        System.out.println("  [Canal Consola | Flujo: " + flujoSalida + "]");
        System.out.println("    Nivel    : " + prioridad);
        System.out.println("    Registro : " + encabezado + " -> " + cuerpo);
    }

    @Override
    public String getNombreCanal() {
        return "CONSOLA";
    }
}
