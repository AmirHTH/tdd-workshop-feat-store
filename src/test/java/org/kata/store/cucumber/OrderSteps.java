package org.kata.store.cucumber;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.kata.store.InMemoryOrderRepository;
import org.kata.store.InMemoryUserRepository;
import org.kata.store.domain.Order;
import org.kata.store.domain.OrderStatus;
import org.kata.store.service.OrderService;
import org.kata.store.service.UserService;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Steps de Cucumber para los escenarios del registro de pedidos.
 * Usa los servicios reales con repositorios en memoria, sin mocks.
 */
public class OrderSteps {
    private final InMemoryUserRepository userRepository = new InMemoryUserRepository();
    private final InMemoryOrderRepository orderRepository = new InMemoryOrderRepository();
    private final UserService userService = new UserService(userRepository);
    private final OrderService orderService = new OrderService(userRepository, orderRepository);

    @Given("un usuario con id {long} llamado {string} {string}")
    public void unUsuarioConIdLlamado(long id, String name, String surname) {
        userService.register(id, name, surname);
    }

    @When("el usuario {long} crea el pedido {long} de {double} euros")
    public void elUsuarioCreaElPedidoDeEuros(long userId, long orderId, double price) {
        orderService.createOrder(orderId, userId, price);
    }

    @Then("el pedido {long} está en estado {string}")
    public void elPedidoEstaEnEstado(long orderId, String expectedStatus) {
        Order order = orderRepository.findById(orderId).orElseThrow();
        assertEquals(OrderStatus.valueOf(expectedStatus), order.getStatus());
    }
}

