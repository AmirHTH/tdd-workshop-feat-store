# Testcontainers

Testcontainers levanta infraestructura real dentro de los tests, sin instalar nada en la máquina. En el taller se usa para las pruebas de integración con PostgreSQL, y en el entregable es un extra opcional que suma 1 punto.

## 1. Por qué, y frente a qué alternativas

El taller lo presenta como una de las tres alternativas a los dobles de prueba cuando lo que hay detrás es una base de datos.

**Tabla 1.1**

| | BD embebida | Docker a mano | Testcontainers |
|---|---|---|---|
| Qué es | H2 o SQLite en memoria | `docker-compose` con la BD real | La BD real en Docker, gestionada desde el propio test |
| A favor | Rápida, no hay que instalar nada | Misma BD que producción | Arranca y se destruye sola |
| En contra | No es la BD de producción, el SQL puede comportarse distinto | Hay que levantarla antes y limpiar los datos entre tests | Necesita Docker en la máquina |

El mensaje clave con el que cierra el taller: infraestructura real en los tests sin instalar nada, y para integración, no para unitarios.

**Tabla 1.2**

| Pregunta | Respuesta |
|---|---|
| Qué hace | `@Container` arranca un PostgreSQL real en Docker, el test usa su URL, usuario y contraseña, y al terminar el contenedor se destruye |
| Qué necesitas | Docker arrancado, más Testcontainers y el driver de PostgreSQL en scope `test` |
| Cuándo | Tests de integración (`mvn verify`), no unitarios |

## 2. Dependencias en este proyecto

**Tabla 2.1**

| Artefacto | Versión en el `pom.xml` | Para qué está |
|---|---|---|
| `org.testcontainers:junit-jupiter` | 1.21.4 | La integración con JUnit 5, que aporta `@Testcontainers` y `@Container` |
| `org.testcontainers:postgresql` | 1.21.4 | El módulo de PostgreSQL, que aporta `PostgreSQLContainer` |
| `org.postgresql:postgresql` | 42.7.14 | El driver JDBC |

Las tres van con `<scope>test</scope>`.

## 3. Las dos anotaciones

**Tabla 3.1**

| Anotación | Qué hace |
|---|---|
| `@Testcontainers` | Se pone en la clase de test y activa la gestión del ciclo de vida de los contenedores |
| `@Container` | Se pone en el campo del contenedor. Si el campo es `static`, el contenedor se comparte entre todos los tests de la clase |

## 4. Ejemplo del taller

El de la diapositiva 88, pensado para el caso en que la kata de tenis guardara los partidos.

```java
@Testcontainers
class MatchRepositoryIT {

    @Container
    static PostgreSQLContainer<?> postgres =
        new PostgreSQLContainer<>("postgres:16");

    @Test
    void guardaElResultadoDeUnPartido() {
        // Arrange
        var repo = new MatchRepository(
                postgres.getJdbcUrl(),
                postgres.getUsername(),
                postgres.getPassword());

        // Act
        repo.save("Player 1", "Player 2", "Player 1 wins");

        // Assert
        assertEquals(1, repo.count());
    }
}
```

**Tabla 4.1**

| Método del contenedor | Qué devuelve |
|---|---|
| `getJdbcUrl()` | La URL JDBC del PostgreSQL ya arrancado, con su puerto aleatorio |
| `getUsername()` | El usuario |
| `getPassword()` | La contraseña |

El patrón es siempre el mismo: el contenedor expone la conexión y el test construye con ella el repositorio real. El AAA se mantiene igual que en un test unitario.

## 5. Cómo encaja en el entregable

El esqueleto deja preparada la clase `src/test/java/org/kata/store/OrderRegistryIT.java` para la prueba de integración, con dos niveles posibles.

**Tabla 5.1**

| Nivel | Qué hacer | Puntos |
|---|---|---|
| Mínimo | Repositorios en memoria, sin mocks, conectando las piezas reales | 1 punto del criterio de prueba de integración |
| Extra | Repositorios con PostgreSQL probados con Testcontainers | 1 punto adicional |

El flujo completo que propone el esqueleto es: dar de alta un usuario, crear un pedido, avanzarlo hasta `DELIVERED` y comprobar su estado final.

### 5.1 Por qué la clase se llama `IT` y no `Test`

**Tabla 5.2**

| Sufijo | Plugin que la ejecuta | Comando |
|---|---|---|
| `*Test` | `maven-surefire-plugin` | `mvn test` |
| `*IT` | `maven-failsafe-plugin` | `mvn verify` |

Esa separación es la que permite que `mvn test` siga siendo rápido y no dependa de Docker, mientras que `mvn verify` ejecuta además lo que necesita infraestructura. En este proyecto el `maven-failsafe-plugin` 3.5.2 está declarado con los goals `integration-test` y `verify`.

### 5.2 Requisito previo

Docker tiene que estar arrancado antes de lanzar `mvn verify` si la prueba de integración usa Testcontainers. Si solo se usan repositorios en memoria, no hace falta.
