package org.example.costs;

import org.example.editions.Edition;
import org.example.employees.Employee;

import java.util.List;

public class SalaryCalculation {
    public double calculateSalary(Employee employee, List<Edition> editions) {
        double totalSalary = 0;

        for (Edition edition : editions) {
            totalSalary += edition.calculateCost();
        }
//        System.out.println("Total salary for all the  " + employee.getType() + " is " + totalSalary);
        return totalSalary;
    }
}
