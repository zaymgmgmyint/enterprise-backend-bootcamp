package comparator;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ComparatorDemo {

    record Employee (String name, int age, int salary) {}

/*    static class SalaryComparator implements Comparator<Employee> {
        @Override
        public int compare(Employee o1, Employee o2) {
            return Integer.compare(o1.salary, o2.salary);
        }
    }*/

    static void print (String title, List<Employee> employees) {
        System.out.println(title);
        for (Employee employee : employees) {
            System.out.println(employee.name + " " + employee.salary);
        }
    }

    static void main() {
        List<Employee> employees = new ArrayList<>(List.of(
                new Employee("Su", 28, 50000),
                new Employee("Min", 25, 60000),
                new Employee("Aye", 30, 40000),
                new Employee("Bo", 30, 60000)
        ));

/*        employees.sort(new SalaryComparator());
        print("1. Salary with a calss", employees);*/

        employees.sort((e1, e2) -> Integer.compare(e1.salary, e2.salary));
        print("2. Salary, with a lambda", employees);

        employees.sort(Comparator.comparing(Employee::salary));
        print("3. Salary, short form", employees);

        employees.sort(Comparator.comparing(Employee::name));
        print("4. Name, short form", employees);

        employees.sort(Comparator.comparingInt(Employee::salary)
                .reversed()
                .thenComparing(Employee::name)
        );
        print("2. Highest salary first, then name", employees);


    }

}
