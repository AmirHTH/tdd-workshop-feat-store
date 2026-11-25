# JUnit 5 (Jupiter)

JUnit es el motor sobre el que se apoya todo lo demás del taller. Este documento cubre la versión que usa el proyecto, JUnit 5.14.2, y empieza comparándola con JUnit 6, que es la línea actual del producto. El recorrido equivalente en JUnit 6 está en `03-junit6.md`.

## 1. JUnit 5 frente a JUnit 6

Antes de nada, una aclaración sobre el nombre: en la documentación oficial de JUnit no se usa la etiqueta "LTS". Lo que hay es una línea actual, la 6.x, cuya última versión publicada es la 6.1.3 del 7 de agosto de 2026, y la línea 5.x, que quedó en mantenimiento cuando salió JUnit 6.0.0 el 30 de septiembre de 2025. Este proyecto va en 5.14.2, que es la última 5.x publicada en el momento de montar el taller.

**Tabla 1.1**

| | JUnit 5 (5.14.2) | JUnit 6 (6.1.3) |
|---|---|---|
| Java mínimo | 8 | 17 |
| Kotlin mínimo | 1.6 | 2.2 según las notas de la 6.0.0, 2.1 según la guía de actualización del wiki |
| Numeración de los módulos | Platform 1.x, Jupiter 5.x y Vintage 5.x por separado | Un único número de versión para Platform, Jupiter y Vintage |
| Coordenada del BOM | `org.junit:junit-bom:5.14.2` | `org.junit:junit-bom:6.1.3` |
| Nulabilidad en la API | Sin anotaciones de nulabilidad | Todos los módulos usan anotaciones JSpecify |
| Motor Vintage (tests JUnit 4) | Soportado | Deprecado, avisa con un discovery issue de nivel INFO |
| Parser de CSV | univocity-parsers | FastCSV |
| Surefire y Failsafe | Soporta versiones anteriores a la 3.0.0 | Exige 3.0.0 o superior |
| Paquetes y modelo de extensión | `org.junit.jupiter.api`, `@ExtendWith`, `Extension` | Los mismos |

La tabla anterior recoge lo estructural. Las mejoras concretas que trae la 6 van en el siguiente apartado.

### 1.1 Qué mejora JUnit 6 respecto a la 5

Novedades de la 6.0.0 (30 de septiembre de 2025):

**Tabla 1.2**

| Área | Mejora |
|---|---|
| Base técnica | Java 17 como mínimo, lo que permite a JUnit usar el lenguaje moderno y alinearse con el resto del ecosistema |
| Versionado | Platform, Jupiter y Vintage comparten número de versión, así que desaparece la confusión entre `1.x` y `5.x` en el mismo proyecto |
| Seguridad frente a nulos | Anotaciones JSpecify en todos los módulos, de forma que el IDE avisa de qué parámetros y retornos pueden ser `null` |
| Orden de ejecución | Las clases `@Nested` de una misma clase contenedora se ordenan de forma determinista, y `@TestMethodOrder` y `@TestClassOrder` se heredan de forma recursiva en las clases anidadas |
| Orden de ejecución | Nuevos `MethodOrderer.Default` y `ClassOrderer.Default` para restaurar el orden por defecto en una clase anidada |
| Parametrizados | `@CsvSource` y `@CsvFileSource` pasan a FastCSV, el separador de línea se detecta solo y desaparece el atributo `lineSeparator` |
| Nombres para mostrar | Los caracteres de control no imprimibles se sustituyen por formas visibles, por ejemplo `<LF>`, y los nombres de los parametrizados usan el formato `name = value` entrecomillando el texto |
| Trazas | Las trazas de pila se podan hasta el método de test o de ciclo de vida |
| Ejecución | Nuevo `CancellationToken` para cancelar una ejecución, y opción `--fail-fast` en el `ConsoleLauncher` |
| Kotlin | El modificador `suspend` se puede usar en métodos de test y de ciclo de vida |
| Limpieza | Se eliminan APIs deprecadas desde hace más de dos años, y los módulos `junit-platform-runner` y `junit-platform-jfr` (su funcionalidad pasa a `junit-platform-launcher`) |

Novedades de la 6.1.0 (19 de mayo de 2026):

**Tabla 1.3**

| Novedad | Qué aporta |
|---|---|
| `@DefaultLocale` y `@DefaultTimeZone` | Extensiones que vienen de JUnit Pioneer y ahora son nativas |
| Extensión de propiedades de sistema | También importada de JUnit Pioneer |
| `@TempDir` | Admite una estrategia de borrado configurable, que puede ignorar los fallos al borrar |
| `@EmptySource` | Nuevo atributo `type` y soporte de `Iterable`, `Iterator` y `ListIterator` |
| Módulo `org.junit.start` | Pensado para ficheros fuente compactos |
| `org.junit.jupiter.api.Constants` | Clase nueva de constantes, que deja deprecada `org.junit.jupiter.engine.Constants` |
| `JRE.JAVA_27` | Nueva constante de versión de Java |

### 1.2 Por qué este proyecto va en JUnit 5

El `pom.xml` fija `junit.version` en `5.14.2` y el enunciado del taller pide expresamente tests con JUnit 5. No hay nada que cambiar. Dicho esto, conviene saber que el proyecto compila con `maven.compiler.release` 21, así que el requisito de Java 17 de JUnit 6 ya estaría cubierto si algún día se quisiera migrar. El resto del ecosistema es el que marca el ritmo, y eso se detalla en `03-junit6.md`.

## 2. Qué es JUnit 5 y de qué partes se compone

El taller lo define como un conjunto de librerías que ayudan en el desarrollo de pruebas, donde mediante anotaciones se dota de comportamiento a la batería de pruebas.

**Tabla 2.1**

| Pieza | Qué hace | Versión en este proyecto |
|---|---|---|
| JUnit Platform | La base sobre la que corren los motores de test, y por la que entran Maven, Gradle y los IDE | 1.14.2, la que trae el BOM 5.14.2 |
| JUnit Jupiter | El modelo de programación que se usa al escribir tests: anotaciones, aserciones y extensiones | 5.14.2 |
| JUnit Vintage | Motor para ejecutar tests de JUnit 3 y 4 sobre la Platform | No se usa en este proyecto |

### 2.1 Dependencias declaradas en el `pom.xml`

**Tabla 2.2**

| Artefacto | Para qué está |
|---|---|
| `org.junit:junit-bom` (import, 5.14.2) | Fija de una vez la versión de todos los módulos de JUnit |
| `org.junit.jupiter:junit-jupiter-api` | La API con la que se escriben los tests |
| `org.junit.jupiter:junit-jupiter-params` | Tests parametrizados |
| `org.junit.jupiter:junit-jupiter-engine` | El motor que los ejecuta |
| `org.junit.platform:junit-platform-suite` | Suites declarativas, que aquí sirven para lanzar Cucumber |

## 3. Tabla resumen de las anotaciones de JUnit

Esta es la tabla que pide el entregable: todas las anotaciones del paquete `org.junit.jupiter.api`, tal y como las lista la guía oficial de la versión 5.14.2. Salvo que se indique otra cosa, todas están en ese paquete, dentro del módulo `junit-jupiter-api`.

**Tabla 3.1**

| Anotación | Qué hace |
|---|---|
| `@Test` | Marca un método como método de test. A diferencia del `@Test` de JUnit 4, no declara atributos |
| `@ParameterizedTest` | Marca un método como test parametrizado |
| `@RepeatedTest` | Marca un método como plantilla de un test repetido |
| `@TestFactory` | Marca un método como factoría de tests dinámicos |
| `@TestTemplate` | Marca un método como plantilla de caso de test, invocado tantas veces como contextos devuelvan los proveedores registrados |
| `@TestClassOrder` | Configura el orden de ejecución de las clases `@Nested` de la clase anotada. Se hereda |
| `@TestMethodOrder` | Configura el orden de ejecución de los métodos de test de la clase anotada, equivalente al `@FixMethodOrder` de JUnit 4. Se hereda |
| `@TestInstance` | Configura el ciclo de vida de la instancia de test de la clase anotada. Se hereda |
| `@DisplayName` | Declara un nombre personalizado para la clase o el método de test. No se hereda |
| `@DisplayNameGeneration` | Declara un generador de nombres para la clase de test. Se hereda |
| `@BeforeEach` | El método se ejecuta antes de cada `@Test`, `@RepeatedTest`, `@ParameterizedTest` o `@TestFactory` de la clase, equivalente al `@Before` de JUnit 4 |
| `@AfterEach` | El método se ejecuta después de cada uno de esos métodos, equivalente al `@After` de JUnit 4 |
| `@BeforeAll` | El método se ejecuta una vez antes de todos ellos, equivalente al `@BeforeClass` de JUnit 4. Debe ser `static` salvo que se use el ciclo de vida "per-class" |
| `@AfterAll` | El método se ejecuta una vez después de todos ellos, equivalente al `@AfterClass` de JUnit 4. Debe ser `static` salvo que se use el ciclo de vida "per-class" |
| `@ParameterizedClass` | Marca la clase anotada como clase parametrizada. Se hereda |
| `@BeforeParameterizedClassInvocation` | El método se ejecuta una vez antes de cada invocación de una clase parametrizada |
| `@AfterParameterizedClassInvocation` | El método se ejecuta una vez después de cada invocación de una clase parametrizada |
| `@ClassTemplate` | Marca la clase como plantilla de clase de test, ejecutada varias veces según los contextos de invocación |
| `@Nested` | Marca la clase como clase de test anidada no estática |
| `@Tag` | Declara etiquetas para filtrar tests, a nivel de clase o de método. Equivale a los grupos de TestNG o a las categorías de JUnit 4 |
| `@Disabled` | Deshabilita una clase o un método de test, equivalente al `@Ignore` de JUnit 4. No se hereda |
| `@AutoClose` | El campo anotado es un recurso que se cierra automáticamente al terminar la ejecución |
| `@Timeout` | Hace fallar un test, factoría, plantilla o método de ciclo de vida si su ejecución supera una duración dada. Se hereda |
| `@TempDir` | Inyecta un directorio temporal en un campo, constructor, método de ciclo de vida o método de test. Está en `org.junit.jupiter.api.io` |
| `@ExtendWith` | Registra extensiones de forma declarativa. Se hereda |
| `@RegisterExtension` | Registra extensiones de forma programática, mediante campos. Se hereda |

### 3.1 Anotaciones de las que habla el taller

De la tabla anterior, estas son las que aparecen explícitamente en las diapositivas, con el ejemplo literal que las acompaña.

**Tabla 3.2**

| Anotación | Diapositiva | Ejemplo del taller |
|---|---|---|
| `@Test` | 41 y 43 | `@Test void myRandomTest() { }` en `RandomTest.java` |
| `@BeforeEach` y `@BeforeAll` | 41 y 44 | `@BeforeAll static void setUpEnvironment()` y `@BeforeEach void setUpTest()` en `TestSetup.java` |
| `@AfterEach` y `@AfterAll` | 41 y 45 | `@AfterAll static void cleanEnvironment()` y `@AfterEach void cleanTest()` en `TestCleanup.java` |
| `@Timeout` | 41 y 46 | Tabla de equivalencias entre el valor del parámetro y la anotación |
| `@Disabled` | 41 y 48 | `@Disabled("my optional reason")` en `DisabledTest.java` |
| `@ParameterizedTest` con `@ValueSource` | 52 | `ValueSourceTest.java` |
| `@ParameterizedTest` con `@MethodSource` | 53 | `MethodSourceTest.java` |

### 3.2 Orden de ejecución del ciclo de vida

**Tabla 3.3**

| Momento | Anotación | Frecuencia |
|---|---|---|
| 1 | `@BeforeAll` | Una vez antes de toda la clase, el método es `static` |
| 2 | `@BeforeEach` | Antes de cada test |
| 3 | `@Test` | El test |
| 4 | `@AfterEach` | Después de cada test |
| 5 | `@AfterAll` | Una vez al terminar la clase, el método es `static` |

```java
@BeforeAll
static void setUpEnvironment(){
    // global initialization before execution
}

@BeforeEach
void setUpTest(){
    // test initialization stuff for test cases
}
```

### 3.3 Valores de `@Timeout`

La tabla de equivalencias de la diapositiva 46, tal cual.

**Tabla 3.4**

| Valor del parámetro | Anotación equivalente |
|---|---|
| `42` | `@Timeout(42)` |
| `42 ns` | `@Timeout(value = 42, unit = NANOSECONDS)` |
| `42 µs` | `@Timeout(value = 42, unit = MICROSECONDS)` |
| `42 ms` | `@Timeout(value = 42, unit = MILLISECONDS)` |
| `42 s` | `@Timeout(value = 42, unit = SECONDS)` |
| `42 m` | `@Timeout(value = 42, unit = MINUTES)` |
| `42 h` | `@Timeout(value = 42, unit = HOURS)` |
| `42 d` | `@Timeout(value = 42, unit = DAYS)` |

## 4. Anotaciones condicionales

Sirven para activar o desactivar tests según el entorno. No salen en el taller, pero completan la tabla de anotaciones y están en `org.junit.jupiter.api.condition`.

**Tabla 4.1**

| Anotación | Condición |
|---|---|
| `@EnabledOnOs` y `@DisabledOnOs` | Sistema operativo y arquitectura |
| `@EnabledOnJre` y `@DisabledOnJre` | Versión concreta del JRE |
| `@EnabledForJreRange` y `@DisabledForJreRange` | Rango de versiones del JRE |
| `@EnabledInNativeImage` y `@DisabledInNativeImage` | Ejecución dentro de una imagen nativa de GraalVM |
| `@EnabledIfSystemProperty` y `@DisabledIfSystemProperty` | Valor de una propiedad de sistema |
| `@EnabledIfEnvironmentVariable` y `@DisabledIfEnvironmentVariable` | Valor de una variable de entorno |
| `@EnabledIf` y `@DisabledIf` | Un método propio que devuelve un booleano |

## 5. Tests parametrizados

El taller los presenta como la forma de ejecutar el mismo test con distintas entradas, y el esqueleto del entregable los sugiere para el caso de los precios no válidos.

### 5.1 Fuentes de argumentos

**Tabla 5.1**

| Anotación | De dónde saca los valores |
|---|---|
| `@ValueSource` | Un array de literales del mismo tipo |
| `@NullSource` | Un único argumento `null` |
| `@EmptySource` | Un único argumento vacío |
| `@NullAndEmptySource` | Combina las dos anteriores |
| `@EnumSource` | Las constantes de un enumerado |
| `@MethodSource` | Un método factoría que devuelve un `Stream`, una colección o similar |
| `@FieldSource` | Un campo que contiene los argumentos |
| `@CsvSource` | Valores en línea en formato CSV |
| `@CsvFileSource` | Un fichero CSV del classpath o del sistema de ficheros |
| `@ArgumentsSource` | Un proveedor propio que implementa `ArgumentsProvider` |

Hay además tres anotaciones de apoyo: `@ConvertWith` para una conversión explícita del argumento, `@AggregateWith` para agregar varios argumentos en un objeto y `@JavaTimeConversionPattern` para los tipos de fecha y hora.

### 5.2 Ejemplos del taller

`@ValueSource`, de la diapositiva 52:

```java
@ParameterizedTest(name = "{0} is a valid number")
@ValueSource(strings = {"1", "2", "3"})
void checkNumbers(String textToCheck) {
    assertDoesNotThrow( () -> Integer.parseInt(textToCheck));
}
```

`@MethodSource`, de la diapositiva 53:

```java
static Stream<Integer> myMethodSource() {
    return Stream.of(1, 2, 3, 4, 5);
}

@ParameterizedTest
@MethodSource("myMethodSource")
void testSquareFunction(int input) {
    int expected = input * input;
    assertEquals(expected, square(input));
}

private int square(int n) {
    return n * n;
}
```

## 6. Aserciones

Todos los métodos estáticos de `org.junit.jupiter.api.Assertions` en la versión 5.14.2, agrupados por lo que comprueban.

**Tabla 6.1**

| Método | Qué comprueba |
|---|---|
| `assertEquals` y `assertNotEquals` | Igualdad o desigualdad entre el valor esperado y el obtenido |
| `assertSame` y `assertNotSame` | Que sean o no la misma referencia |
| `assertTrue` y `assertFalse` | Una condición booleana |
| `assertNull` y `assertNotNull` | Que el valor sea o no `null` |
| `assertThrows` | Que el bloque lance la excepción esperada, y devuelve la excepción para seguir comprobando |
| `assertThrowsExactly` | Igual, pero exigiendo exactamente ese tipo y no una subclase |
| `assertDoesNotThrow` | Que el bloque no lance ninguna excepción |
| `assertTimeout` | Que la ejecución termine dentro de una duración, dejándola acabar |
| `assertTimeoutPreemptively` | Igual, pero abortando la ejecución al cumplirse el plazo |
| `assertArrayEquals` | Igualdad entre arrays |
| `assertIterableEquals` | Igualdad entre iterables |
| `assertLinesMatch` | Que una lista de líneas case con una lista de patrones |
| `assertInstanceOf` | Que el objeto sea de un tipo determinado |
| `assertAll` | Agrupa varias aserciones y las ejecuta todas, informando de todos los fallos juntos |
| `fail` | Hace fallar el test sin más |

### 6.1 Ejemplos del taller

```java
// assertEquals, diapositiva 50
assertEquals("Oviedo, Asturias", direction);

// assertFalse, diapositiva 51
assertFalse(direction.isEmpty());

// assertThrows, diapositiva 49
assertThrows(NullPointerException.class, () -> {
    System.out.print("testing exceptions!");
    throw new NullPointerException();
});

// assertTimeout, diapositiva 47
assertTimeout(Duration.ofMillis(500), ()-> school.getDirection());
```

En el entregable, `assertThrows` es la pieza clave: devuelve la excepción, así que permite comprobar también el mensaje, que es justo lo que piden los requisitos de usuarios y pedidos.

## 7. Suites de la Platform

El proyecto usa el módulo `junit-platform-suite` para lanzar Cucumber desde JUnit. Estas son las anotaciones del paquete `org.junit.platform.suite.api`.

**Tabla 7.1**

| Anotación | Qué hace |
|---|---|
| `@Suite` | Marca la clase como suite de test de la JUnit Platform |
| `@SuiteDisplayName` | Nombre para mostrar de la suite |
| `@BeforeSuite` y `@AfterSuite` | Métodos que se ejecutan antes y después de todos los tests de la suite |
| `@SelectPackages` y `@ExcludePackages` | Paquetes a incluir o excluir |
| `@SelectClasses` | Clases concretas a seleccionar |
| `@SelectClasspathResource` | Recurso del classpath a seleccionar, repetible |
| `@SelectDirectories` | Directorios a seleccionar |
| `@SelectFile` | Fichero a seleccionar, repetible |
| `@SelectMethod` | Método a seleccionar, repetible |
| `@SelectModules` | Módulos a seleccionar |
| `@SelectUris` | URIs a seleccionar |
| `@Select` | Selección genérica mediante identificadores de selector con prefijo, repetible |
| `@IncludeEngines` y `@ExcludeEngines` | Identificadores de los motores de test a incluir o excluir |
| `@IncludeTags` y `@ExcludeTags` | Etiquetas o expresiones de etiquetas |
| `@IncludeClassNamePatterns` y `@ExcludeClassNamePatterns` | Expresiones regulares contra el nombre cualificado de la clase |
| `@ConfigurationParameter` | Par clave y valor de configuración añadido a la petición de descubrimiento, repetible |
| `@ConfigurationParametersResource` | Fichero de propiedades del classpath con configuración, repetible |
| `@DisableParentConfigurationParameters` | Desactiva los parámetros de configuración heredados |

Así es como las usa el runner de Cucumber del esqueleto, en `src/test/java/org/kata/store/cucumber/RunCucumberTest.java`:

```java
@Suite(failIfNoTests = false)
@IncludeEngines("cucumber")
@SelectPackages("features")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "org.kata.store.cucumber")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty")
@ConfigurationParameter(key = PLUGIN_PUBLISH_QUIET_PROPERTY_NAME, value = "true")
public class RunCucumberTest {
}
```

## 8. Qué ejecuta cada comando

El proyecto distingue tests unitarios de pruebas de integración por el nombre de la clase, que es lo que separa a Surefire de Failsafe.

**Tabla 8.1**

| Comando | Plugin | Clases que ejecuta |
|---|---|---|
| `mvn test` | `maven-surefire-plugin` 3.5.2 | Las que terminan en `Test`, más los escenarios de Cucumber |
| `mvn verify` | `maven-surefire-plugin` y después `maven-failsafe-plugin` 3.5.2 | Lo anterior y además las que terminan en `IT`, como `OrderRegistryIT` |

## 9. Convenciones de test del taller

**Tabla 9.1**

| Regla | Detalle |
|---|---|
| Patrón AAA | Comentarios `// Arrange`, `// Act` y `// Assert` dentro del test |
| Un comportamiento por test | Nada de varios asserts que comprueben cosas distintas |
| Nombres descriptivos | Estilo `shouldStartInDraftStatus`, que explican el comportamiento esperado |
| Principios FIRST | Rápido, independiente, repetible, auto evaluable y oportuno |
| Casos límite | Precio 0, precio negativo, usuario inexistente, transiciones de estado inválidas |
