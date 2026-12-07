package org.kata.store.domain;

/*
 * TODO: Usuario de la tienda.
 *
 * Datos: id, nombre y apellidos.
 *
 * Requisitos (escribe primero el test de cada uno):
 *   - El nombre y los apellidos son obligatorios: ni nulos ni vacíos.
 *   - Si no se cumple, se lanza una excepción con un mensaje claro.
 */
/**
 * Clase que representa un usuario de la tienda.
 */
public class User {
    private final long id;
    private final String name;
    private final String surname;

    public User(long id, String name, String surname) {
        requireNotEmpty(name, "Name");
        requireNotEmpty(surname, "Surname");
        if (id <= 0) {
            throw new IllegalArgumentException("User id must be greater than 0");
        }

        this.id = id;
        this.name = name;
        this.surname = surname;
    }

    private static void requireNotEmpty(String value, String fieldName) {
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException(fieldName + " is required");
        }
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }
}
