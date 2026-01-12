package se.lexicon;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class StreamDemo {

    void main() {

        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        List<Integer> evenNumbers = numbers.stream() // converted collection to stream or sequence of data
                .filter( (number) -> number % 2 == 0) // filter is an intermediate operation and generates a new stream
                .filter((number -> number > 4))
                .toList(); // toList is a terminal operation and returns a list

        System.out.println("evenNumbers = " + evenNumbers);


        List<Employee> employees = Arrays.asList(
                new Employee("Anna", "Engineering", 30, 60000),
                new Employee("Erik", "Engineering", 35, 70000),
                new Employee("Karin", "HR", 28, 50000),
                new Employee("Lars", "HR", 40, 45000),
                new Employee("Sofia", "Finance", 32, 65000),
                new Employee("Gustav", "Finance", 25, 55000),
                new Employee("Ingrid", "Engineering", 45, 80000),
                new Employee("Oskar", "Engineering", 29, 62000),
                new Employee("Maja", "HR", 33, 52000),
                new Employee("Nils", "Finance", 38, 68000),
                new Employee("Astrid", "Engineering", 27, 58000),
                new Employee("Sven", "HR", 42, 47000),
                new Employee("Elin", "Finance", 31, 64000),
                new Employee("Johan", "Engineering", 36, 72000),
                new Employee("Linnea", "HR", 26, 48000)
        );


        // Filter employees in the "Engineering" department earning more than 60k
      List<Employee> filteredList = employees.stream()
                .filter( (employee -> employee.getDepartment().equals("Engineering")))
                .filter(employee -> employee.getSalary() > 60000)
                .toList();

        filteredList.forEach( employee -> System.out.println("employee: " + employee));

        // TODO: Get Employee names and sorted by salary

        // TODO: Get unique departments

        // TODO: Calculate total salary expense

        // TODO: add more as needed


    }
}
