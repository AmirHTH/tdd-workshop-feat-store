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

/*
 * TODO: Tests unitarios de UserService con Mockito.
 *
 * El UserRepository es una dependencia: aquí se sustituye por un mock, nunca por la implementación real.
 *
 * Ideas de tests:
 *   - shouldSaveNewUser                      -> verify(userRepository).save(...)
 *   - shouldRejectUserWithDuplicatedId       -> stub: when(...).thenReturn(true) + assertThrows
 *   - shouldNotSaveUserWithDuplicatedId      -> verify(userRepository, never()).save(any())
 *
 * Pista: puedes crear los mocks con mock(UserRepository.class) o con
 * @ExtendWith(MockitoExtension.class) y @Mock.
 */

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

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

    @Test
    void shouldSaveNewUserConstructor() {
        // Arrange
        UserService userService = new UserService(userRepository);

        // Act
        userService.register(1L, "Ana", "García");

        // Assert
        verify(userRepository).save(any(User.class));
    }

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
