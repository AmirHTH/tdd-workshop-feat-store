package org.kata.store.repository;

import org.kata.store.domain.Order;

import java.util.Optional;


/**
 * Requisitos:
 *   - Guardar un pedido.
 *   - Buscar un pedido por id.
 */
public interface OrderRepository {

    /**
     * Guarda un pedido.
     * @param order el pedido a guardar
     */
    void save(Order order);

    /**
     * Busca un pedido por id.
     * @param id id del pedido
     * @return Optional con el pedido si existe, o vacío si no existe.
     */
    Optional<Order> findById(long id);
}
