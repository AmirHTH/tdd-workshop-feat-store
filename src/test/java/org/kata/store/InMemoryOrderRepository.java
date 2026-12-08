package org.kata.store;

import org.kata.store.domain.Order;
import org.kata.store.repository.OrderRepository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/*
 * Implementación de OrderRepository que guarda los pedidos en un Map en memoria.
 *
 * En lugar de en una base de datos. Es un "fake": una implementación simple y funcional pensada solo para pruebas.
 * Los datos se borran al terminar la prueba, así que cada test empieza con un repositorio vacío.
 * Está en src/test porque es soporte de las pruebas.
 */

/**
 * Repositorio de pedidos en memoria para pruebas de integración.
 */
public class InMemoryOrderRepository implements OrderRepository {
    private final Map<Long, Order> orders = new HashMap<>();

    /**
     * Guarda el pedido en memoria. Si ya existía uno con el mismo id, lo sustituye.
     *
     * @param order el pedido a guardar
     */
    @Override
    public void save(Order order) {
        orders.put(order.getOrderId(), order);
    }

    /**
     * Busca un pedido por su id.
     *
     * @param id el id del pedido
     * @return el pedido si existe, o un Optional vacío en caso contrario
     */
    @Override
    public Optional<Order> findById(long id) {
        return Optional.ofNullable(orders.get(id));
    }
}