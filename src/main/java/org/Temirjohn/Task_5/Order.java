package org.Temirjohn.Task_5;

import java.time.Instant;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.UUID;

public final class Order {
    private final UUID id;
    private final Instant createdAt;
    private final List<OrderItem> items;

    public Order(List<OrderItem> items) {
        Objects.requireNonNull(items);
        if (items.isEmpty()) {throw new IllegalArgumentException("Order must contain at least one item");}
        this.id = UUID.randomUUID();
        this.createdAt = Instant.now();
        this.items = List.copyOf(items);
    }

    public Money totalAmount() {
        Money total = Money.zero("USD");

        if (!items.isEmpty()) {
            Money firstCost = items.get(0).cost();

            total = firstCost;

            for (int i = 1; i < items.size(); i++) {
                total = total.add(items.get(i).cost());
            }
        }
        return total;
    }

    public UUID getId() {
        return id;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Order order = (Order) o;
        return id.equals(order.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
