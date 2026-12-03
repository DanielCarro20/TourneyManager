# TourneyManager

Aplicación de escritorio en Java Swing con base de datos SQLite para gestionar equipos, jugadores, torneos de eSports e inscripciones, con la clasificación de cada torneo y el ranking de la temporada. Trabajo Nº2 de Desarrollo de Interfaces (2º DAM).

## Temática y autores

- Temática: TourneyManager (gestor de torneos de eSports)
- Autores: DanielCarro20 y WiizMark

## Requisitos del sistema

- Con el instalador: Windows 10 u 11 de 64 bits. No hace falta tener Java instalado.
- Con el JAR (TourneyManager-1.0.jar): Windows, Linux o macOS con Java 21 o superior.

## Uso rápido

- La ventana principal tiene tres pestañas: Equipos, Torneos e Inscripciones.
- Nuevo (Ctrl+N), Editar (Ctrl+E) y Eliminar (Supr) están en el menú Edición y actúan sobre la pestaña activa.
- Edición → Catálogos permite gestionar los juegos y los roles.
- Archivo → Exportar CSV guarda en un archivo la tabla de la pestaña activa.
- Ver → Tema oscuro cambia entre tema claro y oscuro.
- Ver → Clasificación muestra la clasificación de cada torneo y el ranking de la temporada.
- La barra inferior muestra el número de equipos, jugadores y torneos, y la hora.
- Ayuda → Acerca de muestra la versión y los autores.
- Archivo → Salir (Ctrl+Q) cierra la aplicación.

## Capturas de la aplicación

Ventana principal en tema claro:

![Ventana principal en tema claro](capturas/principal_claro.png)

Ventana principal en tema oscuro:

![Ventana principal en tema oscuro](capturas/principal_oscuro.png)

Diálogo de nuevo equipo:

![Diálogo de equipo](capturas/dialogo_equipo.png)

Catálogos de juegos y roles:

![Catálogos](capturas/catalogos.png)

Clasificación de torneos y ranking de la temporada:

![Clasificación](capturas/clasificacion.png)

## Instalación con el JAR

1. Comprueba que tienes Java 21 o superior escribiendo `java -version` en una terminal.
2. Descarga `TourneyManager-1.0.jar` desde la Release v1.0 del repositorio y guárdalo en una carpeta.
3. Abre una terminal en esa carpeta y ejecuta:

       java -jar TourneyManager-1.0.jar

4. Se abre la aplicación. El JAR incluye las librerías, no necesita ningún otro archivo.

![Aplicación ejecutada desde el JAR](capturas/instalacion_jar.png)

## Instalación con el instalador

El instalador es `TourneyManager-1.0.0-setup.exe` (unos 30 MB) y se descarga de la Release v1.0. Lleva dentro su propio Java, así que no hace falta tener Java instalado. Esta prueba se hizo en un Windows 10 sin Java: el comando `java -version` no se reconoce.

![Equipo sin Java](capturas/sin_java.png)

1. Abre el archivo descargado. Windows avisa de que no ha podido comprobar el editor, porque el instalador no tiene firma digital. Pulsa **Ejecutar**.

   ![Aviso de seguridad de Windows](capturas/smartscreen.png)

2. El control de cuentas de usuario pregunta si permites que la aplicación haga cambios. Pulsa **Sí**.

   ![Control de cuentas de usuario](capturas/asistente_1.png)

3. Carpeta de destino: por defecto `C:\Program Files\TourneyManager`. Pulsa **Siguiente**.

   ![Carpeta de destino](capturas/asistente_2.png)

4. Carpeta del menú Inicio: `TourneyManager`. Pulsa **Siguiente**.

   ![Carpeta del menú Inicio](capturas/asistente_3.png)
   ![Carpeta de TourneyManager en el menú Inicio](capturas/menu_inicio_carpeta.png)

5. Tareas adicionales: puedes marcar **Crear un icono en el escritorio**. Pulsa **Siguiente**.

   ![Tareas adicionales](capturas/asistente_4.png)

6. Resumen de lo que se va a instalar. Pulsa **Instalar**.

   ![Listo para instalar](capturas/asistente_5.png)

7. Al terminar, deja marcado **Abrir TourneyManager** y pulsa **Finalizar**.

   ![Instalación completada](capturas/asistente_6.png)

Resultado: la aplicación se abre y queda un acceso directo con el icono de TourneyManager.

![Aplicación abierta tras instalar](capturas/instalada_abierta.png)

![Acceso directo creado por el instalador](capturas/menu_inicio.png)

La aplicación aparece en Configuración → Aplicaciones, como TourneyManager 1.0.0 (88,4 MB), y desde ahí se puede desinstalar.

![Configuración → Aplicaciones](capturas/configuracion_apps.png)

## Configuración y administración

**Dónde está la base de datos.** La aplicación guarda los datos en una base de datos SQLite en la carpeta del usuario, no junto al programa:

```
C:\Users\<usuario>\.tourneymanager\tourneymanager.db
```

La primera vez que se abre, si no existe, se crea sola con datos de ejemplo (8 equipos, 36 jugadores, 6 torneos y sus inscripciones).

**Copia de seguridad.** Cierra la aplicación y copia el archivo `tourneymanager.db` a otro sitio (un pendrive u otra carpeta).

**Restaurar una copia.** Cierra la aplicación y copia el archivo guardado en la carpeta `.tourneymanager`, sustituyendo el que hay. Al abrir la aplicación aparecen los datos de la copia.

**Empezar de cero.** Cierra la aplicación y borra `tourneymanager.db`. La próxima vez que se abra se crea una base nueva con los datos de ejemplo.

**Desinstalar.** Configuración → Aplicaciones → TourneyManager 1.0.0 → Desinstalar (o el desinstalador de la carpeta de instalación). Se borra el programa de `C:\Program Files\TourneyManager`, el acceso del menú Inicio y el del escritorio. La base de datos no se borra, porque está en la carpeta del usuario y no en la del programa: si se vuelve a instalar, los datos siguen ahí. Para eliminarla del todo hay que borrar a mano la carpeta `C:\Users\<usuario>\.tourneymanager`.

## Métodos de empaquetado comparados

| Método | Qué es | Ventajas | Inconvenientes | Cuándo conviene |
|---|---|---|---|---|
| JAR normal | El `.jar` que genera NetBeans con solo las clases del proyecto; las librerías van en la carpeta `lib` al lado. | Se genera solo con Clean and Build. Es pequeño. | Hay que entregar `lib` junto al JAR, con las rutas bien. Necesita Java instalado. | Para desarrollar y probar. |
| JAR con dependencias | Un único `.jar` con las clases del proyecto y las librerías (FlatLaf y SQLite) dentro, generado con el objetivo `-post-jar` de `build.xml`. | Un solo archivo, se ejecuta con `java -jar` o con doble clic. Es fácil de repartir. | Sigue necesitando Java 21 en el equipo. No crea entrada en el menú Inicio ni se puede desinstalar. | Para usuarios que ya tienen Java. |
| Imagen de aplicación | Una carpeta creada con `jpackage --type app-image`, con el lanzador `.exe`, la aplicación y un Java recortado. | No necesita Java instalado. Se puede ejecutar sin instalar. | Ocupa bastante más. Hay que copiar la carpeta entera. No crea accesos directos ni aparece en Aplicaciones. | Como paso previo al instalador, o para llevarla en un pendrive. |
| Instalador nativo | Un `.exe` hecho con Inno Setup a partir de la imagen de aplicación. | Instala en Archivos de programa, crea el menú Inicio y el icono, aparece en Aplicaciones para desinstalarlo y no necesita Java. | Pesa más (unos 30 MB). Sin firma digital, Windows avisa de que no conoce el editor. Hay que generarlo de nuevo con cada versión. | Para entregar la aplicación a usuarios finales en Windows. |

## Estructura del paquete de instalación

Esta es la imagen de aplicación que genera `jpackage` en `dist\imagen\TourneyManager` y que el instalador copia a `C:\Program Files\TourneyManager`. Contiene el lanzador `TourneyManager.exe` y dos carpetas, `app` y `runtime`.

![Contenido de la carpeta TourneyManager](capturas/comando_2.png)

- `TourneyManager.exe` (480.768 bytes): el lanzador. Es el archivo que se ejecuta y arranca la aplicación con el Java de `runtime`.
- `app\`: la aplicación. Contiene `TourneyManager-1.0.jar` (el JAR con las librerías dentro), `TourneyManager.cfg` (la configuración del lanzador: qué JAR y qué clase principal arrancar) y `.jpackage.xml` (datos que guarda jpackage).

  ![Contenido de la carpeta app](capturas/comando_1.png)

- `runtime\`: el Java recortado que se incluye. Tiene `bin`, `conf`, `legal`, `lib` y el archivo `release`. Es un Java recortado, con solo los módulos que necesita la aplicación y no el JDK completo.

  ![Contenido de la carpeta runtime](capturas/comando_3.png)

El instalador copia todo ese contenido a Archivos de programa y añade el acceso del menú Inicio, el del escritorio y la entrada para desinstalarlo. 