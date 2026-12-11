# Sistema de Notificaciones — Patrón de Diseño Bridge

## 1. Problema y Caso de Uso
En un sistema de notificaciones, los mensajes pueden variar en su tipo o semántica de negocio (por ejemplo, notificación básica o urgente) y, al mismo tiempo, enviarse a través de distintos canales técnicos (por ejemplo, correo electrónico o consola). Si se resuelve este diseño mediante herencia múltiple o subclases combinatorias (`NotificacionBasicaCorreo`, `NotificacionBasicaConsola`, `NotificacionUrgenteCorreo`, `NotificacionUrgenteConsola`), el número de clases crece de forma multiplicativa ($M \times N$) ante cada nuevo tipo o canal.

Este proyecto implementa en Java el patrón estructural **Bridge** para mantener separadas la jerarquía de **Abstracción** (`Notificacion`) y la de **Implementación** (`CanalSalida`), combinándolas dinámicamente mediante composición.

---

## 2. Patrón Aplicado: Roles y Costo de la Separación
* **Abstracción (`Notificacion`):** Define la interfaz de alto nivel (`notificar`) y mantiene una referencia protegida a `CanalSalida` mediante composición.
* **Abstracciones Refinadas (`NotificacionBasica`, `NotificacionUrgente`):** Especializan cómo se construye el mensaje y la prioridad de negocio antes de delegar el envío.
* **Implementación (`CanalSalida`):** Define la interfaz de bajo nivel (`enviarMensaje`) desacoplada del tipo de notificación.
* **Implementaciones Concretas (`CanalCorreoElectronico`, `CanalConsola`):** Ejecutan la entrega técnica según el medio de salida.

En `Main.java` se ejecutan cuatro combinaciones independientes (`NotificacionBasica` con correo y consola; `NotificacionUrgente` con correo y consola) sin crear clases combinatorias por pareja.

### Costo de Añadir Esta Separación en un Sistema Simple
* **Mayor cantidad de tipos y archivos:** Introducir interfaces, clases abstractas y subclases separadas incrementa el código base (*boilerplate*) y la indirección entre objetos.
* **Cuándo resulta excesivo:** Si un sistema solo tiene un tipo de notificación y un único canal —o si ambas dimensiones nunca variarán de forma independiente—, aplicar **Bridge** añade complejidad estructural innecesaria frente a una implementación directa.

---

## 3. Estructura de Carpetas
```text
proyecto-bridge-notificaciones/
├── README.md
├── docs/
│   ├── flujo_agentico.md
│   ├── infografia_patron.pdf
│   └── uml/
│       ├── diagrama_clases.svg
│       └── diagrama_secuencia.svg
└── src/
    └── mx/com/cuh/notificaciones/
        ├── Main.java
        ├── abstraccion/
        │   ├── Notificacion.java
        │   ├── NotificacionBasica.java
        │   └── NotificacionUrgente.java
        ├── cliente/
        │   └── GestorEnvioNotificaciones.java
        └── implementacion/
            ├── CanalConsola.java
            ├── CanalCorreoElectronico.java
            └── CanalSalida.java
```

---

## 4. Requisitos e Instrucciones de Ejecución
* **Requisitos:** Java Development Kit (JDK) 17 o superior. Sin dependencias externas.

### Compilación y Ejecución (Linux / macOS / Git Bash)
```bash
mkdir -p out
javac -d out $(find src -name "*.java")
java -cp out mx.com.cuh.notificaciones.Main
```

### Compilación y Ejecución (Windows PowerShell)
```powershell
New-Item -ItemType Directory -Force -Path out | Out-Null
Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName } > sources.txt
javac -d out "@sources.txt"
java -cp out mx.com.cuh.notificaciones.Main
```
