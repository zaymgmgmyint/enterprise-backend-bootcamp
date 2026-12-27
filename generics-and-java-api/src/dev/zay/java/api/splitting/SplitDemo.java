package dev.zay.java.api.splitting;

public class SplitDemo {

    static void main() {

        /**
         * Split return as Array[]
         */
        String sentence = "Hello world from Java";
        String[] words = sentence.split(" ");

        for (String word : words) {
            System.out.println(word);
        }

        System.out.println("========");

        String programmingLanguages = "Java,Python;C++ Ruby";
        String[] languages = programmingLanguages.split("[,; ]+");
        for (String language : languages) {
            System.out.println(language);
        }

        String sentenceLimit = "first-second-third-fourth";
        String[] parts = sentenceLimit.split("-", 3);
        for (String part : parts) {
            System.out.println(part);
        }
    }
}
