package dev.zay.java.api.formatting;

public class StringFormatDemo {

    static void main() {

        int value = 42;
        String result = String.format("The value is %d", value);
        System.out.println(result);

        int age = 25;
        String formatted = String.format("I am %d years old", age);
        System.out.println(formatted);

        System.out.println(String.format("Price Tag: %s, %d THB", "Mouse", 350));

        System.out.println(String.format("Hello, %s %s", "Ethan", "Zay"));

        System.out.println(String.format("The price is $%.2f", 19.991));

        System.out.println(String.format("Positive: %+d, Negative %+d", 42, -42));

        System.out.println(String.format("%04d", 7));

        System.out.println(String.format("Price: %,d", 10000000));
    }
}
