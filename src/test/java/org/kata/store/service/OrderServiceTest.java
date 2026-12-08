package org.kata.store.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.kata.store.domain.Order;
import org.kata.store.domain.OrderStatus;
import org.kata.store.repository.OrderRepository;
import org.kata.store.repository.UserRepository;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

/*
 * TODO: Tests unitarios de OrderService con Mockito.
 *
 * UserRepository y OrderRepository son dependencias: se sustituyen por dobles de prueba.
 *
 * Ideas de tests:
 *   - shouldCreateOrderInDraftForExistingUser      -> stub del usuario existente + verify del save
 *   - shouldRejectOrderForUnknownUser              -> stub: existe = false + assertThrows
 *   - shouldNotSaveOrderWhenUserDoesNotExist       -> verify(orderRepository, never()).save(any())
 *   - shouldRejectOrderWithInvalidPrice
 *   - shouldAdvanceOrderToNextStatus
 *   - shouldRejectInvalidStatusTransition
 *
 * Recuerda la diferencia:
 *   - Stub: la dependencia devuelve un valor fijo y compruebas el resultado (estado).
 *   - Mock: compruebas con verify que el servicio llamó a la dependencia (comportamiento).
 */
@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    UserRepository userRepository;
    @Mock
    OrderRepository orderRepository;

    private OrderService orderService;

    @BeforeEach
    void setUp() {
        orderService = new OrderService(userRepository, orderRepository);
    }

    @Test
    void shouldCreateOrderInDraftForExistingUser() {
        // Arrange
        when(userRepository.existsById(10L)).thenReturn(true);

        // Act
        Order order = orderService.createOrder(1L, 10L, 50.0);

        // Assert
        assertEquals(OrderStatus.DRAFT, order.getStatus());
    }

    @Test
    void shouldRejectOrderForUnknownUser() {
        // Arrange
        when(userRepository.existsById(10L)).thenReturn(false);

        // Act
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> orderService.createOrder(1L, 10L, 50.0));

        // Assert
        assertEquals("User does not exist", exception.getMessage());
    }

    @Test
    void shouldNotSaveOrderWhenUserDoesNotExist() {
        // Arrange
        when(userRepository.existsById(10L)).thenReturn(false);

        // Act
        assertThrows(IllegalArgumentException.class,
                () -> orderService.createOrder(1L, 10L, 50.0));

        // Assert
        verify(orderRepository, never()).save(any(Order.class));
    }

    @Test
    void shouldSaveOrderWhenCreated() {
        // Arrange
        when(userRepository.existsById(10L)).thenReturn(true);

        // Act
        Order order = orderService.createOrder(1L, 10L, 50.0);

        // Assert
        verify(orderRepository).save(order);
    }

    @Test
    void shouldAdvanceOrderFromDraftToProcessed() {
        // Arrange
        Order order = new Order(1L, 10L, 50.0);
        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));

        // Act
        orderService.advanceOrder(1L);

        // Assert
        assertEquals(OrderStatus.PROCESSED, order.getStatus());
    }

    @Test
    void shouldAdvanceOrderFromProcessedToDispatched() {
        // Arrange
        Order order = new Order(1L, 10L, 50.0);
        order.changeStatusTo(OrderStatus.PROCESSED);
        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));

        // Act
        orderService.advanceOrder(1L);

        // Assert
        assertEquals(OrderStatus.DISPATCHED, order.getStatus());
    }

    @Test
    void shouldNotAdvanceDeliveredOrder() {
        // Arrange
        Order order = new Order(1L, 10L, 50.0);
        order.changeStatusTo(OrderStatus.PROCESSED);
        order.changeStatusTo(OrderStatus.DISPATCHED);
        order.changeStatusTo(OrderStatus.DELIVERED);
        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));

        // Act
        IllegalStateException exception = assertThrows(IllegalStateException.class,
                () -> orderService.advanceOrder(1L));

        // Assert
        assertEquals("Order already delivered", exception.getMessage());
    }

    @Test
    void shouldSaveOrderAfterAdvancing() {
        // Arrange
        Order order = new Order(1L, 10L, 50.0);
        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));

        // Act
        orderService.advanceOrder(1L);

        // Assert
        verify(orderRepository).save(order);
    }

    @Test
    void shouldRejectAdvanceWhenOrderNotFound() {
        // Arrange
        when(orderRepository.findById(1L)).thenReturn(Optional.empty());

        // Act
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> orderService.advanceOrder(1L));

        // Assert
        assertEquals("Order does not exist", exception.getMessage());
    }
}
