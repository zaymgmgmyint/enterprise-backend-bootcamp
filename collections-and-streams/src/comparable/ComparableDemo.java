package comparable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ComparableDemo {

    record Employee (String name, int age, int salary) implements Comparable<Employee> {
        @Override
        public int compareTo(Employee o) {
            return Integer.compare(age, o.age);
        }
    }

    record Product (String id, int price) implements Comparable<Product>{
        @Override
        public int compareTo(Product o) {
            return Integer.compare(this.price, o.price);
        }
    }


    static void print (String title, List<Employee> employees) {
        System.out.println(title);
        for (Employee e : employees) {
            System.out.println(e.name + " " + e.age);
        }
    }

    static void main(String[] args) {
        List<Employee> employees = new ArrayList<>(List.of(
                new Employee("Su", 28, 50000),
                new Employee("Min", 25, 60000),
                new Employee("Aye", 30, 40000)
        ));

        List<Integer> ages = new ArrayList<>(List.of(2, 10, 4, 5));
        Collections.sort(ages);
        System.out.println(ages);

        Collections.sort(employees);
        print("1. Age, with a class", employees);

        List<Product> products = new ArrayList<>(List.of(
                new Product("ID-1", 10000),
                new Product("ID-2", 25000),
                new Product("ID_3", 4000)
        ));

        Collections.sort(products);

    }
}
