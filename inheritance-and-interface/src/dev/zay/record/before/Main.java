package dev.zay.record.before;

import java.util.Objects;

public class Main {

    static void main() {

        String name = "zay";
        String address = "52 Street";

        Person person1 = new Person(name, address);
        Person person2 = new Person(name, address);

        System.out.println("Getter: " + person1.getName());

        System.out.println("Equal: " + Objects.equals(person1, person2));

        System.out.println("Hashcode: " + person1.hashCode());
        System.out.println("HashCode: " + Objects.equals(person1.hashCode(), person2.hashCode()));

        System.out.println("To String: " + person1.toString());
    }
}
