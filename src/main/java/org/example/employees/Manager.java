package org.example.employees;

import org.example.costs.Revenue;

import java.util.List;

import static org.example.Main.calculateRevenue;

public class Manager extends Employee {

    private final int percentageOnBasicPay;
    private final int revenueThreshold;

    public Manager(String type, int basePay, int percentageOnBasicPay, int revenueThreshold) {
        super(type, basePay);
        this.percentageOnBasicPay = percentageOnBasicPay;
        this.revenueThreshold = revenueThreshold;
    }

    public int getPercentageOnBasicPay() {
        return percentageOnBasicPay;
    }

    public int getRevenueThreshold() {
        return revenueThreshold;
    }

    @Override
    public int calculateSalary(List<Revenue> revenues) {
        int currentRevenue = calculateRevenue(revenues);
        if (currentRevenue > revenueThreshold) {
            return super.calculateSalary() + (super.calculateSalary() * percentageOnBasicPay / 100);
        }
        return super.calculateSalary();
    }
}
