package org.kata.store;

import org.kata.store.domain.User;
import org.kata.store.repository.UserRepository;

import java.util.HashMap;
import java.util.Map;

/*
 * Para qué sirve: es una implementación de UserRepository que guarda los usuarios en un Map en memoria.
 *
 * los datos se guardan y se recuperan como lo haría un repositorio real, pero sin necesitar base de datos ni Docker, y la prueba sigue siendo rápida y repetible (FIRST).
 * Los datos no persisten: desaparecen al terminar la prueba.
 *
 * Está en src/test porque es soporte de las pruebas.
 */

/**
 * Repositorio de usuarios en memoria para pruebas de integración.
 */
public class InMemoryUserRepository implements UserRepository {
    private final Map<Long, User> users = new HashMap<>();

    /**
     * Guarda el usuario en memoria. Si ya existía uno con el mismo id, lo sustituye.
     *
     * @param user el usuario a guardar
     */
    @Override
    public void save(User user) {
        users.put(user.id(), user);
    }

    /**
     * Verifica si hay un usuario guardado con el id dado.
     *
     * @param id el id del usuario
     * @return true si el usuario existe, false en caso contrario
     */
    @Override
    public boolean existsById(long id) {
        return users.containsKey(id);
    }
}