# SonarQube y JaCoCo

Las dos herramientas con las que el taller mide la calidad del código. JaCoCo calcula la cobertura y SonarQube la muestra junto con el análisis estático. En el entregable valen 1 punto: cobertura mínima del 80 % y captura de pantalla en el `README.md`.

## 1. Qué hace cada una

**Tabla 1.1**

| | JaCoCo | SonarQube |
|---|---|---|
| Qué es | Java Code Coverage, mide qué líneas y ramas ejecutan tus tests | Plataforma de análisis estático que detecta errores, vulnerabilidades y deuda técnica |
| Qué produce | Un informe en `target/site/jacoco` y el fichero de datos `target/jacoco.exec` | Un dashboard con métricas de calidad |
| Cómo se relacionan | Genera el dato de cobertura | Lo lee y lo muestra en su dashboard |
| ¿Necesita Docker? | No | Sí, para levantar el servidor |

Lo que aporta SonarQube, según el taller: análisis automático de bugs, code smells y vulnerabilidades, integración con JaCoCo para la cobertura, soporte multilenguaje, integración con CI/CD (Jenkins, GitHub Actions, GitLab CI/CD), dashboards y reglas personalizables.

Docker aparece en el taller como la tercera pieza: empaqueta una aplicación con todo lo que necesita, da el mismo resultado en cualquier máquina y aquí levanta SonarQube y PostgreSQL sin instalarlos, con un solo comando.

## 2. Qué mide el análisis de código

**Tabla 2.1**

| Indicador | Qué detecta |
|---|---|
| Complejidad ciclomática | Métodos con demasiadas ramas |
| Cobertura de código | Porcentaje de código fuente que se ejecuta durante las pruebas |
| Tamaño de método y clase (LOC) | Métodos y clases demasiado largos |
| Código duplicado | Bloques repetidos |

### 2.1 El ejemplo de complejidad ciclomática

El taller enseña el mismo método antes y después. La versión de complejidad alta encadena `if` anidados dentro de otros `if` y un `switch`, acumulando ramas. La versión de complejidad baja extrae cada caso a su propio método:

```java
public String processOrder(int orderType, boolean isPriority, double amount, String customerType) {

    if (orderType == 1) {
        return processStandardOrder(isPriority, amount);
    }
    if (orderType == 2) {
        return processVipOrder(customerType, amount);
    }
    return processBulkOrder(amount);
}
```

Es el mismo refactor que recomienda el apartado de code smells: condicionales anidados resueltos con retornos tempranos.

### 2.2 El aviso sobre la cobertura

El taller insiste en esto y conviene tenerlo presente en el entregable: no se hacen tests para buscar alta cobertura, sino para probar funcionalidad. Una cobertura alta no garantiza calidad si los tests no validan correctamente los resultados. Es un indicador, no un objetivo.

## 3. Montarlo en local

### 3.1 Paso 1: levantar SonarQube y PostgreSQL con Docker

El proyecto ya trae el `docker-compose.yml` en la raíz.

**Tabla 3.1**

| Servicio | Imagen | Detalle |
|---|---|---|
| `sonar` | `sonarqube:lts-community` | Expone el puerto 9000 |
| `sonar-db` | `postgres:15` | Base de datos de SonarQube, usuario, contraseña y base `sonar` / `sonar` / `sonarqube` |

```bash
docker-compose up
```

SonarQube queda en http://localhost:9000, con usuario y contraseña por defecto `admin` / `admin`.

Si `docker-compose up` falla por `vm.max_map_count`, el `README.md` del proyecto indica ejecutar `sudo sysctl -w vm.max_map_count=262144`.

### 3.2 Paso 2: generar un token

**Tabla 3.2**

| Paso | Dónde |
|---|---|
| 1 | Entrar en http://localhost:9000 con `admin` / `admin` |
| 2 | Ir a "My Account" y después a "Security" |
| 3 | Crear un token de tipo "User token" con un nombre, por ejemplo "test" |
| 4 | Copiar el token, porque solo se muestra una vez |

### 3.3 Paso 3: configurar el análisis

El fichero `sonar-project.properties` del proyecto ya está preparado:

```properties
sonar.projectKey=kata-store
sonar.projectName=kata-store
sonar.host.url=http://localhost:9000
sonar.language=java
sonar.sourceEncoding=UTF-8
sonar.tests=src/test/java
sonar.java.binaries=target/classes
sonar.test.inclusions=**/*Test.java
sonar.junit.reportPaths=target/surefire-reports
sonar.jacoco.reportPaths=target/jacoco.exec
```

Una diferencia importante entre las diapositivas y el proyecto: el taller escribe el token en el fichero con `sonar.login=TU_TOKEN_SONAR` y lo pasa en la línea de comandos con `-Dsonar.login`. El `README.md` del proyecto usa `-Dsonar.token`. La documentación de SonarSource marca `sonar.login` como parámetro deprecado y dice que `sonar.token` lo sustituye, así que lo correcto hoy es `sonar.token`. Además, el fichero del proyecto no contiene ningún token, que es justo lo que pide la lista de comprobación previa a la entrega: no subir ningún token ni contraseña al repositorio.

### 3.4 Paso 4: los plugins del `pom.xml`

**Tabla 3.3**

| Plugin | Versión en el `pom.xml` | Versión en las diapositivas | Para qué |
|---|---|---|---|
| `maven-surefire-plugin` | 3.5.2 | 3.5.2 | Ejecuta los tests unitarios |
| `maven-failsafe-plugin` | 3.5.2 | No aparece | Ejecuta las pruebas de integración `*IT` |
| `sonar-maven-plugin` | 3.9.1.2184 | 3.9.1.2184 | Lanza el análisis |
| `jacoco-maven-plugin` | 0.8.14 | 0.8.10 | Mide la cobertura |

La configuración de JaCoCo tiene dos ejecuciones, y las dos hacen falta:

**Tabla 3.4**

| Ejecución | Goal | Fase | Qué hace |
|---|---|---|---|
| Primera | `prepare-agent` | Por defecto | Engancha el agente de JaCoCo a la JVM de los tests, que es lo que permite registrar qué se ejecuta |
| Segunda, con id `report` | `report` | `verify` | Genera el informe a partir de los datos recogidos |

### 3.5 Paso 5: ejecutar el análisis

```bash
mvn clean verify sonar:sonar -Dsonar.token=TU_TOKEN
```

**Tabla 3.5**

| Dónde mirar el resultado | URL |
|---|---|
| Informe de JaCoCo | `target/site/jacoco/index.html` |
| Dashboard de SonarQube | http://localhost:9000, proyecto `kata-store` |

El comando que aparece en las diapositivas es `mvn clean verify sonar:sonar -Dsonar.login=TU_TOKEN_AQUI`, con el parámetro antiguo.

## 4. Resumen de comandos del proyecto

**Tabla 4.1**

| Comando | Qué ejecuta | ¿Necesita Docker? |
|---|---|---|
| `mvn test` | Tests unitarios y escenarios de Cucumber | No |
| `mvn verify` | Lo anterior y las pruebas de integración `*IT`, más el informe de JaCoCo | Solo si se usa Testcontainers |
| `mvn clean verify sonar:sonar -Dsonar.token=TU_TOKEN` | Análisis en SonarQube con la cobertura de JaCoCo | Sí |

## 5. Para la entrega

**Tabla 5.1**

| Comprobación | Estado esperado |
|---|---|
| `mvn clean verify` | Termina en `BUILD SUCCESS` |
| Cobertura en SonarQube | 80 % o más |
| Captura de pantalla | Pegada en el `README.md`, sustituyendo la línea comentada del final |
| Tokens y contraseñas | Ninguno en el repositorio |
