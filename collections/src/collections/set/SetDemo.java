package collections.set;

import java.util.HashSet;
import java.util.Set;

public class SetDemo {
    static void main() {

        Set<String> usedCopupons = new HashSet<>();

        usedCopupons.add("SAVE10");
        usedCopupons.add("FRESHIP");

        boolean added = usedCopupons.add("SAVE10");
        System.out.println("Already there? -> " + added);
        System.out.println("Size: " + usedCopupons.size());

        Set<Student> members = new HashSet<>();
        Student student1 = new Student(1, "ethan");
        Student student2 = new Student(1, "ethan");
        System.out.println("Student already there? -> " + student1.equals(student2));

        members.add(student1);
        members.add(student2);
        System.out.println("Member: " + members.size());

        Set<Product> viewed = new HashSet<>();
        viewed.add(new Product(1, "Mouse"));
        viewed.add(new Product(1, "Mouse"));
        System.out.println("Viewed: " + viewed.size());


    }
}
