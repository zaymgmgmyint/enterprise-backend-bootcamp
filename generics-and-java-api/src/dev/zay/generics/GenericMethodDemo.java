package dev.zay.generics;

import java.util.List;

public class GenericMethodDemo {

    static <T> T firstOrDefault (List<T> items, T fallback) {
        return items.isEmpty() ? fallback : items.get(0);
    }

    static String firstOrDefault1 (List<String> items, String fallback) {
        return items.isEmpty() ? fallback : items.get(0);
    }

    static Integer firstOrDefault2 (List<Integer> items, int fallback) {
        return items.isEmpty() ? fallback : items.get(0);
    }

    static void main() {

        List<String> cart = List.of("Mouse", "Keyoard");
        List<String> emptyCart = List.of();
        List<Integer> prices = List.of(350, 1200);
        List<Integer> tax = List.of();

        // Without generic
        System.out.println(firstOrDefault1(cart, "(empty)"));
        System.out.println(firstOrDefault2(prices, 0));
        System.out.println(firstOrDefault2(tax, 0));

        // With generic
        System.out.println(firstOrDefault(cart, "(empty)"));
        System.out.println(firstOrDefault(emptyCart, "(empty)"));
        System.out.println(firstOrDefault(prices, 0));
        System.out.println(firstOrDefault(tax, 0));
    }

}
