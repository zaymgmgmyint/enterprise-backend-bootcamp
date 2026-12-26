package streams;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupDemo {

    static void main() {
        List<Order> orders = List.of(
                new Order("ORD-1", 300, OrderStatus.NEW),
                new Order("ORD-2", 1500, OrderStatus.PAID),
                new Order("ORD-3", 800, OrderStatus.NEW),
                new Order("ORD-4", 2000, OrderStatus.SHIPPED));

        // How many order does each status have?
        Map<OrderStatus, Long> perStatus = orders.stream()
                .collect(Collectors.groupingBy(
                        Order::status, // the key
                        Collectors.counting() // the value
                ));
        for (OrderStatus status : OrderStatus.values()) {
            long count = perStatus.get(status);
            System.out.println(status + ": " + count);
        }

    }
}
