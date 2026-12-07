package org.kata.store.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

/*
 * TODO: Tests unitarios de Order y de su flujo de estados.
 *
 * Empieza aquí: es la parte sin dependencias, la más fácil para arrancar el ciclo Red -> Green -> Refactor.
 *
 * Ideas de tests (uno por comportamiento, de uno en uno):
 *   - shouldStartInDraftStatus
 *   - shouldMoveFromDraftToProcessed
 *   - shouldNotSkipFromDraftToDispatched
 *   - shouldNotChangeStatusWhenDelivered
 *   - shouldRejectPriceLowerOrEqualThanZero  (prueba con @ParameterizedTest y @ValueSource)
 *
 * Recuerda:
 *   - Patrón AAA: // Arrange, // Act, // Assert.
 *   - Haz un commit en rojo, otro en verde y otro tras refactorizar.
 */
class OrderTest {

    @Test
    void shouldStartInDraftStatus() {
        // Arrange
        long orderId = 1L;
        long userId = 10L;
        double price = 50.0;

        // Act
        Order order = new Order(orderId, userId, price);

        // Assert
        assertEquals(OrderStatus.DRAFT, order.getStatus());
    }

    @ParameterizedTest
    @ValueSource(doubles = {0, -1, -0.01})
    void shouldRejectPriceLowerOrEqualThanZero(double invalidPrice) {
        // Arrange
        long orderId = 1L;
        long userId = 10L;

        // Act
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new Order(orderId, userId, invalidPrice));

        // Assert
        assertEquals("Price must be greater than 0", exception.getMessage());
    }

    @ParameterizedTest
    @ValueSource(doubles = {1, 2.5, 100, Double.MAX_VALUE})
    void shouldAcceptPriceOverZero(double validPrice) {
        // Arrange
        long orderId = 1L;
        long userId = 10L;

        // Act
        Order order = new Order(orderId, userId, validPrice);

        // Assert
        assertEquals(validPrice, order.getPrice());
    }

    @Test
    void shouldMoveFromDraftToProcessed() {
        // Arrange
        Order order = new Order(1L, 10L, 50.0);

        // Act
        order.changeStatusTo(OrderStatus.PROCESSED);

        // Assert
        assertEquals(OrderStatus.PROCESSED, order.getStatus());
    }

    @Test
    void shouldNotSkipFromDraftToDispatched() {
        // Arrange
        Order order = new Order(1L, 10L, 50.0);

        // Act
        IllegalStateException exception = assertThrows(IllegalStateException.class,
                () -> order.changeStatusTo(OrderStatus.DISPATCHED));

        // Assert
        assertEquals("Cannot change status from DRAFT to DISPATCHED", exception.getMessage());
    }

    @Test
    void shouldNotMoveBackFromProcessedToDraft() {
        // Arrange
        Order order = new Order(1L, 10L, 50.0);
        order.changeStatusTo(OrderStatus.PROCESSED);

        // Act
        IllegalStateException exception = assertThrows(IllegalStateException.class,
                () -> order.changeStatusTo(OrderStatus.DRAFT));

        // Assert
        assertEquals("Cannot change status from PROCESSED to DRAFT", exception.getMessage());
    }
    @Test
    void shouldMoveFromProcessedToDispatched() {
        // Arrange
        Order order = new Order(1L, 10L, 50.0);
        order.changeStatusTo(OrderStatus.PROCESSED);

        // Act
        order.changeStatusTo(OrderStatus.DISPATCHED);

        // Assert
        assertEquals(OrderStatus.DISPATCHED, order.getStatus());
    }

    @Test
    void shouldMoveFromDispatchedToDelivered() {
        // Arrange
        Order order = new Order(1L, 10L, 50.0);
        order.changeStatusTo(OrderStatus.PROCESSED);
        order.changeStatusTo(OrderStatus.DISPATCHED);

        // Act
        order.changeStatusTo(OrderStatus.DELIVERED);

        // Assert
        assertEquals(OrderStatus.DELIVERED, order.getStatus());
    }

    @ParameterizedTest
    @EnumSource(OrderStatus.class)
    void shouldNotChangeStatusWhenDelivered(OrderStatus newStatus) {
        // Arrange
        Order order = new Order(1L, 10L, 50.0);
        order.changeStatusTo(OrderStatus.PROCESSED);
        order.changeStatusTo(OrderStatus.DISPATCHED);
        order.changeStatusTo(OrderStatus.DELIVERED);

        // Act
        IllegalStateException exception = assertThrows(IllegalStateException.class,
                () -> order.changeStatusTo(newStatus));

        // Assert
        assertEquals("Cannot change status from DELIVERED to " + newStatus, exception.getMessage());
    }

    @ParameterizedTest
    @ValueSource(longs = {0, -1})
    void shouldRejectOrderIdLowerOrEqualThanZero(long invalidOrderId) {
        // Arrange
        long userId = 10L;
        double price = 50.0;

        // Act
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new Order(invalidOrderId, userId, price));

        // Assert
        assertEquals("Order id must be greater than 0", exception.getMessage());
    }

    @ParameterizedTest
    @ValueSource(longs = {0, -1})
    void shouldRejectUserIdLowerOrEqualThanZero(long invalidUserId) {
        // Arrange
        long orderId = 1L;
        double price = 50.0;

        // Act
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new Order(orderId, invalidUserId, price));

        // Assert
        assertEquals("User id must be greater than 0", exception.getMessage());
    }
}
