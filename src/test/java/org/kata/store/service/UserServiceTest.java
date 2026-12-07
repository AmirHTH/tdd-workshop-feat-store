package org.kata.store.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.kata.store.domain.User;
import org.kata.store.repository.UserRepository;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Clase de prueba para UserService.
 */
@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    /**
     * Repositorio de usuarios simulado para las pruebas.
     */
    @Mock
    private UserRepository userRepository;

    /**
     * Prueba que verifica que se guarda un nuevo usuario correctamente.
     */
    @Test
    void shouldSaveNewUser() {
        // Arrange
        UserService userService = new UserService(userRepository);
        User user = new User(1L, "Ana", "García");

        // Act
        userService.register(user);

        // Assert
        verify(userRepository).save(user);
    }

    /**
     * Prueba que verifica que se guarda un nuevo usuario correctamente usando el constructor con datos.
     */
    @Test
    void shouldSaveNewUserConstructor() {
        // Arrange
        UserService userService = new UserService(userRepository);

        // Act
        userService.register(1L, "Ana", "García");

        // Assert
        verify(userRepository).save(any(User.class));
    }

    /**
     * Prueba que verifica que se lanza una excepción al intentar registrar un usuario con un ID duplicado.
     */
    @Test
    void shouldRejectUserWithDuplicatedId() {
        // Arrange
        User user = new User(1L, "Ana", "García");
        when(userRepository.existsById(user.id())).thenReturn(true);
        UserService userService = new UserService(userRepository);

        // Act
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> userService.register(user));

        // Assert
        assertEquals("User already exists", exception.getMessage());
    }

    /**
     * Prueba que verifica que se lanza una excepción al intentar registrar un usuario con un ID duplicado usando el constructor con datos.
     */
    @Test
    void shouldRejectDuplicatedIdWhenRegisteringWithUserData() {
        // Arrange
        when(userRepository.existsById(1L)).thenReturn(true);
        UserService userService = new UserService(userRepository);

        // Act
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> userService.register(1L, "Ana", "García"));

        // Assert
        assertEquals("User already exists", exception.getMessage());
    }

    /**
     * Prueba que verifica que no se guarda un usuario con un ID duplicado.
     */
    @Test
    void shouldNotSaveUserWithDuplicatedId() {
        // Arrange
        User user = new User(1L, "Ana", "García");
        when(userRepository.existsById(user.id())).thenReturn(true);
        UserService userService = new UserService(userRepository);

        // Act
        assertThrows(IllegalArgumentException.class, () -> userService.register(user));

        // Assert
        verify(userRepository, never()).save(any(User.class));
    }
}
