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
    private final long orderId;
    private final long userId;
    private final double price;
    private OrderStatus status;

    public Order(long orderId, long userId, double price) {
        requireGreaterThanZero(orderId, "Order id");
        requireGreaterThanZero(userId, "User id");
        requireGreaterThanZero(price, "Price");

        this.orderId = orderId;
        this.userId = userId;
        this.price = price;
        this.status = OrderStatus.DRAFT;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public double getPrice() {
        return price;
    }

    public long getUserId() {
        return userId;
    }

    public long getOrderId() {
        return orderId;
    }

    private static void requireGreaterThanZero(double value, String fieldName) {
        if (value <= 0) {
            throw new IllegalArgumentException(fieldName + " must be greater than 0");
        }
    }

    public void changeStatusTo(OrderStatus givenOrderStatus) {
        if (givenOrderStatus.ordinal() != status.ordinal() + 1) {
            throw new IllegalStateException(
                    "Cannot change status from " + status + " to " + givenOrderStatus);
        }
        status = givenOrderStatus;
    }
}
