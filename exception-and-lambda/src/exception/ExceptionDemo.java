package exception;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ExceptionDemo {

    static void main() {
        String[] inputs = {"500", null, "-20"};

        for (String input : inputs) {
            try {
                // code that may throw an exception
                int amount = parseAmount(input);
            } catch (NumberFormatException e) {
                // code to handle the exception
                // e.printStackTrace();
                System.out.println("Not a number: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Bad amount: " + e.getMessage());
            } catch (Exception e) {
                e.printStackTrace();
                System.out.println("Exception: " + e.getMessage());
            }
            finally {
                // code that will always execute
                System.out.println(" checked: " + input);
            }
        }
    }

//    static int parseAmount(String txt) {
//
//        // int total = 0 / 0;
//
//        int amount = Integer.parseInt(txt); // "abc" failed here
//
//        if (amount <= 0) {
//            throw new IllegalArgumentException("Must be above 0");
//        }
//
//        return amount;
//    }

    static int parseAmount(String txt) throws IOException {

        // int total = 0 / 0;

        Path path = Path.of("example.txt");
        Files.writeString(path, "Hello, Java");

        int amount = Integer.parseInt(txt); // "abc" failed here

        if (amount <= 0) {
            throw new NumberAboveZeroException("Number must be above 0");
        }

        return amount;
    }
}
