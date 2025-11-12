package org.example.day4practise;

import java.util.*;

public class EmployeeSortExample {
    public static void main(String[] args) {
        // Create list of employees
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(101, "Alice", 55000));
        employees.add(new Employee(102, "Bob", 45000));
        employees.add(new Employee(103, "Charlie", 70000));
        employees.add(new Employee(104 , "Lee", 20000));

        // Sort by salary using Comparator
        Collections.sort(employees, (e1, e2) -> Double.compare(e1.salary, e2.salary));

        // Print sorted employees
        for (Employee emp : employees) {
            System.out.println(emp);
        }
    }
}