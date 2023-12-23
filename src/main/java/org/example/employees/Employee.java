package org.example.employees;

import org.example.costs.Revenue;

import java.util.List;

public abstract class Employee {
    private final String type;
    private final int basePay;

    public Employee(String type, int basePay) {
        this.type = type;
        this.basePay = basePay;
    }

    public String getType() {
        return type;
    }

    public int getBasePay() {
        return basePay;
    }

    public int calculateSalary() {
        return basePay;
    }

    public int calculateSalary(List<Revenue> revenues) {
        return basePay;
    }
}
