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
        if (orderId <= 0) {
            throw new IllegalArgumentException("Order id must be greater than 0");
        }
        if (userId <= 0) {
            throw new IllegalArgumentException("User id must be greater than 0");
        }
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

    public double getPrice() {
        return price;
    }

    public void changeStatusTo(OrderStatus givenOrderStatus) {
        if (givenOrderStatus.ordinal() != status.ordinal() + 1) {
            throw new IllegalStateException(
                    "Cannot change status from " + status + " to " + givenOrderStatus);
        }
        status = givenOrderStatus;
    }


    public long getUserId() {
        return userId;
    }

    public long getOrderId() {
        return orderId;
    }
}
