package dev.zay.java.api.splitting;

public class CSVDemo {
    static void main() {
        String csvLine = "Alice,Smith,30,New York";
        String[] data = csvLine.split(",");

        for (String field : data) {
            System.out.println(field);
        }
    }
}
