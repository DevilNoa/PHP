package org.example.employees;

import org.example.costs.Revenue;

import java.util.List;

public class PressOperator extends Employee {
    public PressOperator(String type, int basePay) {
        super(type, basePay);
    }

    @Override
    public int calculateSalary(List<Revenue> revenues) {

        return super.calculateSalary(revenues);
    }
}