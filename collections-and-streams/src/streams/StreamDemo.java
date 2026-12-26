package streams;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class StreamDemo {

    static void main(String[] args) {

        List<Order> orders = List.of(
                new Order("ORD-1", 300, OrderStatus.NEW),
                new Order("ORD-2", 1500, OrderStatus.PAID),
                new Order("ORD-3", 800, OrderStatus.NEW),
                new Order("ORD-4", 2000, OrderStatus.SHIPPED)
        );

        // Loop
        List<String> cheap = new ArrayList<>();
        for (Order order : orders) {
            if (order.total() < 1000) {
                cheap.add(order.id());
            }
        }
        Collections.sort(cheap);
        System.out.println("Cheap orders: " + cheap);

        // Stream, Which order are 1000 or more
        List<String> big = orders.stream()
                .filter(order -> order.total() >= 1000)
                .map(Order::id)
                .sorted()
                .toList();
        System.out.println("Big orders: " + big);

        // How many are not shipped?
        long open = orders.stream()
                .filter(order -> order.status() != OrderStatus.SHIPPED)
                .count();
        System.out.println("Open orders: " + open);

        // Is any order paid?
        boolean anyPaid = orders.stream()
                .anyMatch(order -> order.status() == OrderStatus.PAID);
        System.out.println("Any paid orders: " + anyPaid);

        // Total sales
        int sales = orders.stream()
                .mapToInt(Order::total)
                .sum();
        System.out.println("Total sales: " + sales);

    }
}
