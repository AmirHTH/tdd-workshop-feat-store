package org.kata.store.service;

import org.kata.store.domain.Order;
import org.kata.store.domain.OrderStatus;
import org.kata.store.repository.OrderRepository;
import org.kata.store.repository.UserRepository;


/**
 * Servicio para gestionar los pedidos de la tienda.
 */
public class OrderService {
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    /**
     * Constructor de la clase OrderService.
     *
     * @param userRepository  el repositorio de usuarios
     * @param orderRepository el repositorio de pedidos
     */
    public OrderService(UserRepository userRepository, OrderRepository orderRepository) {
        this.userRepository = userRepository;
        this.orderRepository = orderRepository;
    }

    /**
     * Crea un pedido nuevo en estado DRAFT para un usuario existente y lo guarda.
     *
     * @param orderId el identificador del pedido
     * @param userId  el identificador del usuario que hace el pedido
     * @param price   el precio del pedido
     * @return el pedido creado
     * @throws IllegalArgumentException si el usuario no existe o si los datos del pedido no son válidos
     */
    public Order createOrder(long orderId, long userId, double price) {
        if (!userRepository.existsById(userId)) {
            throw new IllegalArgumentException("User does not exist");
        }
        Order order = new Order(orderId, userId, price);
        orderRepository.save(order);
        return order;
    }

    /**
     * Avanza un pedido al siguiente estado (DRAFT, PROCESSED, DISPATCHED, DELIVERED) y lo guarda.
     *
     * @param orderId el identificador del pedido
     * @throws IllegalArgumentException si el pedido no existe
     * @throws IllegalStateException    si el pedido ya está entregado
     */
    public void advanceOrder(long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Order does not exist"));
        if (order.getStatus() == OrderStatus.DELIVERED) {
            throw new IllegalStateException("Order already delivered");
        }
        OrderStatus nextStatus = OrderStatus.values()[order.getStatus().ordinal() + 1];
        order.changeStatusTo(nextStatus);
        orderRepository.save(order);
    }
}
