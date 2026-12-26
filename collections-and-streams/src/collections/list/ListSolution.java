package collections.list;

import java.util.ArrayList;
import java.util.List;

public class ListSolution {
    static void main() {

        List<String> carts = new ArrayList<>();
        carts.add("Mouse");
        carts.add("Keyboard");
        carts.add("Webcam");
        carts.add("Keyboard");

        System.out.println("Get: " + carts.get(2));
        System.out.println(carts.contains("Mouse"));

        carts.addFirst("Monitor");
        carts.remove("Keyboard");
        // carts.remove(4);

        for (String cart : carts) {
            System.out.println(cart);
        }

        carts.forEach(s -> {
            System.out.println("Cart: " + s);
        });
    }
}
