# Verificación y fuentes

Tabla de trazabilidad de esta documentación, para poder auditarla sin fiarse de un "está revisado". Cada bloque de afirmaciones indica de dónde sale y en qué estado está.

Los tres estados posibles son:

**Tabla 0.1**

| Estado | Significado |
|---|---|
| Verificado | Sale literalmente de una fuente leída y contrastada durante la redacción |
| Deducido | Es una conclusión a partir de una fuente leída, no una cita |
| Sin verificar | No se ha contrastado en la fuente primaria. Hay que comprobarlo antes de usarlo en algo serio |

## 1. Fuentes utilizadas

**Tabla 1.1**

| Id | Fuente | Tipo |
|---|---|---|
| F1 | `Uniovi-TDD_tuCodigoAPruebaDeErrores.pdf`, 93 diapositivas, en la raíz del repositorio | Material del taller |
| F2 | `pom.xml` del proyecto | Fichero del repositorio |
| F3 | `README.md` del proyecto | Fichero del repositorio |
| F4 | `docker-compose.yml` del proyecto | Fichero del repositorio |
| F5 | `sonar-project.properties` del proyecto | Fichero del repositorio |
| F6 | Código del esqueleto en `src/main` y `src/test` | Fichero del repositorio |
| F7 | Notas de la versión JUnit 6.0.0, https://docs.junit.org/6.0.0/release-notes.html | Documentación oficial |
| F8 | Guía de actualización a JUnit 6.0, https://github.com/junit-team/junit-framework/wiki/Upgrading-to-JUnit-6.0 | Documentación oficial |
| F9 | Notas de la versión JUnit 6.1.0, https://docs.junit.org/6.1.0/release-notes.html | Documentación oficial |
| F10 | Notas de versión actuales de JUnit, https://docs.junit.org/current/release-notes/index.html | Documentación oficial |
| F11 | Guía de usuario de JUnit 5.14.2, https://docs.junit.org/5.14.2/_exports/junit-user-guide-5.14.2.html | Documentación oficial |
| F12 | Javadoc de `Assertions` 5.14.2, https://docs.junit.org/5.14.2/api/org.junit.jupiter.api/org/junit/jupiter/api/Assertions.html | Documentación oficial |
| F13 | Javadoc del paquete `org.junit.platform.suite.api` 5.14.2 | Documentación oficial |
| F14 | Javadoc de `org.mockito` y de la clase `Mockito` 5.18.0, en javadoc.io | Documentación oficial |
| F15 | Contenido del artefacto `io.cucumber:cucumber-java:7.34.9` descargado de Maven Central | Artefacto publicado |
| F16 | `CHANGELOG.md` de cucumber-jvm, https://github.com/cucumber/cucumber-jvm/blob/main/CHANGELOG.md | Documentación oficial |
| F17 | Referencia de Gherkin, https://cucumber.io/docs/gherkin/reference/ | Documentación oficial |
| F18 | Listados de Maven Central en `repo1.maven.org`, consultados para comprobar qué artefactos de JUnit 6.1.3 existen | Repositorio de artefactos |
| F19 | Parámetros de análisis de SonarQube, https://docs.sonarsource.com/sonarqube-server/latest/analyzing-source-code/analysis-parameters/ | Documentación oficial |
| F20 | Resultados de búsqueda web sobre el soporte de JUnit 6 en Mockito y Testcontainers | Búsqueda, no fuente primaria |

## 2. 01-resumen-curso.md

**Tabla 2.1**

| Afirmación | Fuente | Estado |
|---|---|---|
| Índice del taller, apartados y rangos de diapositivas | F1 (diapositivas 2 y 3), contrastado con F3 | Verificado |
| Las siete razones para testear y la pirámide del testing | F1 (diapositivas 10 a 16) | Verificado |
| Tabla del mapa completo de tipos de pruebas | F1 (diapositiva 17) | Verificado |
| Tabla de unitarias, integración y E2E con sus tecnologías | F1 (diapositiva 18) | Verificado |
| Principios FIRST y patrón AAA | F1 (diapositivas 20 y 21) | Verificado |
| Ejemplo de código `SchoolTest.java` | F1 (diapositiva 22, imagen del código) | Verificado |
| Ciclo Red-Green-Refactor, beneficios, dificultades y reglas del refactor | F1 (diapositivas 24 a 29) | Verificado |
| Indicadores de calidad, SOLID y tabla TDD frente a SOLID | F1 (diapositivas 31 a 36) | Verificado |
| Referencia a Clean Code de Robert C. Martin, Prentice Hall 2008 | F1 (diapositiva 31) | Verificado |
| Enunciados de las katas FizzBuzz, tenis y Store | F1 (diapositivas 38, 39, 66 y 91) | Verificado |
| Tabla comparativa de tecnologías con sus versiones | F2 | Verificado |
| Columna "¿Necesita Docker?" de esa tabla | F3 y F1 (diapositiva 88) | Verificado |
| Tabla "Dónde encaja cada una" | Elaboración propia a partir de F1 (diapositivas 18, 86 y 89) | Deducido |
| Los cinco tipos de doble de prueba | F1 (diapositiva 69) | Verificado |
| Cucumber frente a JUnit, y alternativas a los dobles para la BD | F1 (diapositivas 86 y 87) | Verificado |
| Tabla de frameworks por lenguaje | F1 (diapositiva 42) | Verificado |
| Qué entregar y criterios de evaluación con sus puntos | F3, contrastado con F1 (diapositiva 92) | Verificado |
| Cómo se entrega: por correo, con el enlace a GitHub, a `ana.garcia@nextdigital.es`, y que supone el 100 % de la nota | F1 (diapositiva 92), y la dirección coincide con la de F1 (diapositiva 7) | Verificado |
| La forma de entrega no aparece en el `README.md` | F3, comprobado por búsqueda de "correo", "email", "@", "entrega" y "github" sobre el fichero | Verificado |
| "Quien corrige va a entrar en GitHub a mirar la secuencia de commits" | Conclusión propia a partir de que se entrega un enlace al repositorio y de que el historial puntúa 2,5 | Deducido |
| Los tres requisitos necesarios: commits por fase, que compile y sin tests en rojo | F1 (diapositiva 92) | Verificado |
| Lista de comprobación previa a la entrega | F3, apartado "Antes de entregar" | Verificado |

## 3. 02-junit5.md

**Tabla 3.1**

| Afirmación | Fuente | Estado |
|---|---|---|
| Tabla comparativa de JUnit 5 frente a JUnit 6 | F7 y F8 | Verificado |
| Kotlin mínimo en JUnit 6: 2.2 en las notas de la 6.0.0 y 2.1 en la guía de actualización | F7 y F8, que no coinciden entre sí | Verificado que las fuentes discrepan |
| JUnit 6.0.0 se publicó el 30 de septiembre de 2025 | F7 | Verificado |
| JUnit 6.1.3 es la última publicada, del 7 de agosto de 2026 | F10 | Verificado |
| En la documentación oficial no se usa la etiqueta "LTS" | F7, F8 y F10, donde no aparece el término | Deducido, es una afirmación sobre las fuentes consultadas |
| Mejoras de la 6.0.0 y de la 6.1.0 | F7 y F9 | Verificado |
| JUnit 5.14.2 se publicó el 6 de enero de 2026 | Notas de versión de JUnit 5.14.2 en docs.junit.org | Verificado |
| La JUnit Platform que acompaña a Jupiter 5.14.2 es la 1.14.2 | F11, que cita `junit-platform-console-standalone-1.14.2.jar` y "As of JUnit Platform 1.14.2" | Verificado |
| Dependencias de JUnit declaradas en el proyecto | F2 | Verificado |
| Tabla completa de anotaciones de `org.junit.jupiter.api` | F11, apartado Annotations | Verificado |
| Tabla de qué anotaciones salen en el taller y con qué ejemplo | F1 (diapositivas 41, 43, 44, 45, 46, 48, 52 y 53) | Verificado |
| Tabla de valores de `@Timeout` | F1 (diapositiva 46, imagen de la tabla) | Verificado |
| Anotaciones condicionales | F11, apartado Conditional Test Execution | Verificado |
| Fuentes de argumentos de los tests parametrizados | F11, apartado Sources of Arguments | Verificado |
| `@ConvertWith`, `@AggregateWith` y `@JavaTimeConversionPattern` | F11, mismo apartado | Verificado |
| Ejemplos de `@ValueSource` y `@MethodSource` | F1 (diapositivas 52 y 53) | Verificado |
| Lista completa de métodos de `Assertions` | F12 | Verificado |
| Ejemplos de aserciones | F1 (diapositivas 47, 49, 50 y 51) | Verificado |
| Anotaciones del paquete `org.junit.platform.suite.api` | F13 | Verificado |
| Código del runner de Cucumber del proyecto | F6 | Verificado |
| Qué ejecuta `mvn test` y qué `mvn verify` | F2 y F3 | Verificado |
| Convenciones de test del taller | F1 (diapositivas 20 a 22) y F3 | Verificado |

## 4. 03-junit6.md

**Tabla 4.1**

| Afirmación | Fuente | Estado |
|---|---|---|
| Fechas de 6.1.0, 6.1.1, 6.1.2 y 6.1.3 | F10 | Verificado |
| 6.0.3 publicada el 15 de febrero de 2026 | Resultados de búsqueda sobre las notas de la 6.0.3 | Sin verificar en fuente primaria |
| Contenido de la 6.1.3: metadatos de alcanzabilidad para GraalVM 25 | F10 | Verificado |
| Compromiso de mantener la 5.x al menos un año con backports | Incidencia 4246 del repositorio junit-framework, a través de resultados de búsqueda | Sin verificar en fuente primaria |
| Requisitos de Java, Kotlin y Surefire o Failsafe en JUnit 6 | F7 y F8 | Verificado |
| El proyecto cumpliría esos requisitos | F2, que fija `maven.compiler.release` 21 y Surefire y Failsafe 3.5.2 | Deducido |
| Los artefactos `junit-bom`, `junit-jupiter-api`, `junit-jupiter-params`, `junit-jupiter-engine` y `junit-platform-suite` existen en 6.1.3 | F18, consulta directa a `repo1.maven.org` | Verificado |
| `junit-platform-runner` y `junit-platform-suite-commons` no existen en 6.1.3 | F18, las dos rutas devuelven 404 | Verificado |
| Módulos eliminados y deprecados | F7 y F8 | Verificado |
| Las anotaciones de `org.junit.jupiter.api` no cambian de nombre ni de paquete en JUnit 6 | F7 y F9, donde no consta ninguna eliminación ni renombrado de esas anotaciones | Deducido |
| `@DefaultLocale` y `@DefaultTimeZone` vienen de JUnit Pioneer | F9 | Verificado |
| Cambios de comportamiento de `@TempDir`, `@EmptySource`, `@CsvSource`, `@CsvFileSource`, `@TestMethodOrder`, `@TestClassOrder` y las condicionales de JRE | F7 y F9 | Verificado |
| APIs eliminadas y sus alternativas | F7 y F8 | Verificado |
| "Las dos primeras son las únicas que suelen aparecer en código de usuario" | Valoración propia a partir de F8, que es la que destaca `computeIfAbsent` como cambio de código de usuario | Deducido |
| Novedades del motor: `CancellationToken`, `--fail-fast`, poda de trazas, `Arguments` funcional, `suspend` | F7 | Verificado |
| Cucumber 8.0.0, del 24 de septiembre de 2026, fija Java 17 y usa JUnit Platform 6.1.2, y deprecia `cucumber-junit` y `cucumber-testng` | F16 | Verificado |
| Mockito no tiene versión con soporte declarado a JUnit 6 | F20 | Sin verificar |
| Testcontainers no tiene anuncio oficial de soporte a JUnit 6 | F20 | Sin verificar |
| Recomendación de no migrar para el entregable | Conclusión propia a partir de lo anterior | Deducido |

## 5. 04-mockito.md

**Tabla 5.1**

| Afirmación | Fuente | Estado |
|---|---|---|
| Definición de doble de prueba y los cinco tipos | F1 (diapositivas 68 y 69) | Verificado |
| Tabla y ejemplos de stub frente a mock | F1 (diapositivas 78 y 79, imágenes del código) | Verificado |
| Versiones de Mockito en el proyecto, 5.18.0 | F2 | Verificado |
| Versiones de Mockito en las diapositivas, 5.15.2 y 5.10.0 | F1 (diapositiva 71) | Verificado |
| `mock(Class<T> classToMock)` y el ejemplo de `HawkEye` | F1 (diapositiva 72) | Verificado |
| `@ExtendWith(MockitoExtension.class)` y `@Mock` como alternativa | F6, comentario de `UserServiceTest.java` | Verificado |
| Tabla de anotaciones `@Mock`, `@Spy`, `@InjectMocks` y `@Captor` | F14, paquete `org.mockito` | Verificado |
| `MockitoAnnotations.openMocks(this)` | F14 | Verificado |
| `when().thenReturn()` y `when().thenThrow()` con sus ejemplos | F1 (diapositiva 73) | Verificado |
| Familia `doReturn`, `doThrow`, `doNothing`, `doAnswer`, `doCallRealMethod` | F14, clase `Mockito` | Verificado |
| "necesarias sobre todo con métodos void y con spies" | Conocimiento general de la librería, no citado en F14 ni en F1 | Sin verificar |
| `verify`, `times`, `never`, `atLeast`, `atLeastOnce`, `atMost`, `atMostOnce`, `only`, `verifyNoInteractions`, `verifyNoMoreInteractions`, `inOrder`, `timeout`, `after` | F14, clase `Mockito` | Verificado |
| Ejemplos de `verify` con `display` y con `times(3)` | F1 (diapositivas 74 y 75) | Verificado |
| Los matchers viven en `org.mockito.ArgumentMatchers` | F14, que describe la clase como "Allow flexible verification or stubbing" | Verificado |
| Ejemplos de spy y de mock con `ArrayList` | F1 (diapositivas 76 y 77) | Verificado |
| Tabla de tests propuestos y su técnica | F6, comentarios de `UserServiceTest.java` y `OrderServiceTest.java` | Verificado |
| Reglas de uso que se evalúan | F3, fila de Mockito de la tabla de criterios | Verificado |

## 6. 05-cucumber.md

**Tabla 6.1**

| Afirmación | Fuente | Estado |
|---|---|---|
| Qué es Cucumber, por qué y el aviso sobre los requisitos | F1 (diapositiva 81) | Verificado |
| Cómo se lee un `.feature` y la equivalencia con AAA | F1 (diapositivas 82 y 89) | Verificado |
| Resto de palabras clave de Gherkin: `Rule`, `Example`, `Background`, `But`, `*`, `Scenario Template`, `Scenarios` | F17 | Verificado |
| Ejemplos de `Feature` y de `Scenario Outline` de la kata de tenis | F1 (diapositivas 82 y 83) | Verificado |
| Reglas de los steps y ejemplo de `TennisSteps.java` | F1 (diapositiva 84) | Verificado |
| Anotaciones de `io.cucumber.java` y de `io.cucumber.java.en` | F15, clases contenidas en el artefacto de la versión 7.34.9 | Verificado |
| "Hay un paquete por idioma" | F15, que contiene subpaquetes de idioma además de `en` | Verificado |
| Dependencias de Cucumber en el proyecto y sus versiones | F2 | Verificado |
| Cadena de ejecución Surefire, Platform, Suite, Cucumber | F1 (diapositiva 85) | Verificado |
| Runner de la diapositiva con `@SelectClasspathResource` | F1 (diapositiva 85) | Verificado |
| Runner del esqueleto con `@SelectPackages` | F6 | Verificado |
| Qué hace cada anotación del runner | F13 para las de la Platform, F6 para el significado de los parámetros de configuración | Verificado |
| "Si los escenarios no llegan a ejecutarse ese es el primer sitio donde mirar" | Conclusión propia a partir de la diferencia entre F1 y F6 | Deducido |
| Pasos para arrancarlo y ejemplo de `orders.feature` | F6, comentarios de `RunCucumberTest.java` y `orders.feature` | Verificado |

## 7. 06-testcontainers.md

**Tabla 7.1**

| Afirmación | Fuente | Estado |
|---|---|---|
| Comparativa entre BD embebida, Docker a mano y Testcontainers | F1 (diapositiva 87) | Verificado |
| Qué hace, qué necesita y cuándo usarlo | F1 (diapositivas 88 y 89) | Verificado |
| Dependencias y versiones en el proyecto | F2 | Verificado |
| `@Testcontainers` y `@Container` | F1 (diapositiva 88) y F6, comentario de `OrderRegistryIT.java` | Verificado |
| "Si el campo es `static`, el contenedor se comparte entre todos los tests de la clase" | Comportamiento general de la librería, no citado en F1 | Sin verificar |
| Ejemplo de `MatchRepositoryIT` y los métodos `getJdbcUrl()`, `getUsername()` y `getPassword()` | F1 (diapositiva 88) | Verificado |
| Niveles mínimo y extra de la prueba de integración, con sus puntos | F3 y F6 | Verificado |
| Diferencia entre `*Test` y `*IT`, y configuración de `maven-failsafe-plugin` | F2 y F6 | Verificado |

## 8. 07-sonarqube-jacoco.md

**Tabla 8.1**

| Afirmación | Fuente | Estado |
|---|---|---|
| Qué es SonarQube y qué aporta | F1 (diapositiva 56) | Verificado |
| Qué es JaCoCo, y que su informe va a `target/site/jacoco` | F1 (diapositivas 58 y 64) | Verificado |
| Papel de Docker en el taller | F1 (diapositiva 58) | Verificado |
| Indicadores del análisis de código | F1 (diapositiva 31) | Verificado |
| Ejemplo de complejidad ciclomática baja | F1 (diapositiva 33) | Verificado |
| Aviso sobre la cobertura como indicador y no objetivo | F1 (diapositiva 34) | Verificado |
| Servicios, imágenes y puerto del `docker-compose.yml` | F4 | Verificado |
| Usuario y contraseña por defecto `admin` / `admin` | F1 (diapositivas 60 y 61) | Verificado |
| Solución para el error de `vm.max_map_count` | F3 | Verificado |
| Pasos para generar el token | F1 (diapositiva 61) | Verificado |
| Contenido de `sonar-project.properties` | F5 | Verificado |
| El taller usa `sonar.login` y el `README.md` del proyecto usa `sonar.token` | F1 (diapositivas 59, 62 y 64) y F3 | Verificado |
| `sonar.login` está deprecado y lo sustituye `sonar.token` | F19 | Verificado |
| Versiones de los plugins en el proyecto y en las diapositivas | F2 y F1 (diapositiva 63) | Verificado |
| Qué hace cada ejecución de JaCoCo, `prepare-agent` y `report` | F2 y F1 (diapositiva 63) | Verificado |
| Comandos y rutas de los informes | F3 y F1 (diapositiva 64) | Verificado |
| Lista de comprobación antes de entregar | F3 | Verificado |

## 9. Avisos

**Tabla 9.1**

| Aviso | Detalle |
|---|---|
| Discrepancia en la versión mínima de Kotlin para JUnit 6 | Las notas de la 6.0.0 dicen 2.2 y la guía de actualización dice 2.1. Las dos son fuentes oficiales del mismo proyecto. En esta documentación se recogen las dos en lugar de elegir una |
| Estado del ecosistema para JUnit 6 | Lo relativo a Mockito y Testcontainers procede de búsquedas y cambia con rapidez. Antes de tomar una decisión real de migración conviene mirar las notas de versión de cada librería |
| Las versiones de las diapositivas no son las del proyecto | El taller usa JUnit 5.11.4 (F1, diapositiva 54), Mockito 5.15.2 y 5.10.0 (F1, diapositiva 71) y JaCoCo 0.8.10 (F1, diapositiva 63), mientras el `pom.xml` usa JUnit 5.14.2, Mockito 5.18.0 y JaCoCo 0.8.14 (F2). Para el entregable manda siempre el `pom.xml` |
