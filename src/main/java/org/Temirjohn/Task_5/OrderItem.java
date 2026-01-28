package org.Temirjohn.Task_5;


import java.util.Objects;

public final class OrderItem {
    private final String productName;
    private final int quantity;
    private final Money unitPrice;

    public OrderItem(String productName, int quantity, Money unitPrice) {
        this.productName = Objects.requireNonNull(productName);
        this.unitPrice = Objects.requireNonNull(unitPrice);

        if (productName.isBlank()) {
            throw new IllegalArgumentException("Product name cannot be empty");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }

        this.quantity = quantity;
    }

    public Money cost() {
        return unitPrice.multiply(quantity);
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        OrderItem orderItem = (OrderItem) o;
        return quantity == orderItem.quantity && productName.equals(orderItem.productName) && unitPrice.equals(orderItem.unitPrice);
    }

    public int hashCode() {
        return Objects.hash(productName, quantity, unitPrice);
    }

}
