package dev.zay.java.api.stringbuilder;

public class PerformanceTest {
    static void main() {

        long startTime, endTime;

        // String
        String str = "Java";
        startTime = System.currentTimeMillis();
        for (int i = 0; i < 10000; i++) {
            str += " Dev Portal";
        }
        endTime = System.currentTimeMillis();
        System.out.println("String time: " + (endTime - startTime) + "ms");

        // StringBuilder
        StringBuilder sb = new StringBuilder("Java");
        startTime = System.currentTimeMillis();
        for (int i = 0; i < 10000; i++) {
            sb.append(" Dev Portal");
        }
        endTime = System.currentTimeMillis();
        System.out.println("StringBuilder time: " + (endTime - startTime) + "ms");

        // StringBuffer
        StringBuffer sbf = new StringBuffer("Java");
        startTime = System.currentTimeMillis();
        for (int i = 0; i < 10000; i++) {
            sbf.append(" Dev Portal");
        }
        endTime = System.currentTimeMillis();
        System.out.println("StringBuffer time: " + (endTime - startTime) + "ms");



    }
}
