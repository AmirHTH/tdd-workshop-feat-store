# Resumen del taller de TDD

Resumen del taller "Test Driven Development: tu código sostenible y de calidad", impartido por Ana María García Sánchez y recogido en `Uniovi-TDD_tuCodigoAPruebaDeErrores.pdf` (93 diapositivas, en la raíz de este repositorio). Este documento es el mapa general: cada tecnología tiene además su propio documento en esta misma carpeta.

Todo lo que aparece aquí sale de las diapositivas, del `README.md` del proyecto o del `pom.xml`. Lo que se ha añadido por fuera está marcado como tal y recogido en el documento de verificación.

## 1. Contenido del taller

El taller se divide en dos partes y doce apartados.

**Tabla 1.1**

| Parte | Apartado | Diapositivas |
|---|---|---|
| 1 | ¿De dónde venimos? | 4 a 8 |
| 1 | ¿Por qué testear? | 9 a 18 |
| 1 | ¿Cómo debe ser un test? | 19 a 22 |
| 1 | TDD: ¿qué es? | 23 a 29 |
| 1 | Midiendo la calidad del código | 30 a 36 |
| 1 | Kata: FizzBuzz | 37 a 39 |
| 2 | JUnit | 40 a 54 |
| 2 | SonarQube | 55 a 64 |
| 2 | Kata: tenis | 65 a 66 |
| 2 | Mockito | 67 a 79 |
| 2 | Cucumber y Testcontainers | 80 a 89 |
| 2 | Entregable: Kata Store | 90 a 92 |

## 2. Por qué testear

Las siete razones que da el taller, en el orden de las diapositivas.

**Tabla 2.1**

| # | Razón | Idea principal |
|---|---|---|
| 1 | Por ti mismo | Ya estás testeando, pero a mano, cada vez que ejecutas tu aplicación |
| 2 | Asegurar la robustez del software | Detectar errores antes de que lleguen a producción y garantizar que el software funciona según lo esperado |
| 3 | Mantenimiento de código | Los tests son un "seguro" que permite cambiar con confianza, y fomentan un diseño más limpio |
| 4 | Edge-cases | Se piensan casos límite que de otra forma no se nos ocurrirían, y casos difíciles de recrear a mano |
| 5.1 | Valor interno | Confianza en el equipo: refactor con libertad, cultura de responsabilidad compartida, iteraciones más rápidas |
| 5.2 | Valor externo | Producto y cliente: demos más robustas y confianza para los usuarios |
| 6 | Coste y tiempo | El coste de resolver un bug es exponencialmente mayor en producción, por eso interesa la detección temprana |
| 7 | Pirámide del testing | Muchos unitarios, menos de integración y muy pocos E2E en los caminos críticos |

### 2.1 La pirámide del testing

**Tabla 2.2**

| Nivel | Cantidad | Coste de programación y ejecución |
|---|---|---|
| Unitarios | En gran cantidad | Rápidos de programar y de ejecutar |
| Integración | En menor cantidad | Más lentos de programar y de ejecutar |
| E2E | Muy pocos, solo caminos críticos | Suelen costar mucho tiempo de programación y ejecución |

## 3. Tipos de pruebas

El mapa completo que presenta el taller, clasificado por alcance, por si son funcionales o no funcionales. Las que se ven en el taller aparecían en negrita en la diapositiva y se marcan aquí con un asterisco.

**Tabla 3.1**

| Por alcance (cuánto sistema prueban) | Funcionales (qué hace el sistema) | No funcionales (cómo lo hace) |
|---|---|---|
| Unitarias * | Humo (smoke) | Rendimiento y carga |
| Integración * | Regresión | Estrés |
| Componente | Exploratorias | Seguridad |
| Contrato | Aceptación de usuario (UAT) | Usabilidad |
| Sistema / end-to-end * | | Accesibilidad |
| Aceptación | | Compatibilidad |

### 3.1 Las tres que se ven en el taller

**Tabla 3.2**

| | Unitarias | Integración | E2E |
|---|---|---|---|
| Qué prueban | Una clase o función aislada, con las dependencias sustituidas por dobles | Varios componentes reales juntos: base de datos, Spring, HTTP | Un requisito desde fuera, como lo usaría el cliente, sin mirar el código y recorriendo el sistema completo |
| Velocidad | Milisegundos | Segundos | Las más lentas |
| Cantidad | Muchas | Menos que las unitarias | Pocas, en los caminos críticos |
| Tecnología en el taller | JUnit y Mockito | Testcontainers | Cucumber |

## 4. Cómo debe ser un test

### 4.1 Principios FIRST

**Tabla 4.1**

| Letra | Principio | Qué significa |
|---|---|---|
| F | Fast (rápido) | Para poder ejecutar muchos en poco tiempo |
| I | Independent (independiente) | Los tests no pueden depender unos de otros |
| R | Repeatable (repetible) | Mismo resultado, independientemente del entorno |
| S | Self-validating (auto evaluable) | Resultado claro: ok o ko |
| T | Timely (oportuno) | Idealmente se escriben antes de codificar, y siempre antes de subir a producción |

### 4.2 Patrón AAA

**Tabla 4.2**

| Fase | Qué se hace |
|---|---|
| Arrange | Configura el entorno necesario para ejecutar la prueba: objetos requeridos, estado inicial de los datos y definición de dependencias |
| Act | Evento principal a probar |
| Assert | Verifica que el resultado de la acción coincide con el comportamiento esperado |

El ejemplo literal de la diapositiva 22:

```java
@Test
void shouldReturnDirectionWhenSchoolExists() {
    // Arrange
    School school = new School();

    // Act
    String direction = school.getDirection();

    // Assert
    assertEquals("Oviedo, Asturias", direction);
}
```

## 5. TDD

Metodología de desarrollo guiado por pruebas, con el ciclo Red-Green-Refactor.

**Tabla 5.1**

| Paso | Nombre | Qué se hace |
|---|---|---|
| 1 | Red | Escribe un test que falle, que define la funcionalidad deseada antes de escribir código |
| 2 | Green | Escribe el código mínimo necesario para que el test pase |
| 3 | Refactor | Mejora y limpia el código sin alterar el comportamiento |

La regla de oro que recalca el taller: solo escribimos código cuando tenemos un test que falle.

Además, el taller insiste en dos cosas antes de empezar a teclear: identificar los test cases (definir los escenarios antes de codificar) y refinar (iterar y simplificar las listas de prueba continuamente). La fuente que cita la diapositiva es el artículo de Martin Fowler sobre Test Driven Development.

### 5.1 Beneficios

**Tabla 5.2**

| Beneficio | Por qué |
|---|---|
| Diseño desacoplado | Usar los tests al comienzo del desarrollo ayuda a implementar una arquitectura modular y desacoplada |
| Código más limpio | El refactor constante es parte integral del proceso, y mantiene la base de código ordenada y legible |
| Alta cobertura de test | La cobertura sale de forma natural al aplicar la metodología, no como meta impuesta |
| Documentación ejecutable | Los tests explican y demuestran cómo debería comportarse el código en cada escenario |

### 5.2 Dificultades y cómo mitigarlas

**Tabla 5.3**

| Dificultad | Mitigación |
|---|---|
| Cuesta pensar el test antes que el código | Practicar con katas pequeñas |
| Al principio se va más lento | Pasos pequeños: un test, un comportamiento |
| Con requisitos poco claros no sabes qué test escribir | Aclarar los requisitos antes de escribir el primer test |
| En código heredado sin tests es difícil empezar | Empezar con tests que fijen el comportamiento actual |
| Los tests acoplados a la implementación se rompen con cada cambio | Probar comportamiento, no detalles de implementación |

### 5.3 Refactor

**Tabla 5.4**

| Reglas del refactor | Code smells que buscar |
|---|---|
| Solo se refactoriza con todos los tests en verde | Código duplicado: extraer método |
| Pasos pequeños, ejecutando los tests tras cada uno | Métodos largos: dividir |
| El comportamiento no cambia. Si hace falta uno nuevo, primero su test | Nombres poco claros: renombrar |
| Refactor y nueva funcionalidad, nunca a la vez | Condicionales anidados: retornos tempranos |
| | Números mágicos: constantes con nombre |

## 6. Calidad del código

El taller mide la calidad con cuatro indicadores de análisis de código: complejidad ciclomática, cobertura de código, tamaño de método y clase (LOC) y código duplicado. Las herramientas que cita son SonarQube y JaCoCo, y el apartado de principios y diseño remite a SOLID y a los patrones de diseño, con la referencia bibliográfica de Clean Code de Robert C. Martin (Prentice Hall, 2008).

Sobre la cobertura, el aviso es explícito: no se hacen tests para buscar alta cobertura, sino para probar funcionalidad. Una cobertura alta no garantiza calidad si los tests no validan bien los resultados. Es un indicador, no un objetivo.

### 6.1 SOLID

**Tabla 6.1**

| Principio | Enunciado en el taller |
|---|---|
| Single Responsibility | "Mis entidades deberían tener una y solo una razón de cambio" |
| Open/Closed | "Mis entidades deberían estar abiertas a extensión pero cerradas a modificación" |
| Liskov Substitution | "Las clases derivadas deben poder sustituir a su clase base sin alterar el correcto funcionamiento del sistema" |
| Interface Segregation | "Nunca se debería obligar a un cliente a implementar una interfaz que no utilice, las interfaces deberían ser específicas" |
| Dependency Inversion | "Las entidades deben depender de abstracciones" |

### 6.2 TDD frente a SOLID

**Tabla 6.2**

| | TDD | Principios SOLID |
|---|---|---|
| ¿Qué son? | Metodología de desarrollo guiado por pruebas | Reglas para escribir código mantenible |
| Enfoque | ¿Qué es lo mínimo que debo hacer para cumplir los requisitos? | ¿Cómo evito que mi código sea un monstruo inmantenible? |
| ¿Cuándo aplicarlos? | Cuando tengas requisitos concretos para implementar y quieras mejorar la calidad y la documentación de tu código sin esfuerzo | Siempre |
| Nivel de abstracción | Forma de desarrollar | Principios generales |
| ¿Son obligatorios? | No, dependerá de la situación | La diapositiva lo plantea en tono de broma: "si no los usáis, muere un gatito" |

## 7. Las katas del taller

**Tabla 7.1**

| Kata | Enunciado resumido | Dónde |
|---|---|---|
| FizzBuzz | Dado un entero: múltiplo de 3 devuelve "Fizz", múltiplo de 5 devuelve "Buzz", múltiplo de ambos "FizzBuzz", en otro caso el número como string | Diapositivas 38 y 39 |
| Tenis | Puntuación 0, 15, 30 y 40, con deuce, ventaja y juego ganado por el primero que llega a 4 puntos con 2 de ventaja. Nomenclatura "love", "fifteen", "thirty" y "forty" | Diapositiva 66 |
| Store | El entregable: registro de pedidos de una tienda con usuarios, pedidos y flujo de estados | Diapositivas 90 a 92 |

Los test cases que propone el taller para FizzBuzz, útiles como ejemplo de "lista de pruebas antes de codificar":

**Tabla 7.2**

| Test | Resultado esperado |
|---|---|
| `testNumberOne_ShouldReturnOne()` | `fizzBuzz(1) == "1"` |
| `testNumberTwo_ShouldReturnTwo()` | `fizzBuzz(2) == "2"` |
| `testNumberThree_ShouldReturnFizz()` | `fizzBuzz(3) == "Fizz"` |
| `testNumberFive_ShouldReturnBuzz()` | `fizzBuzz(5) == "Buzz"` |
| `testNumberSix_ShouldReturnFizz()` | `fizzBuzz(6) == "Fizz"`, múltiplo de 3 |
| `testNumberTen_ShouldReturnBuzz()` | `fizzBuzz(10) == "Buzz"`, múltiplo de 5 |
| `testNumberFifteen_ShouldReturnFizzBuzz()` | `fizzBuzz(15) == "FizzBuzz"`, múltiplo de 3 y 5 |
| `testNumberThirty_ShouldReturnFizzBuzz()` | `fizzBuzz(30) == "FizzBuzz"` |

## 8. Comparativa de las tecnologías del taller

Esta es la tabla que resume para qué sirve cada pieza y cuándo entra en juego. Las versiones son las declaradas en el `pom.xml` de este proyecto.

**Tabla 8.1**

| Tecnología | Versión en el `pom.xml` | Para qué sirve | Tipo de prueba | Cuándo se ejecuta | ¿Necesita Docker? |
|---|---|---|---|---|---|
| JUnit 5 (Jupiter) | 5.14.2 | Motor de pruebas: anotaciones, aserciones y ciclo de vida | Unitarias y de integración | `mvn test` y `mvn verify` | No |
| Mockito | 5.18.0 | Dobles de prueba para aislar la clase bajo prueba de sus dependencias | Unitarias | `mvn test` | No |
| Cucumber | 7.34.9 | Requisitos en lenguaje natural (Gherkin) ejecutados como tests | Funcionales y de aceptación | `mvn test` | No |
| Testcontainers | 1.21.4 | Infraestructura real (PostgreSQL) levantada y destruida desde el propio test | Integración | `mvn verify` | Sí |
| JaCoCo | 0.8.14 | Mide qué líneas y ramas ejecutan los tests | Métrica, no es una prueba | `mvn verify` | No |
| SonarQube | Plugin 3.9.1.2184 | Análisis estático: bugs, code smells, vulnerabilidades y cobertura | Métrica, no es una prueba | `mvn sonar:sonar` | Sí, para levantar el servidor |

### 8.1 Dónde encaja cada una

**Tabla 8.2**

| Pregunta | Respuesta |
|---|---|
| Quiero probar una clase sola, rápido | JUnit |
| Esa clase depende de un repositorio o de un servicio externo | JUnit y Mockito |
| Quiero que el requisito lo lea alguien de negocio | Cucumber |
| Quiero probar contra una base de datos real sin instalarla | Testcontainers |
| Quiero saber qué partes del código no estoy probando | JaCoCo |
| Quiero una foto de la deuda técnica del proyecto | SonarQube |

### 8.2 Mock, stub y los demás dobles de prueba

Los cinco tipos que define el taller, en su orden.

**Tabla 8.3**

| Tipo | Definición del taller |
|---|---|
| Dummy | Se usan solo para cumplir con la firma del método, pero no tienen comportamiento |
| Stub | Configura el comportamiento. Devuelve valores predefinidos en llamadas específicas |
| Spy | Registran llamadas para ser verificadas después |
| Mock | Permiten definir expectativas y verificar interacciones |
| Fake | Implementaciones simples y funcionales para pruebas |

### 8.3 Cucumber frente a JUnit

**Tabla 8.4**

| JUnit: tests unitarios | Cucumber: tests funcionales |
|---|---|
| Prueban una clase o un método | Prueban un comportamiento que el negocio reconoce |
| Los lee el equipo de desarrollo | Los puede leer cualquiera del equipo |
| Muy rápidos, se escriben muchos | Más lentos, pocos escenarios clave |

No se sustituyen: Cucumber dice qué debe pasar y JUnit cubre los detalles.

### 8.4 Alternativas a los dobles de prueba para la base de datos

**Tabla 8.5**

| | BD embebida | Docker a mano | Testcontainers |
|---|---|---|---|
| Qué es | H2 o SQLite en memoria | `docker-compose` con la BD real | La BD real en Docker, gestionada desde el propio test |
| A favor | Rápida, no hay que instalar nada | Misma BD que producción | Arranca y se destruye sola |
| En contra | No es la BD de producción, el SQL puede comportarse distinto | Hay que levantarla antes y limpiar los datos entre tests | Necesita Docker en la máquina |

### 8.5 Un framework de tests por lenguaje

**Tabla 8.6**

| JUnit 5 (Java) | NUnit (C# / .NET) | pytest (Python) |
|---|---|---|
| `@Test` | `[Test]` | `def test_algo():` |
| `assertEquals(esperado, real)` | `Assert.That(real, Is.EqualTo(esperado))` | `assert real == esperado` |
| `@ParameterizedTest` | `[TestCase(...)]` | `@pytest.mark.parametrize` |

Las ideas son las mismas en los tres: AAA, FIRST y Red-Green-Refactor. Solo cambia la sintaxis.

## 9. El entregable: kata Store

El enunciado sale de la diapositiva 91 y del `README.md` del repositorio.

**Tabla 9.1**

| Elemento | Datos |
|---|---|
| Usuarios | Id, nombre y apellidos |
| Pedidos | Id de pedido, id de usuario, estado y precio |
| Estados | `DRAFT` → `PROCESSED` → `DISPATCHED` → `DELIVERED` |

### 9.1 Qué hay que entregar

**Tabla 9.2**

| # | Requisito |
|---|---|
| 1 | Un registro de pedidos desarrollado con TDD: tests antes que el código, ciclo Red-Green-Refactor, pruebas unitarias, al menos una de integración o end-to-end, y todo en verde después de refactorizar |
| 2 | Análisis con SonarQube en local con al menos un 80 % de cobertura, con captura de pantalla en el `README.md` |
| 3 | Tests con JUnit 5 y Mockito |
| 4 | Respetar los principios de buenos tests: FIRST, AAA, un comportamiento por test y nombres descriptivos |
| 5 | Opcional: un ejemplo con Cucumber y otro con Testcontainers |

Es obligatorio hacer un commit en cada fase (rojo, verde y refactor) para que el ciclo se vea en el historial. Como mínimo al principio, a mitad y al final. El taller recomienda empezar el mensaje por la fase, por ejemplo `red: shouldStartInDraftStatus`.

### 9.2 Criterios de evaluación

**Tabla 9.3**

| Criterio | Puntos |
|---|---|
| Ciclo TDD visible en el historial | 2,5 |
| Calidad de los tests | 2 |
| Uso correcto de Mockito | 1,5 |
| Funcionalidad y requisitos | 1,5 |
| Prueba de integración o end-to-end | 1 |
| SonarQube con cobertura ≥ 80 % | 1 |
| Código limpio | 0,5 |
| **Total** | **10** |
| Extra: Cucumber | +0,5 |
| Extra: Testcontainers | +1,0 |

La nota mínima para aprobar es 5. Son suspenso directo: que el proyecto no compile, que haya tests en rojo o que el historial no muestre el ciclo TDD.

### 9.3 Cómo se entrega

La forma de entrega solo aparece en la diapositiva 92, no en el `README.md` del proyecto.

**Tabla 9.4**

| Punto | Lo que dice la diapositiva |
|---|---|
| Vía | Entrega por correo |
| Qué se manda | Un correo con el enlace a la entrega en GitHub |
| A quién | A la dirección de la ponente, `ana.garcia@nextdigital.es`, que es la misma que aparece en su diapositiva de presentación |
| Peso | Supone el 100 % de la nota |
| Nota mínima | 5 |
| Nota máxima | 10, y la parte opcional suma 1,5 puntos sobre lo que se tenga |

Es decir, lo que se entrega es el enlace al repositorio, no un comprimido con el código. De ahí que el historial de commits pese 2,5 puntos: quien corrige va a entrar en GitHub a mirar la secuencia de commits.

Tres requisitos marcados como necesarios en esa misma diapositiva:

**Tabla 9.5**

| Requisito | Detalle |
|---|---|
| Commits por fase | Uno en cada fase (rojo, verde y refactor) para que el ciclo se vea en el historial. Basta con hacerlo al principio del desarrollo, a la mitad y al final |
| Que compile | Entregar un proyecto que compile |
| Sin tests en rojo | No entregar con tests fallando |

Y la lista de comprobación previa que añade el `README.md` del proyecto:

**Tabla 9.6**

| Comprobación |
|---|
| `mvn clean verify` termina en `BUILD SUCCESS` |
| El historial de commits muestra las fases rojo, verde y refactor |
| La cobertura en SonarQube es ≥ 80 % y la captura está en el `README.md` |
| No hay ningún token ni contraseña en el repositorio |
| Los tests siguen el patrón AAA y tienen nombres que explican el comportamiento |

## 10. Documentos de esta carpeta

**Tabla 10.1**

| Documento | Contenido |
|---|---|
| `01-resumen-curso.md` | Este documento: el mapa general del taller |
| `02-junit5.md` | JUnit 5, con la comparativa frente a JUnit 6 y la tabla de todas las anotaciones |
| `03-junit6.md` | El mismo recorrido, pero en JUnit 6.1.x |
| `04-mockito.md` | Dobles de prueba y API de Mockito |
| `05-cucumber.md` | Gherkin, steps y runner |
| `06-testcontainers.md` | PostgreSQL real en los tests de integración |
| `07-sonarqube-jacoco.md` | Cobertura y análisis estático |
| `08-verificacion-fuentes.md` | Tabla de afirmación, fuente y estado de verificación de toda esta documentación |
