package collections.list;

import java.util.ArrayList;
import java.util.List;

public class ListDemo {
    static void main() {
        List<String> carts = new ArrayList<>();
        carts.add("Mouse");
        carts.add("Keyboard");
        carts.add("Monuse"); // repeats are allowed

        System.out.println(carts.get(0)); // by position
        System.out.println(carts.contains("Keyboard"));

        carts.forEach(item -> System.out.println("* " + item));

        carts.add("Webcam");
        System.out.println("Get first: " + carts.getFirst());

        carts.removeIf(item -> item.startsWith("Mo")); // safe removal
        carts.forEach(item -> System.out.println("- " + item));
    }
}
