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
public record User(long id, String name, String surname) {
    /**
     * Constructor de la clase User.
     *
     * @param id      el identificador del usuario
     * @param name    el nombre del usuario
     * @param surname los apellidos del usuario
     * @throws IllegalArgumentException si el nombre o los apellidos son nulos o vacíos, o si el id es menor o igual a cero
     */
    public User {
        requireNotEmpty(name, "Name");
        requireNotEmpty(surname, "Surname");
        if (id <= 0) {
            throw new IllegalArgumentException("User id must be greater than 0");
        }

    }

    // ESTOS MÉTODOS AUXILIARES PODRÍAN ESTAR EN UNA CLASE VALIDATION UTILS, PERO PARA SIMPLICIDAD LOS MANTENEMOS AQUÍ.
    /**
     * Método auxiliar que verifica que un valor no sea nulo ni vacío.
     *
     * @param value     el valor a verificar
     * @param fieldName el nombre del campo (para el mensaje de error)
     * @throws IllegalArgumentException si el valor es nulo o vacío
     */
    private static void requireNotEmpty(String value, String fieldName) {
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException(fieldName + " is required");
        }
    }
}
