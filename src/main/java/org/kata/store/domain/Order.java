package org.kata.store.domain;

/*
 * Pedido de la tienda.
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

/**
 * Clase que representa un pedido en la tienda.
 * Contiene información sobre el pedido, como su ID, ID de usuario, precio y estado.
 * Permite cambiar el estado del pedido siguiendo un flujo específico.
 */
public class Order {
    private final long orderId;
    private final long userId;
    private final double price;
    private OrderStatus status;

    /**
     * Constructor de la clase Order.
     *
     * @param orderId ID del pedido, debe ser mayor que 0.
     * @param userId  ID del usuario, debe ser mayor que 0.
     * @param price   Precio del pedido, debe ser mayor que 0.
     * @throws IllegalArgumentException si alguno de los parámetros es menor o igual a 0.
     */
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
    /**
     * Verifica que un valor sea mayor que cero.
     *
     * @param value     Valor a verificar.
     * @param fieldName Nombre del campo para el mensaje de error.
     * @throws IllegalArgumentException si el valor es menor o igual a 0.
     */
    private static void requireGreaterThanZero(double value, String fieldName) {
        if (value <= 0) {
            throw new IllegalArgumentException(fieldName + " must be greater than 0");
        }
    }

    /**
     * Cambia el estado del pedido al siguiente estado permitido.
     *
     * @param givenOrderStatus El nuevo estado al que se desea cambiar.
     * @throws IllegalStateException si se intenta cambiar a un estado no permitido.
     */
    public void changeStatusTo(OrderStatus givenOrderStatus) {
        if (givenOrderStatus.ordinal() != status.ordinal() + 1) {
            throw new IllegalStateException(
                    "Cannot change status from " + status + " to " + givenOrderStatus);
        }
        status = givenOrderStatus;
    }
}