# Documentación del taller de TDD

Apuntes del taller "Test Driven Development: tu código sostenible y de calidad" y de las tecnologías que usa el entregable de la kata Store. Todo sale de las diapositivas que están en la raíz del repositorio, de los ficheros del propio proyecto y de la documentación oficial de cada librería.

## 1. Documentos

**Tabla 1.1**

| Documento | Qué contiene |
|---|---|
| [01-resumen-curso.md](01-resumen-curso.md) | El mapa general: por qué testear, tipos de prueba, FIRST, AAA, ciclo TDD, calidad del código, las katas, la comparativa entre todas las tecnologías y lo que pide el entregable |
| [02-junit5.md](02-junit5.md) | JUnit 5.14.2, la versión del proyecto. Empieza con la comparativa frente a JUnit 6 y trae la tabla con todas las anotaciones, las aserciones y los tests parametrizados |
| [03-junit6.md](03-junit6.md) | El mismo recorrido en JUnit 6.1.x: qué cambia, qué desaparece, qué mejora y qué haría falta para migrar |
| [04-mockito.md](04-mockito.md) | Dobles de prueba, stub frente a mock, API de Mockito y cómo aplica a `UserService` y `OrderService` |
| [05-cucumber.md](05-cucumber.md) | Gherkin, steps, anotaciones y el runner de la JUnit Platform |
| [06-testcontainers.md](06-testcontainers.md) | PostgreSQL real en las pruebas de integración, y la diferencia entre `*Test` y `*IT` |
| [07-sonarqube-jacoco.md](07-sonarqube-jacoco.md) | Cobertura con JaCoCo y análisis estático con SonarQube, paso a paso |
| [08-verificacion-fuentes.md](08-verificacion-fuentes.md) | Tabla de afirmación, fuente y estado de verificación de toda esta documentación |

## 2. Cómo usarlos

**Tabla 2.1**

| Si quieres | Mira |
|---|---|
| Repasar el taller entero antes de empezar | `01-resumen-curso.md` |
| Buscar una anotación concreta | La tabla de anotaciones de `02-junit5.md` |
| Saber si una cosa de JUnit 5 sigue igual en JUnit 6 | `03-junit6.md` |
| Recordar la diferencia entre un stub y un mock | `04-mockito.md` |
| Comprobar de dónde sale un dato de esta documentación | `08-verificacion-fuentes.md` |

## 3. Versiones de referencia

Las del `pom.xml` del proyecto.

**Tabla 3.1**

| Pieza | Versión |
|---|---|
| Java | 21 |
| JUnit | 5.14.2 |
| Mockito | 5.18.0 |
| Cucumber | 7.34.9 |
| Testcontainers | 1.21.4 |
| PostgreSQL (driver) | 42.7.14 |
| JaCoCo | 0.8.14 |
| Surefire y Failsafe | 3.5.2 |
| `sonar-maven-plugin` | 3.9.1.2184 |
