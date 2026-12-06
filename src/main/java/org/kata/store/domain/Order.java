package org.kata.store.domain;

/*
 * TODO: Pedido de la tienda.
 *
 * Datos: id de pedido, id de usuario, estado (OrderStatus) y precio.
 *
 * Requisitos (escribe primero el test de cada uno):
 *   - Un pedido nuevo empieza en estado DRAFT.
 *   - El precio tiene que ser mayor que 0.
 *   - Cambia de estado siguiendo el flujo descrito en OrderStatus.
 *
 * Pista: para el precio, piensa en los casos límite (0, negativo, decimales).
 * Un @ParameterizedTest te ahorra repetir tests casi iguales.
 */
public class Order {
    private long orderId;
    private long userId;
    private double price;
    private OrderStatus status;

    public Order(long orderId, long userId, double price) {
        this.orderId = orderId;
        this.userId = userId;
        this.status = OrderStatus.DRAFT;

        if (price <= 0) {
            throw new IllegalArgumentException("Price must be greater than 0");
        }
        this.price = price;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void changeStatusTo(OrderStatus givenOrderStatus) {
        if (status == OrderStatus.DRAFT && givenOrderStatus == OrderStatus.PROCESSED) {
            status = givenOrderStatus;
            return;
        }
        if (status == OrderStatus.PROCESSED && givenOrderStatus == OrderStatus.DISPATCHED) {
            status = givenOrderStatus;
            return;
        }
        if (status == OrderStatus.DISPATCHED && givenOrderStatus == OrderStatus.DELIVERED) {
            status = givenOrderStatus;
            return;
        }
        throw new IllegalStateException(
                "Cannot change status from " + status + " to " + givenOrderStatus);
    }

}
