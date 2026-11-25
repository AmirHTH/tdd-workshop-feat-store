# Mockito

Mockito es la librería de dobles de prueba del taller. Sirve para aislar la clase que se está probando de sus dependencias, que en el entregable son `UserRepository` y `OrderRepository`.

## 1. Para qué sirve un doble de prueba

El taller los define como objetos que imitan el comportamiento de dependencias reales. Facilitan pruebas unitarias aisladas y evitan dependencias externas como bases de datos o servicios HTTP. El ejemplo que da es exactamente el del entregable: un test de `OrderService` no debería depender de una base de datos real para verificar su funcionalidad.

### 1.1 Los cinco tipos de doble

**Tabla 1.1**

| Tipo | Definición del taller | Cuándo se usa |
|---|---|---|
| Dummy | Se usa solo para cumplir con la firma del método, pero no tiene comportamiento | Rellenar un parámetro que el test no mira |
| Stub | Configura el comportamiento, devuelve valores predefinidos en llamadas específicas | Cuando se comprueba el estado resultante |
| Spy | Registra llamadas para ser verificadas después | Cuando interesa el objeto real pero también saber qué se le llamó |
| Mock | Permite definir expectativas y verificar interacciones | Cuando se comprueba el comportamiento |
| Fake | Implementación simple y funcional para pruebas | Un repositorio en memoria, por ejemplo |

La distinción que más se usa en el entregable es la de stub frente a mock, y el taller la explica con dos diapositivas enfrentadas.

**Tabla 1.2**

| | Stub (estado) | Mock (comportamiento) |
|---|---|---|
| Qué hace | Devuelve respuestas predefinidas para facilitar el test | Verifica comportamientos e interacciones |
| Qué se comprueba | El resultado de la acción | Que se llamó a la dependencia |
| Ejemplo del taller | El ojo de halcón dice que entra y comprobamos el marcador resultante | El ojo de halcón dice que entra y comprobamos que el partido envió el marcador al panel |
| Aserción | `assertEquals("fifteen-love", match.score())` | `verify(scoreboard).display("fifteen-love")` |

Los dos ejemplos completos, de las diapositivas 78 y 79:

```java
@Test
@DisplayName("Stub (estado): el ojo de halcón dice que entra y ...")
void stubChecksResultingState() {
    // Arrange
    when(hawkEye.isBallIn()).thenReturn(true);

    // Act
    match.resolvePlayerOneShot();

    // Assert
    assertEquals("fifteen-love", match.score());
}
```

```java
@Test
@DisplayName("Mock (comportamiento): el ojo de halcón dice que entra ... marcador al panel")
void mockChecksInteractionWithDependency() {
    // Arrange
    when(hawkEye.isBallIn()).thenReturn(true);

    // Act
    match.resolvePlayerOneShot();

    // Assert
    verify(scoreboard).display("fifteen-love");
}
```

Fíjate en que el Arrange y el Act son idénticos. Lo único que cambia es qué se considera la prueba: el estado o la interacción.

## 2. Mockito en este proyecto

**Tabla 2.1**

| Artefacto | Versión en el `pom.xml` | Versión en las diapositivas | Para qué está |
|---|---|---|---|
| `org.mockito:mockito-core` | 5.18.0 | 5.15.2 | La librería en sí |
| `org.mockito:mockito-junit-jupiter` | 5.18.0 | 5.10.0 | La integración con JUnit 5, que aporta `MockitoExtension` |

Las dos van con `<scope>test</scope>`. Las versiones del proyecto son más recientes que las de las diapositivas, cosa normal porque el esqueleto se preparó después.

## 3. Crear los dobles

Hay dos formas, y el esqueleto del entregable menciona las dos.

### 3.1 De forma programática

```java
HawkEye dummyHawkEye = mock(HawkEye.class);
```

`mock(Class<T> classToMock)` crea e inicializa una instancia simulada de la clase o interfaz indicada.

### 3.2 Con anotaciones

```java
@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;
}
```

`@ExtendWith(MockitoExtension.class)` viene de `mockito-junit-jupiter` y es lo que hace que las anotaciones de Mockito se procesen al arrancar cada test.

### 3.3 Anotaciones de Mockito

**Tabla 3.1**

| Anotación | Qué hace |
|---|---|
| `@Mock` | Marca un campo como mock |
| `@Spy` | Envuelve la instancia del campo en un spy |
| `@InjectMocks` | Marca el campo en el que hay que inyectar los mocks creados |
| `@Captor` | Crea un `ArgumentCaptor` de forma abreviada sobre un campo |
| `@ExtendWith(MockitoExtension.class)` | No es de Mockito sino de JUnit, pero es la que activa todo lo anterior |

Alternativa sin la extensión de JUnit: `MockitoAnnotations.openMocks(this)` inicializa los campos anotados.

## 4. Configurar el comportamiento (stubbing)

**Tabla 4.1**

| Construcción | Qué hace |
|---|---|
| `when(...).thenReturn(...)` | Devuelve un valor predefinido |
| `when(...).thenThrow(...)` | Lanza una excepción en ciertas condiciones |
| `doReturn(...)`, `doThrow(...)`, `doNothing()`, `doAnswer(...)`, `doCallRealMethod()` | Las variantes que se escriben delante, necesarias sobre todo con métodos `void` y con spies |

Los dos ejemplos del taller:

```java
when(hawkEye.isBallIn()).thenReturn(false);

when(hawkEye.isBallIn()).thenThrow(
    new HawkEyeUnavailableException("Ojo de halcón sin conexión"));
```

## 5. Verificar interacciones

**Tabla 5.1**

| Método | Qué comprueba |
|---|---|
| `verify(mock).method(args)` | Que el método fue llamado |
| `verify(mock, times(n))` | Que se llamó exactamente n veces |
| `never()` | Que no se llamó nunca |
| `atLeast(n)` y `atLeastOnce()` | Que se llamó al menos n veces, o al menos una |
| `atMost(n)` y `atMostOnce()` | Que se llamó como máximo n veces, o como máximo una |
| `only()` | Que fue la única llamada que recibió el mock |
| `verifyNoInteractions(mock)` | Que el mock no recibió ninguna llamada |
| `verifyNoMoreInteractions(mock)` | Que no quedan llamadas sin verificar |
| `inOrder(mocks...)` | Verificación en orden entre varios mocks |
| `timeout(ms)` y `after(ms)` | Verificaciones con tiempo, para código asíncrono |

Ejemplos del taller:

```java
// verificar llamada a un método específico
verify(scoreboard).display("fifteen-love");

// con el número de llamadas
verify(scoreboard, times(3)).display(anyString());
```

`anyString()` es un matcher de argumentos. Los matchers viven en `org.mockito.ArgumentMatchers` y permiten verificar o stubear de forma flexible cuando no interesa el valor exacto. El esqueleto del entregable usa `any()` en `verify(orderRepository, never()).save(any())`.

## 6. Spy frente a mock

La diferencia, con los dos ejemplos literales del taller.

**Tabla 6.1**

| | Spy | Mock |
|---|---|---|
| Comportamiento del objeto | No altera el comportamiento real del objeto espiado | Altera el comportamiento real del objeto |
| En el ejemplo de la lista | La lista guarda los elementos y `size()` devuelve 1 | La lista no guarda nada y `size()` se queda en 0 |

```java
// Spy
List<String> list = spy(new ArrayList<>());
list.add("Hello");
verify(list).add("Hello");
assertEquals(1, list.size());
```

```java
// Mock
List<String> mockedList = mock(ArrayList.class);
mockedList.add("Hello");
mockedList.add("World!");
verify(mockedList).add("Hello");
verify(mockedList).add("World!");
assertEquals(0, mockedList.size());
```

## 7. Cómo aplica al entregable

El esqueleto deja escritos los tests que se esperan y con qué técnica se resuelve cada uno.

**Tabla 7.1**

| Test propuesto | Técnica |
|---|---|
| `shouldSaveNewUser` | `verify(userRepository).save(...)` |
| `shouldRejectUserWithDuplicatedId` | Stub con `when(...).thenReturn(true)` y después `assertThrows` |
| `shouldNotSaveUserWithDuplicatedId` | `verify(userRepository, never()).save(any())` |
| `shouldCreateOrderInDraftForExistingUser` | Stub del usuario existente y `verify` del save |
| `shouldRejectOrderForUnknownUser` | Stub con `existsById` a `false` y `assertThrows` |
| `shouldNotSaveOrderWhenUserDoesNotExist` | `verify(orderRepository, never()).save(any())` |
| `shouldRejectOrderWithInvalidPrice` | Validación del dominio, no hace falta mock |
| `shouldAdvanceOrderToNextStatus` | Comprobación de estado |
| `shouldRejectInvalidStatusTransition` | `assertThrows` |

### 7.1 Reglas de uso que se evalúan

El criterio de evaluación sobre Mockito vale 1,5 puntos y dice textualmente que se mira esto:

**Tabla 7.2**

| Regla | Detalle |
|---|---|
| Mockear solo las dependencias | Los repositorios, nunca la clase que se está probando |
| `verify` con criterio | Se usa cuando se comprueba un comportamiento, no por costumbre |
| Inyección por constructor | Los servicios reciben los repositorios por constructor, que es lo que permite pasarles un doble en el test |
| Nada de mocks en la prueba de integración | En `OrderRegistryIT` se conectan las piezas reales |
