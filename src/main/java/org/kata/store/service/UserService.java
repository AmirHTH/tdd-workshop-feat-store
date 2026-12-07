package org.kata.store.service;

import org.kata.store.domain.User;
import org.kata.store.repository.UserRepository;

/**
 * Servicio para gestionar usuarios de la tienda.
 */
public class UserService {
    private final UserRepository userRepository;

    /**
     * Constructor de la clase UserService.
     *
     * @param userRepository el repositorio de usuarios
     */
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Registra un nuevo usuario en el sistema.
     *
     * @param user el usuario a registrar
     * @throws IllegalArgumentException si el usuario ya existe
     */
    public void register(User user) {
        if (userRepository.existsById(user.id())) {
            throw new IllegalArgumentException("User already exists");
        }
        userRepository.save(user);
    }

    /**
     * Registra un nuevo usuario en el sistema a partir de sus datos.
     *
     * @param id      el identificador del usuario
     * @param name    el nombre del usuario
     * @param surname los apellidos del usuario
     * @throws IllegalArgumentException si el usuario ya existe
     */
    public void register(long id, String name, String surname) {
        register(new User(id, name, surname));
    }

}
