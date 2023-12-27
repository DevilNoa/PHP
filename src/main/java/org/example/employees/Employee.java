package org.example.employees;

import org.example.costs.Revenue;

import java.util.List;

public abstract class Employee {
    private final String type;
    private final double basePay;

    public Employee(String type, double basePay) {
        this.type = type;
        this.basePay = basePay;
    }

    public String getType() {
        return type;
    }

    public double getBasePay() {
        return basePay;
    }

    public abstract double calculateSalary(List<Revenue> revenues);
}
