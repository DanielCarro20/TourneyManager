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