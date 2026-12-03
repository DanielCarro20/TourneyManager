# Registro de uso de IA (distribución, RA7)

Este registro recoge los usos de IA en la parte de distribución (B5).

## Daniel Carazo (DanielCarro20)

### 1. JAR único con las librerías (build.xml)

**Qué necesitaba.** El JAR que genera NetBeans (`dist/TourneyManager.jar`) solo funciona si tiene la carpeta `lib/` al lado. Necesitaba un único JAR que se pudiera ejecutar con `java -jar` desde cualquier carpeta.

**Qué se preguntó.** Cómo generar en un proyecto NetBeans con Ant un único JAR que lleve dentro FlatLaf y sqlite-jdbc. Conversación con Claude.

**Qué se usó.** El objetivo `-post-jar` de `build.xml`, tal cual quedó:

    <target name="-post-jar">
        <jar destfile="${dist.dir}/TourneyManager-1.0.jar" duplicate="preserve">
            <zipfileset src="${dist.jar}" excludes="META-INF/MANIFEST.MF"/>
            <zipfileset src="lib/flatlaf-3.7.2.jar" excludes="META-INF/MANIFEST.MF META-INF/*.SF META-INF/*.DSA META-INF/*.RSA"/>
            <zipfileset src="lib/sqlite-jdbc-3.54.1.0.jar" excludes="META-INF/MANIFEST.MF META-INF/*.SF META-INF/*.DSA META-INF/*.RSA"/>
            <manifest>
                <attribute name="Main-Class" value="${main.class}"/>
            </manifest>
        </jar>
    </target>

**Justificación.** `-post-jar` es un objetivo que Ant ejecuta solo después de crear el JAR normal, así que cada Clean and Build genera también `TourneyManager-1.0.jar`. Cada `zipfileset` copia dentro del nuevo JAR el contenido de otro JAR: el de la aplicación y los de las dos librerías. Con `excludes` se dejan fuera el manifiesto y las firmas de las librerías, que darían error al mezclarlos. `duplicate="preserve"` ignora los archivos repetidos. El `manifest` con `Main-Class` indica qué clase arranca (`Main`). Lo comprobé haciendo Clean and Build (BUILD SUCCESSFUL), copiando el JAR a una carpeta vacía sin `lib/` y ejecutando `java -jar TourneyManager-1.0.jar`: la aplicación se abrió con sus datos.


## MarcosDurán (WiizMark)

### 1. Imagen de aplicación con jpackage

**Qué necesitaba.** Un paquete de la aplicación que funcionara en un equipo sin Java instalado, con un Java incluido dentro.

**Qué se preguntó.** Le pedí a Claude los pasos de distribución que me faltaban (imagen de aplicación, instalador y Release) y me pasó la guía, de la que salió el comando.

**Qué se usó.** El comando de `jpackage`, tal cual lo ejecuté:

    jpackage --type app-image --name TourneyManager --app-version 1.0.0 --vendor "Daniel Carazo y WiizMark" --description "Gestor de torneos de eSports" --icon recursos\icono.ico --input dist\entrada --main-jar TourneyManager-1.0.jar --main-class es.izquierdofp.tourneymanager.Main --add-modules java.base,java.desktop,java.sql,java.logging --dest dist\imagen

**Justificación.** `--type app-image` crea una carpeta con la aplicación lista, sin instalador. `--name`, `--app-version`, `--vendor` y `--description` son el nombre, la versión 1.0.0, el autor y la descripción. `--icon` pone el icono al lanzador `.exe`. `--input` y `--main-jar` indican la carpeta y el JAR que lleva las librerías dentro, y `--main-class` la clase con el `main`. `--add-modules` fija los módulos de Java que se meten en el Java recortado: `java.desktop` para Swing, `java.sql` para la base de datos y `java.logging`. Si falta `java.sql`, la aplicación no puede abrir la base de datos. `--dest` es la carpeta de salida (`dist\imagen`). Lo comprobé abriendo `TourneyManager.exe` y mirando el contenido de la carpeta con `tree /F` y `dir` (`capturas/comando_1.png`, `comando_2.png` y `comando_3.png`).

### 2. Instalador con Inno Setup (instalador.iss)

**Qué necesitaba.** Un instalador de Windows que copie la aplicación a Archivos de programa, cree la entrada del menú Inicio y aparezca en Configuración → Aplicaciones para poder desinstalarla.

**Qué se preguntó.** Lo mismo: la guía que consulté a Claude a petición mía incluía el script de Inno Setup.

**Qué se usó.** El script `instalador.iss`, tal cual está en el repositorio:

    [Setup]
    AppId={{7C4F2A9E-5B31-4E8D-A6C0-2D91F3B8E745}
    AppName=TourneyManager
    AppVersion=1.0.0
    AppPublisher=Daniel Carazo y WiizMark
    DefaultDirName={autopf}\TourneyManager
    DefaultGroupName=TourneyManager
    SetupIconFile=recursos\icono.ico
    UninstallDisplayIcon={app}\TourneyManager.exe
    OutputDir=dist
    OutputBaseFilename=TourneyManager-1.0.0-setup
    Compression=lzma
    SolidCompression=yes
    WizardStyle=modern
    ArchitecturesInstallIn64BitMode=x64compatible

    [Languages]
    Name: "spanish"; MessagesFile: "compiler:Languages\Spanish.isl"

    [Tasks]
    Name: "desktopicon"; Description: "Crear un icono en el escritorio"

    [Files]
    Source: "dist\imagen\TourneyManager\*"; DestDir: "{app}"; Flags: recursesubdirs ignoreversion

    [Icons]
    Name: "{group}\TourneyManager"; Filename: "{app}\TourneyManager.exe"
    Name: "{autodesktop}\TourneyManager"; Filename: "{app}\TourneyManager.exe"; Tasks: desktopicon

    [Run]
    Filename: "{app}\TourneyManager.exe"; Description: "Abrir TourneyManager"; Flags: nowait postinstall skipifsilent

**Justificación.** `[Setup]` define la identidad del programa: con `AppId` Windows lo reconoce y lo muestra en Aplicaciones para desinstalarlo, y `AppName`, `AppVersion` y `AppPublisher` son el nombre, la versión 1.0.0 y el autor. `DefaultDirName={autopf}` instala en Archivos de programa. `SetupIconFile` y `UninstallDisplayIcon` ponen el icono al instalador y al programa. `OutputDir` y `OutputBaseFilename` dejan el instalador en `dist\TourneyManager-1.0.0-setup.exe`. `[Languages]` pone el asistente en español. `[Tasks]` ofrece crear el icono en el escritorio. `[Files]` copia toda la imagen de aplicación (el `.exe`, `app` y `runtime`) a la carpeta de instalación. `[Icons]` crea la entrada del menú Inicio y, si se marca la tarea, la del escritorio. `[Run]` añade la casilla de abrir la aplicación al terminar. Lo comprobé compilando el script con Inno Setup, instalando en un Windows 10 sin Java, abriendo la aplicación y viéndola en Configuración → Aplicaciones (`capturas/asistente_1.png` a `asistente_6.png`, `instalada_abierta.png` y `configuracion_apps.png`).
