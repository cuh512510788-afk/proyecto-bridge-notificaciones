# Documentación del Flujo Agéntico de Desarrollo

## 1. Objetivo
Diseñar, implementar, modelar y documentar un sistema de notificaciones en Java aplicando el patrón estructural **Bridge** para variar de forma independiente tipos de notificación y canales de salida, cumpliendo con los criterios de aceptación y entregables en español.

## 2. Entradas
* Caso de uso: sistema de notificaciones que combina tipos de notificación (básica y urgente) con canales de salida (correo electrónico y consola).
* Criterios de aceptación: composición de la abstracción hacia la implementación, al menos dos abstracciones y dos implementaciones concretas, ejecución de cuatro combinaciones independientes sin clases por pareja, y análisis en `README.md` sobre los roles y el costo de esta separación en sistemas simples.
* Restricciones de formato: código Java en español, diagramas UML exclusivamente en `.svg` dentro de `docs/uml/`, infografía en `.pdf` y documentación del flujo agéntico.

## 3. Pasos del Flujo de Trabajo
1. **Separación de dimensiones:** Definición de las jerarquías de `Notificacion` (abstracción) y `CanalSalida` (implementación).
2. **Implementación en Java:** Codificación de `Notificacion`, `NotificacionBasica`, `NotificacionUrgente`, `CanalSalida`, `CanalCorreoElectronico`, `CanalConsola`, `GestorEnvioNotificaciones` y `Main`.
3. **Modelado UML en SVG:** Generación de `docs/uml/diagrama_clases.svg` y `docs/uml/diagrama_secuencia.svg`.
4. **Documentación e infografía:** Redacción de `README.md`, `docs/flujo_agentico.md` y creación de `docs/infografia_patron.pdf`.
5. **Verificación:** Revisión de paquetes, compilación con `javac`, ejecución de las cuatro combinaciones y control de formatos.

## 4. Agentes y Herramientas Utilizadas
* **Asistente de IA (Gemini):** Diseño de arquitectura Bridge, redacción de código Java y documentación técnica, y generación de diagramas SVG.
* **Entorno Python (`reportlab` / `zipfile`):** Creación de `docs/infografia_patron.pdf` y empaquetado del proyecto en `.zip`.
* **JDK (`javac` / `java`):** Compilación y verificación de ejecución en consola.

## 5. Archivos Generados
* `src/mx/com/cuh/notificaciones/Main.java`
* `src/mx/com/cuh/notificaciones/abstraccion/Notificacion.java`
* `src/mx/com/cuh/notificaciones/abstraccion/NotificacionBasica.java`
* `src/mx/com/cuh/notificaciones/abstraccion/NotificacionUrgente.java`
* `src/mx/com/cuh/notificaciones/implementacion/CanalSalida.java`
* `src/mx/com/cuh/notificaciones/implementacion/CanalCorreoElectronico.java`
* `src/mx/com/cuh/notificaciones/implementacion/CanalConsola.java`
* `src/mx/com/cuh/notificaciones/cliente/GestorEnvioNotificaciones.java`
* `README.md`
* `docs/flujo_agentico.md`
* `docs/uml/diagrama_clases.svg`
* `docs/uml/diagrama_secuencia.svg`
* `docs/infografia_patron.pdf`

## 6. Validación Humana
* **Verificación de composición:** Se comprobó que `Notificacion` mantiene una referencia a `CanalSalida` y delega en `enviarMensaje(...)` sin usar herencia combinatoria.
* **Comprobación de combinaciones:** Se verificó la ejecución de las 4 combinaciones (`NotificacionBasica` + correo/consola; `NotificacionUrgente` + correo/consola).
* **Revisión de entregables:** Se validó que los diagramas UML estén en `.svg`, la infografía en `.pdf` y los textos/código en español.
