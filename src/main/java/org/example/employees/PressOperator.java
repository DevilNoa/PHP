package org.example.employees;

import org.example.costs.Revenue;

import java.util.List;

public class PressOperator extends Employee {
    public PressOperator(String type, double basePay) {
        super(type, basePay);
    }

    @Override
    public double calculateSalary(List<Revenue> revenues) {
        return getBasePay();
    }
}