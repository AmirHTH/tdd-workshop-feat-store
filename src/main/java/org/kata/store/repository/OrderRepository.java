package org.kata.store.repository;

import org.kata.store.domain.Order;

import java.util.Optional;

/*
 * TODO: Almacén de pedidos.
 *
 * Igual que UserRepository: en los tests unitarios de los servicios se sustituye por un doble de prueba.
 *
 * Pista: con verify() de Mockito puedes comprobar que el servicio guarda el pedido con los datos correctos,
 * y con never() que NO lo guarda cuando la validación falla.
 */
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
