package dev.zay.record.after;

import java.util.Objects;

public class Main {

    static void main() {
        String name = "Ethan";
        String address = "52 Street";

        Person person1 = new Person(name, address);
        Person person2 = new Person(name, address);

        System.out.println("Getter: " + person1.name());
        System.out.println("Equal: " + Objects.equals(person1, person2));
        System.out.println("Hashcode: " + Objects.equals(person1.hashCode(), person2.hashCode()));
        System.out.println("Tostring: " + person1.toString());
    }
}
