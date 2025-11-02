package co.edu.umanizales.people.model;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

// Collections, Streams, Exceptions
public class Company {
    private final List<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee e) {
        employees.add(e);
    }

    public List<String> listNames() {
        return employees.stream()
                .map(Employee::getName)
                .collect(Collectors.toList());
    }

    public void showEmployees() {
        try {
            if (employees.isEmpty()) {
                throw new Exception("There are no registered employees");
            }
            employees.forEach(e -> System.out.println(e.introduce()));
        } catch (Exception ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
}
