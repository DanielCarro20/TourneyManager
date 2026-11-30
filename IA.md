\# Registro de uso de IA (distribución, RA7)



Este registro recoge los usos de IA en la parte de distribución (B5).



\## Daniel Carazo (DanielCarro20)



\### 1. JAR único con las librerías (build.xml)



\*\*Qué necesitaba.\*\* El JAR que genera NetBeans (`dist/TourneyManager.jar`) solo funciona si tiene la carpeta `lib/` al lado. Necesitaba un único JAR que se pudiera ejecutar con `java -jar` desde cualquier carpeta.



\*\*Qué se preguntó.\*\* Cómo generar en un proyecto NetBeans con Ant un único JAR que lleve dentro FlatLaf y sqlite-jdbc. Conversación con Claude.



\*\*Qué se usó.\*\* El objetivo `-post-jar` de `build.xml`, tal cual quedó:



&#x20;   <target name="-post-jar">

&#x20;       <jar destfile="${dist.dir}/TourneyManager-1.0.jar" duplicate="preserve">

&#x20;           <zipfileset src="${dist.jar}" excludes="META-INF/MANIFEST.MF"/>

&#x20;           <zipfileset src="lib/flatlaf-3.7.2.jar" excludes="META-INF/MANIFEST.MF META-INF/\*.SF META-INF/\*.DSA META-INF/\*.RSA"/>

&#x20;           <zipfileset src="lib/sqlite-jdbc-3.54.1.0.jar" excludes="META-INF/MANIFEST.MF META-INF/\*.SF META-INF/\*.DSA META-INF/\*.RSA"/>

&#x20;           <manifest>

&#x20;               <attribute name="Main-Class" value="${main.class}"/>

&#x20;           </manifest>

&#x20;       </jar>

&#x20;   </target>



\*\*Justificación.\*\* `-post-jar` es un objetivo que Ant ejecuta solo después de crear el JAR normal, así que cada Clean and Build genera también `TourneyManager-1.0.jar`. Cada `zipfileset` copia dentro del nuevo JAR el contenido de otro JAR: el de la aplicación y los de las dos librerías. Con `excludes` se dejan fuera el manifiesto y las firmas de las librerías, que darían error al mezclarlos. `duplicate="preserve"` ignora los archivos repetidos. El `manifest` con `Main-Class` indica qué clase arranca (`Main`). Lo comprobé haciendo Clean and Build (BUILD SUCCESSFUL), copiando el JAR a una carpeta vacía sin `lib/` y ejecutando `java -jar TourneyManager-1.0.jar`: la aplicación se abrió con sus datos.

