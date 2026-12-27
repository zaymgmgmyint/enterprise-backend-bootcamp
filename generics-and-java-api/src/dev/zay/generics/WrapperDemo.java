package dev.zay.generics;

import java.util.HashMap;
import java.util.Map;

public class WrapperDemo {
    static void main() {

        Map<String, Integer> stock = new HashMap<>();

        stock.put("Mouse", 12); // int becomes Integer (autoboxing)
        int mice = stock.get("Mouse"); // Integer becomes int (unboxing)

        int quantity = Integer.parseInt("42"); // text to number

    }
}
