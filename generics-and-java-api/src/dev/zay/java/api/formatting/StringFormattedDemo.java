package dev.zay.java.api.formatting;

public class StringFormattedDemo {

    static void main() {

        String name = "Ethan";
        int items = 3;
        double total = 45.5;

        String message = "Customer %s bought %d items for $%.2f"
                .formatted(name, items, total);
        System.out.println(message);

        String json = """
                {
                    "user": "%s",
                    "items": %d
                }
                """.formatted(name, items);
        System.out.println(json);

        System.out.println("Total: $%.2f".formatted(19.995));
    }
}
