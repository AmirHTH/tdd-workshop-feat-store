package org.kata.store;


import org.junit.jupiter.api.Test;
import org.kata.store.domain.Order;
import org.kata.store.domain.OrderStatus;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.kata.store.service.OrderService;
import org.kata.store.service.UserService;

/**
 * Test de integración: registra un usuario, crea un pedido y lo entrega.
 */
class OrderRegistryIT {

    /**
     * Test de integración: registra un usuario, crea un pedido y lo entrega.
     */
    @Test
        void shouldDeliverOrderOfRegisteredUserAfterAdvancingThroughAllStatuses() {
            // Arrange
            InMemoryUserRepository userRepository = new InMemoryUserRepository();
            InMemoryOrderRepository orderRepository = new InMemoryOrderRepository();
            UserService userService = new UserService(userRepository);
            OrderService orderService = new OrderService(userRepository, orderRepository);
            userService.register(1L, "Ana", "García");

            // Act
            orderService.createOrder(100L, 1L, 50.0);
            orderService.advanceOrder(100L);
            orderService.advanceOrder(100L);
            orderService.advanceOrder(100L);

            // Assert
            Order delivered = orderRepository.findById(100L).orElseThrow();
            assertEquals(OrderStatus.DELIVERED, delivered.getStatus());
        }

}
