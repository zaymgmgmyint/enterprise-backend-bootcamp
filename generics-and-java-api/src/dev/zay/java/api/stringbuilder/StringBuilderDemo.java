package dev.zay.java.api.stringbuilder;

import java.util.List;

public class StringBuilderDemo {

    static void main() {

        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder
                .append("Dev")
                .append(" Profile");

        System.out.println(stringBuilder);

        List<String> carts = List.of("Mouse", "Keybaord", "Webcam");

        StringBuilder cartItems = new StringBuilder();
        int number = 1;
        for (String item : carts) {
            cartItems.append(number).append(". ").append(item).append("\n");
            number++;
        }
        System.out.println(cartItems);
    }
}
