package dev.zay.java.api.splitting;

import dev.zay.java.api.formatting.StringFormatDemo;

public class URLDemo {

    static void main() {
        String url = "https://www.example.com/path/resource?query=java";
        String[] parts = url.split("/");

        for (String part : parts) {
            System.out.println(part);
        }
    }
}
