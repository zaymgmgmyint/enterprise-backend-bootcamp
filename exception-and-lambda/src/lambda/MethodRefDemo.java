package lambda;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

public class MethodRefDemo {
    static void main() {
        Product mouse = new Product("Mouse", 350);
        Product monitor = new Product("AOC", 1500);


        // the lambda
        Function<Product, String> nameShort = Product::name;

        Consumer<String> printer = System.out::println;

        Function<String, Integer> toNumber = Integer::parseInt;


        printer.accept(nameShort.apply(mouse));
        printer.accept(nameShort.apply(monitor));

        System.out.println(Integer.parseInt("42"));
        System.out.println(toNumber.apply("42"));


        List<String> languages = List.of("Java", "TypeScript", "SQL", "Python");

        // Traditional loop
        for (String language : languages) {
            // Sorting code
            System.out.println(language);
        }

        // Method reference loop
        languages.forEach(System.out::println);

        languages.stream()
                .sorted()
                .forEach(System.out::println);

    }
}
