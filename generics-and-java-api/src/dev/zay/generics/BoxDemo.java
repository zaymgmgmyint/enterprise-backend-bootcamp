package dev.zay.generics;

import java.sql.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class BoxDemo {

    static void main() {

        Box<Product> parcel = new Box<>(new Product("Mouse", 100));
        Box<String> note = new Box<>("Happy Birthday");

        Product product = parcel.getItem(); // no cast needed
        System.out.println(product.name());
        System.out.println(note.getItem().length());

        // Product product1 = note.getItem(); // compile error

        note.setItem("Thank you!");
        System.out.println(note.getItem());

        List<String> names = new ArrayList<>(List.of("a", "b", "c"));
        List<Integer> numbers = new ArrayList<>(List.of(1, 2, 3, 4));

    }
}
