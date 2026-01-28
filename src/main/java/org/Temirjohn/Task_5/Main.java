package org.Temirjohn.Task_5;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Money pricePhone = Money.of("1000", "USD");
        Money priceCase = Money.of("49.50", "USD");

        OrderItem item1 = new OrderItem("iPhone 15", 1, pricePhone);
        OrderItem item2 = new OrderItem("Case", 2, priceCase);

        List<OrderItem> cart = new ArrayList<>();
        cart.add(item1);
        cart.add(item2);

        Order order = new Order(cart);

        System.out.println("Order ID: " + order.getId());
        System.out.println("Items count: " + order.getItems().size());
        System.out.println("Total: " + order.totalAmount());
    }
}
