
package jdbcpracticals;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;

public class Practical50_51 {

    static class EmployeeRecord {
        int id;
        String name;
        double salary;

        EmployeeRecord(int id, String name, double salary) {
            this.id = id;
            this.name = name;
            this.salary = salary;
        }

        void display() {
            System.out.println(id + " " + name + " " + salary);
        }
    }

    public static void main(String[] args) {

        ArrayList<EmployeeRecord> employees = new ArrayList<EmployeeRecord>();

        employees.add(new EmployeeRecord(1, "Aman", 30000));
        employees.add(new EmployeeRecord(2, "Riya", 45000));
        employees.add(new EmployeeRecord(3, "Karan", 25000));
        employees.add(new EmployeeRecord(4, "Neha", 50000));

        System.out.println("Employee Records:");

        for (EmployeeRecord e : employees) {
            e.display();
        }

        // Sorting using Anonymous Comparator
        Collections.sort(employees, new Comparator<EmployeeRecord>() {
            public int compare(EmployeeRecord e1, EmployeeRecord e2) {
                return Double.compare(e1.salary, e2.salary);
            }
        });

        System.out.println("\nSorting using Comparator:");

        for (EmployeeRecord e : employees) {
            e.display();
        }

        // Sorting using Lambda Expression
        employees.sort((e1, e2) ->
            Double.compare(e1.salary, e2.salary));

        System.out.println("\nSorting using Lambda:");

        for (EmployeeRecord e : employees) {
            e.display();
        }

        // Predicate
        Predicate<EmployeeRecord> p = new Predicate<EmployeeRecord>() {
            public boolean test(EmployeeRecord e) {
                return e.salary > 30000;
            }
        };

        System.out.println("\nSalary Greater Than 30000:");

        for (EmployeeRecord e : employees) {
            if (p.test(e)) {
                e.display();
            }
        }

        // Function
        Function<EmployeeRecord, String> f =
            new Function<EmployeeRecord, String>() {
                public String apply(EmployeeRecord e) {
                    return e.name;
                }
            };

        System.out.println("\nEmployee Names:");

        for (EmployeeRecord e : employees) {
            System.out.println(f.apply(e));
        }

        // Consumer
        Consumer<EmployeeRecord> c =
            new Consumer<EmployeeRecord>() {
                public void accept(EmployeeRecord e) {
                    e.display();
                }
            };

        System.out.println("\nUsing Consumer:");

        for (EmployeeRecord e : employees) {
            c.accept(e);
        }
    }
}
