# Cucumber

Cucumber es la parte funcional del taller: los requisitos se escriben en lenguaje natural con Gherkin y Cucumber los ejecuta como tests. En el entregable es un extra opcional que suma 0,5 puntos.

## 1. La idea

**Tabla 1.1**

| Pregunta | Respuesta del taller |
|---|---|
| Qué es | Escribimos los requisitos en lenguaje natural (Gherkin) y Cucumber los ejecuta como tests |
| Por qué | Negocio, QA y desarrollo leen el mismo documento, el requisito y el test no se desincronizan, y obliga a pensar ejemplos concretos antes de programar |
| Cuidado con | "Cucumber no arregla un requisito mal entendido: solo lo hace visible" |

Y la comparación con JUnit, que el taller deja clara para que no se confundan los papeles.

**Tabla 1.2**

| JUnit: tests unitarios | Cucumber: tests funcionales |
|---|---|
| Prueban una clase o un método | Prueban un comportamiento que el negocio reconoce |
| Los lee el equipo de desarrollo | Los puede leer cualquiera del equipo |
| Muy rápidos, se escriben muchos | Más lentos, pocos escenarios clave |

No se sustituyen: Cucumber dice qué debe pasar y JUnit cubre los detalles.

## 2. Gherkin

### 2.1 Cómo se lee un `.feature`

**Tabla 2.1**

| Palabra clave | Qué es, según el taller | Equivalencia con AAA |
|---|---|---|
| `Feature` | La funcionalidad | |
| `Scenario` | Un caso concreto | |
| `Given` | Estado inicial | Arrange |
| `When` | La acción | Act |
| `Then` | El resultado esperado | Assert |
| `And` | Repite el paso anterior | |

El mensaje clave que remata el apartado: Given, When y Then son AAA con otras palabras, y `Scenario Outline` es un test parametrizado.

### 2.2 El resto de palabras clave de Gherkin

No salen en el taller, pero están en la referencia oficial de Cucumber y conviene conocerlas.

**Tabla 2.2**

| Palabra clave | Qué hace |
|---|---|
| `Rule` | Representa una regla de negocio y agrupa los ejemplos que la ilustran |
| `Example` | Sinónimo de `Scenario` |
| `Background` | Pasos que se ejecutan antes de cada escenario de la feature o de la regla |
| `But` | Funciona como `And`, normalmente para un paso negativo o de contraste |
| `*` | Un asterisco puede sustituir a cualquier palabra clave de paso, útil en pasos que son una lista |
| `Scenario Template` | Sinónimo de `Scenario Outline` |
| `Scenarios` | Sinónimo de `Examples` |

Además hay elementos secundarios: `"""` para doc strings, `|` para tablas de datos, `@` para etiquetas y `#` para comentarios.

### 2.3 Ejemplo del taller

```gherkin
Feature: Marcador de un juego de tenis

  Scenario: Empieza el juego
    Given un juego nuevo
    Then el marcador es "Love-Love"

  Scenario: Ventaja tras deuce
    Given un juego nuevo
    When el jugador 1 gana 3 puntos
    And el jugador 2 gana 3 puntos
    And el jugador 1 gana 1 punto
    Then el marcador es "Advantage Player 1"
```

### 2.4 Scenario Outline

Un escenario plantilla que se ejecuta una vez por cada fila de `Examples`. Cada `<p1>`, `<p2>` y `<marcador>` se sustituye por el valor de su columna.

```gherkin
Scenario Outline: Marcadores del juego
  Given un juego nuevo
  When el jugador 1 gana <p1> puntos
  And el jugador 2 gana <p2> puntos
  Then el marcador es "<marcador>"

  Examples:
    | p1 | p2 | marcador           |
    | 0  | 0  | Love-Love          |
    | 1  | 0  | Fifteen-Love       |
    | 3  | 3  | Deuce              |
    | 4  | 3  | Advantage Player 1 |
    | 5  | 3  | Player 1 wins      |
```

## 3. De frase a código: los steps

Cada frase del `.feature` busca el método anotado con la misma expresión. El step solo traduce, la lógica sigue estando en el código de la aplicación.

**Tabla 3.1**

| Regla | Detalle |
|---|---|
| Correspondencia | Cada frase busca el método con la misma expresión |
| Parámetros | `{int}` y `{string}` llegan como parámetros del método |
| Texto opcional | `punto(s)` vale igual para "1 punto" y para "3 puntos" |
| Pasos sin step | Cucumber los marca como `undefined` y propone el esqueleto vacío del método |

```java
public class TennisSteps {
    private TennisGame game;

    @Given("un juego nuevo")
    public void unJuegoNuevo() {
        game = new TennisGame("player1", "player2");
    }

    @When("el jugador {int} gana {int} punto(s)")
    public void ganaPuntos(int jugador, int puntos) {
        for (int i = 0; i < puntos; i++)
            game.wonPoint("player" + jugador);
    }

    @Then("el marcador es {string}")
    public void elMarcadorEs(String esperado) {
        assertEquals(esperado, game.getScore());
    }
}
```

### 3.1 Anotaciones de Cucumber Java

Las que trae el artefacto `io.cucumber:cucumber-java` en la versión 7.34.9, que es la del `pom.xml`.

**Tabla 3.2**

| Paquete | Anotación | Qué hace |
|---|---|---|
| `io.cucumber.java.en` | `@Given` | Define el step de un paso `Given` |
| `io.cucumber.java.en` | `@When` | Define el step de un paso `When` |
| `io.cucumber.java.en` | `@Then` | Define el step de un paso `Then` |
| `io.cucumber.java.en` | `@And` | Define el step de un paso `And` |
| `io.cucumber.java.en` | `@But` | Define el step de un paso `But` |
| `io.cucumber.java` | `@Before` y `@After` | Hooks que se ejecutan antes y después de cada escenario |
| `io.cucumber.java` | `@BeforeStep` y `@AfterStep` | Hooks que se ejecutan antes y después de cada paso |
| `io.cucumber.java` | `@BeforeAll` y `@AfterAll` | Hooks que se ejecutan una vez antes y después de todo |
| `io.cucumber.java` | `@ParameterType` | Define un tipo de parámetro propio para las expresiones |
| `io.cucumber.java` | `@DataTableType` | Convierte una tabla de datos en objetos |
| `io.cucumber.java` | `@DocStringType` | Convierte un doc string en un objeto |
| `io.cucumber.java` | `@Transpose` | Transpone la tabla de datos que recibe el step |
| `io.cucumber.java` | `@DefaultParameterTransformer`, `@DefaultDataTableCellTransformer`, `@DefaultDataTableEntryTransformer` | Conversiones por defecto para parámetros y tablas |

Hay un paquete por idioma. El del taller es el inglés (`io.cucumber.java.en`), que es el que usan los `@Given`, `@When` y `@Then` aunque las frases estén escritas en castellano.

## 4. El runner y las dependencias

**Tabla 4.1**

| Dependencia (scope `test`) | Versión en el `pom.xml` | Para qué está |
|---|---|---|
| `io.cucumber:cucumber-java` | 7.34.9 | Las anotaciones de los steps |
| `io.cucumber:cucumber-junit-platform-engine` | 7.34.9 | El motor que ejecuta los `.feature` sobre la JUnit Platform |
| `org.junit.platform:junit-platform-suite` | La del BOM, 5.14.2 | La anotación `@Suite` y sus selectores |

Al ejecutar `mvn test` la cadena es: Surefire, JUnit Platform, `@Suite`, Cucumber, los `.feature` y los steps.

El runner del taller, en la diapositiva 85:

```java
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
public class RunCucumberTest {
}
```

Y el que trae el esqueleto del entregable, en `src/test/java/org/kata/store/cucumber/RunCucumberTest.java`:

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

Las dos clases están vacías a propósito: las anotaciones le dicen a JUnit que use el motor de Cucumber y dónde buscar.

**Tabla 4.2**

| Anotación del runner | Qué hace |
|---|---|
| `@Suite(failIfNoTests = false)` | Marca la clase como suite y evita que falle mientras no haya escenarios |
| `@IncludeEngines("cucumber")` | Restringe la suite al motor de Cucumber |
| `@SelectPackages("features")` | Selecciona por nombre de paquete |
| `@SelectClasspathResource("features")` | Selecciona un recurso del classpath, que es la forma que usa la diapositiva |
| `@ConfigurationParameter(key = GLUE_PROPERTY_NAME, ...)` | Dice en qué paquete están los steps, aquí `org.kata.store.cucumber` |
| `@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, ...)` | Formato de salida, aquí `pretty` |
| `@ConfigurationParameter(key = PLUGIN_PUBLISH_QUIET_PROPERTY_NAME, ...)` | Silencia el mensaje de publicación de informes |

Las dos últimas filas de la tabla recogen una diferencia real entre la diapositiva y el esqueleto: el taller selecciona con `@SelectClasspathResource` y el esqueleto con `@SelectPackages`. Son selectores distintos, así que si los escenarios no llegan a ejecutarse ese es el primer sitio donde mirar.

## 5. Cómo arrancarlo en el entregable

**Tabla 5.1**

| Paso | Qué hacer |
|---|---|
| 1 | Escribir un escenario en `src/test/resources/features/orders.feature`, que ya trae un ejemplo comentado |
| 2 | Ejecutar `mvn test`. Cucumber marcará los pasos como `undefined` y propondrá el esqueleto de los steps |
| 3 | Crear una clase `OrderSteps` en `org.kata.store.cucumber` con sus `@Given`, `@When` y `@Then` |

El ejemplo comentado del esqueleto, ya adaptado al dominio de la tienda:

```gherkin
Feature: Registro de pedidos

  Scenario: Un pedido nuevo empieza en borrador
    Given un usuario con id 1 llamado "Ana" "García"
    When el usuario 1 crea un pedido de 50.0 euros
    Then el pedido está en estado "DRAFT"

  Scenario Outline: El pedido avanza por sus estados
    Given un pedido en estado "<actual>"
    When avanzo el pedido
    Then el pedido está en estado "<siguiente>"

    Examples:
      | actual     | siguiente  |
      | DRAFT      | PROCESSED  |
      | PROCESSED  | DISPATCHED |
      | DISPATCHED | DELIVERED  |
```
