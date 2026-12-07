package org.kata.store.repository;

import org.kata.store.domain.User;

/**
 * Interfaz que define las operaciones de persistencia para los usuarios.
 */
public interface UserRepository {
        /**
         * Guarda un usuario en el repositorio.
         *
         * @param user el usuario a guardar
         */
        void save(User user);

        /**
         * Verifica si existe un usuario con el ID dado.
         *
         * @param id el ID del usuario
         * @return true si el usuario existe, false en caso contrario
         */
        boolean existsById(long id);
}
