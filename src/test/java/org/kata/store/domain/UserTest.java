package org.kata.store.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

/*
 * Ideas de tests:
 *   - shouldCreateUserWithIdNameAndSurname
 *   - shouldRejectEmptyName
 *   - shouldRejectNullSurname
 *
 * Pista: assertThrows(...) te devuelve la excepción, así puedes comprobar también su mensaje.
 */
/**
 * Clase de pruebas unitarias para la clase User.
 */
class UserTest {

    /**
     * Test que verifica que se puede crear un usuario con un id, nombre y apellidos válidos.
     */
    @Test
    void shouldCreateUserWithIdNameAndSurname() {
        // Arrange
        long id = 1L;
        String name = "Ana";
        String surname = "García";

        // Act
        User user = new User(id, name, surname);

        // Assert
        assertAll(
                () -> assertEquals(id, user.getId()),
                () -> assertEquals(name, user.getName()),
                () -> assertEquals(surname, user.getSurname()));
    }

    /**
     * Test que verifica que se lanza una excepción al intentar crear un usuario con un nombre nulo o vacío.
     *
     * @param invalidName el nombre inválido (nulo o vacío) que se probará
     */
    @ParameterizedTest
    @NullAndEmptySource
    void shouldRejectNullOrEmptyName(String invalidName) {
        // Arrange
        long id = 1L;
        String surname = "García";

        // Act
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new User(id, invalidName, surname));

        // Assert
        assertEquals("Name is required", exception.getMessage());
    }

    /**
     * Test que verifica que se lanza una excepción al intentar crear un usuario con un apellido nulo o vacío.
     *
     * @param invalidSurname el apellido inválido (nulo o vacío) que se probará
     */
    @ParameterizedTest
    @NullAndEmptySource
    void shouldRejectNullOrEmptySurname(String invalidSurname) {
        // Arrange
        long id = 1L;
        String name = "Ana";

        // Act
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new User(id, name, invalidSurname));

        // Assert
        assertEquals("Surname is required", exception.getMessage());
    }

    /**
     * Test que verifica que se lanza una excepción al intentar crear un usuario con un id menor o igual a cero.
     *
     * @param invalidId el id inválido (menor o igual a cero) que se probará
     */
    @ParameterizedTest
    @ValueSource(longs = {0, -1})
    void shouldRejectIdLowerOrEqualThanZero(long invalidId) {
        // Arrange
        String name = "Ana";
        String surname = "García";

        // Act
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new User(invalidId, name, surname));

        // Assert
        assertEquals("User id must be greater than 0", exception.getMessage());
    }
}
