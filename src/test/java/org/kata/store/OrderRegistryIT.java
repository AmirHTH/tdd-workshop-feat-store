package org.kata.store;


import org.junit.jupiter.api.Test;
import org.kata.store.domain.Order;
import org.kata.store.domain.OrderStatus;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.kata.store.service.OrderService;
import org.kata.store.service.UserService;


/*
 * TODO: Prueba de integración (repositorio en memoria obligatorio, TestContainers opcional).
 *
 * A diferencia de los tests unitarios, aquí NO se usan mocks: se conectan las piezas reales
 * (servicios + repositorios) y se prueba un flujo completo. Por ejemplo:
 *
 *   dar de alta un usuario -> crear un pedido -> avanzarlo hasta DELIVERED -> comprobar su estado final
 *
 * Opciones:
 *   - Repositorios en memoria (lo mínimo).
 *   - Extra: repositorios con PostgreSQL probados con Testcontainers
 *     (@Testcontainers, @Container y PostgreSQLContainer; las dependencias ya están en el pom.xml).
 *
 * Las clases que terminan en IT las ejecuta maven-failsafe-plugin con `mvn verify`, no con `mvn test`.
 */
class OrderRegistryIT {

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
