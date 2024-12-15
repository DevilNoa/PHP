package org.example.costs;

import org.example.editions.Edition;
import org.example.employees.Employee;

import java.util.List;

public class SalaryCalculation {
    public double calculateTotalSalary(List<Employee> employees, List<Revenue> revenues) {
        double totalSalary = 0;

        for (Employee employee : employees) {
            totalSalary += employee.calculateSalary(revenues);
        }

        return totalSalary;
    }
}
