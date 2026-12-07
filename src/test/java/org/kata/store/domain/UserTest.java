package org.kata.store.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;

import static org.junit.jupiter.api.Assertions.*;

/*
 * TODO: Tests unitarios de User.
 *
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
}
