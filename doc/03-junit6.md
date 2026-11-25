# JUnit 6

Este documento recorre lo mismo que `02-junit5.md`, pero en la línea actual de JUnit, la 6.x. Sirve para dos cosas: saber qué cambiaría en el proyecto si algún día se migra, y tener a mano lo que ya no funciona igual.

Aviso sobre la etiqueta "LTS": la documentación oficial de JUnit no publica versiones marcadas como LTS. Lo que existe es la línea 6.x, actual, y la 5.x, en mantenimiento. La última versión publicada de la 6.x es la **6.1.3, del 7 de agosto de 2026**.

## 1. Línea temporal de la 6.x

**Tabla 1.1**

| Versión | Fecha | Qué trae |
|---|---|---|
| 6.0.0 | 30 de septiembre de 2025 | El salto: Java 17, versión única y limpieza de APIs |
| 6.0.1, 6.0.2, 6.0.3 | Hasta el 15 de febrero de 2026 | Correcciones |
| 6.1.0 | 19 de mayo de 2026 | Extensiones nuevas y mejoras de parametrizados |
| 6.1.1 | 28 de junio de 2026 | Correcciones |
| 6.1.2 | 12 de julio de 2026 | Correcciones |
| 6.1.3 | 7 de agosto de 2026 | Corrección de metadatos de alcanzabilidad para `junit-platform-engine`, para restaurar la compatibilidad con GraalVM 25 |

En paralelo, la 5.x siguió recibiendo arreglos. La 5.14.2, la que usa este proyecto, es del 6 de enero de 2026. El compromiso que dejó escrito el equipo al decidir el salto de baseline fue mantener la última 5.x al menos un año, con backport de parches de seguridad y de errores importantes.

## 2. Qué cambia al pasar de 5 a 6

### 2.1 Requisitos

**Tabla 2.1**

| Requisito | JUnit 5.14.2 | JUnit 6.1.3 |
|---|---|---|
| Java en tiempo de ejecución | 8 o superior | 17 o superior |
| Kotlin | 1.6 o superior | 2.2 según las notas de la 6.0.0, 2.1 según la guía de actualización |
| Maven Surefire y Failsafe | Cualquiera | 3.0.0 o superior |

Este proyecto compila con `maven.compiler.release` 21 y usa Surefire y Failsafe 3.5.2, así que cumpliría los tres requisitos sin tocar nada.

### 2.2 El `pom.xml` equivalente

Las coordenadas no cambian de nombre, solo de número. Basta con subir la versión del BOM.

```xml
<properties>
    <junit.version>6.1.3</junit.version>
</properties>

<dependencyManagement>
    <dependencies>
        <dependency>
            <groupId>org.junit</groupId>
            <artifactId>junit-bom</artifactId>
            <version>${junit.version}</version>
            <type>pom</type>
            <scope>import</scope>
        </dependency>
    </dependencies>
</dependencyManagement>
```

**Tabla 2.2**

| Artefacto que usa el proyecto | ¿Existe en 6.1.3? |
|---|---|
| `org.junit:junit-bom` | Sí |
| `org.junit.jupiter:junit-jupiter-api` | Sí |
| `org.junit.jupiter:junit-jupiter-params` | Sí |
| `org.junit.jupiter:junit-jupiter-engine` | Sí |
| `org.junit.platform:junit-platform-suite` | Sí |

### 2.3 Módulos que desaparecen

**Tabla 2.3**

| Módulo | Qué pasa con él |
|---|---|
| `junit-platform-runner` | Eliminado sin reemplazo. Era el runner `JUnitPlatform` para ejecutar la Platform desde JUnit 4 |
| `junit-platform-jfr` | Eliminado, su funcionalidad está ahora dentro de `junit-platform-launcher` |
| `junit-platform-suite-commons` | Eliminado, su funcionalidad está ahora dentro de `junit-platform-suite` |
| `junit-jupiter-migrationsupport` | Sigue existiendo pero queda deprecado, con la intención de eliminarlo en la siguiente versión mayor |
| Motor Vintage | Deprecado. Al encontrar una clase de test de JUnit 4 emite un discovery issue de nivel INFO |

## 3. Anotaciones en JUnit 6

Las anotaciones del paquete `org.junit.jupiter.api` siguen siendo las mismas que en la tabla de `02-junit5.md`, con los mismos nombres y los mismos paquetes. Lo que cambia es lo siguiente.

### 3.1 Anotaciones nuevas en la 6.1.0

**Tabla 3.1**

| Anotación | Qué hace |
|---|---|
| `@DefaultLocale` | Fija el `Locale` por defecto durante el test. Viene de la extensión `DefaultLocaleExtension` de JUnit Pioneer |
| `@DefaultTimeZone` | Fija la zona horaria por defecto durante el test. Viene de `DefaultTimeZoneExtension` de JUnit Pioneer |

También se incorporó la extensión de propiedades de sistema de JUnit Pioneer, aunque las notas de la versión no dan el nombre de su anotación.

### 3.2 Anotaciones que cambian de comportamiento

**Tabla 3.2**

| Anotación | Cambio |
|---|---|
| `@TempDir` | Admite una estrategia de borrado configurable, que puede ignorar los fallos al borrar |
| `@EmptySource` | Nuevo atributo `type` y soporte para `Iterable`, `Iterator` y `ListIterator` |
| `@CsvFileSource` | Desaparece el atributo `lineSeparator`, el separador de línea se detecta solo |
| `@CsvSource` y `@CsvFileSource` | Pasan de univocity-parsers a FastCSV, así que los mensajes y las causas de error con entradas mal formadas pueden cambiar. Ya no se admiten caracteres extra después de una comilla de cierre |
| `@TestMethodOrder` y `@TestClassOrder` | Ahora se heredan de forma recursiva en las clases `@Nested` |
| `@EnabledOnJre` y `@DisabledOnJre` | Las constantes `JRE.JAVA_8` a `JRE.JAVA_16` quedan deprecadas, porque ya no se pueden dar en tiempo de ejecución |
| `@EnabledForJreRange` y `@DisabledForJreRange` | El mínimo por defecto pasa a `JAVA_17`, de modo que un `minVersion = 17` explícito sobra y hay que quitarlo |

En la 6.1.0, además, `JRE.OTHER` queda deprecado en favor de los atributos `int` e `int[]` de esas cuatro anotaciones, y aparece la constante `JRE.JAVA_27`.

## 4. APIs eliminadas que conviene conocer

La regla que siguió el equipo fue eliminar solo lo que llevaba deprecado más de dos años. Estas son las que más se notan al migrar un proyecto normal.

**Tabla 4.1**

| API eliminada | Alternativa |
|---|---|
| `MethodOrderer.Alphanumeric` | Usar otro `MethodOrderer`, por ejemplo con `@Order` |
| `ExtensionContext.Store.getOrComputeIfAbsent(...)` | `computeIfAbsent(...)`, que además devuelve tipos no nulos |
| `NamespacedHierarchicalStore.getOrComputeIfAbsent(...)` | `computeIfAbsent(...)` |
| `ReflectionSupport.loadClass(String)` | Eliminado |
| `@UseTechnicalNames` en suites | Eliminado |
| Propiedad `junit.jupiter.tempdir.scope` | Eliminada |
| Propiedad `junit.platform.reflection.search.useLegacySemantics` | Eliminada, ahora siempre se aplican las reglas de visibilidad y sobrescritura de Java |

Las dos primeras son las únicas que suelen aparecer en código de usuario. El resto afecta sobre todo a quien escribe extensiones.

## 5. Novedades útiles del motor

**Tabla 5.1**

| Novedad | Para qué sirve |
|---|---|
| `CancellationToken` | Permite cancelar una ejecución en curso, y se propaga a los motores a través de `LauncherExecutionRequest` |
| `--fail-fast` en el `ConsoleLauncher` | Detiene la ejecución al primer fallo |
| `MethodOrderer.Default` y `ClassOrderer.Default` | Restauran el orden por defecto en una clase anidada que heredaría otro orden |
| Poda de trazas | Las trazas de pila se recortan hasta el método de test o de ciclo de vida, así que el error se lee mucho mejor |
| Nombres legibles | Los caracteres de control no imprimibles se muestran como `<LF>` y similares, y los nombres de los tests parametrizados usan `name = value` con el texto entrecomillado |
| `Arguments` como `@FunctionalInterface` | Permite escribir los argumentos de un parametrizado con una lambda |
| `suspend` de Kotlin | Se puede aplicar a métodos de test y de ciclo de vida |

## 6. Si este proyecto se migrara a JUnit 6

Pasos, en orden:

**Tabla 6.1**

| Paso | Qué hacer |
|---|---|
| 1 | Subir `junit.version` a `6.1.3` en el `pom.xml`. El resto de coordenadas se queda igual |
| 2 | Comprobar que no se usa ninguna de las APIs eliminadas de la tabla anterior. En el esqueleto actual no hay ninguna |
| 3 | Revisar las dependencias de terceros que se apoyan en la JUnit Platform: Mockito, Cucumber y Testcontainers |
| 4 | Ejecutar `mvn clean verify` y revisar los avisos nuevos de nulabilidad que marque el IDE por las anotaciones JSpecify |

### 6.1 Estado del ecosistema del taller

Este apartado es el que hay que mirar con más cuidado, porque depende de terceros y cambia rápido.

**Tabla 6.2**

| Librería | Estado respecto a JUnit 6 | Nivel de confianza |
|---|---|---|
| Cucumber | La versión 8.0.0, del 24 de septiembre de 2026, fija la baseline en Java 17 y usa JUnit Platform 6.1.2. En esa misma versión se deprecan `cucumber-junit` y `cucumber-testng` en favor de `cucumber-junit-platform-engine` | Verificado en el changelog oficial del proyecto |
| Mockito | No consta una versión con soporte declarado a JUnit 6. Hay trabajo en marcha en el repositorio (incidencia 3779 y pull request 3781) y, según terceros, la combinación funciona en la práctica porque las APIs de extensión que usa Mockito son compatibles | Sin verificar en fuente primaria, solo a través de resultados de búsqueda |
| Testcontainers | No consta un anuncio oficial de soporte a JUnit 6 | Sin verificar en fuente primaria, solo a través de resultados de búsqueda |

Dicho de otra forma: para el entregable del taller no hay ningún motivo para migrar, y hacerlo metería una variable de riesgo en Mockito y Testcontainers que no aporta nada a la nota. La migración tiene sentido en un proyecto real cuando esas dos librerías publiquen soporte explícito.
