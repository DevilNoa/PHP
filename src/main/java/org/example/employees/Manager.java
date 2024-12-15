package org.example.employees;

import org.example.costs.Revenue;

import java.util.List;

import static org.example.costs.Revenue.calculateRevenue;

public class Manager extends Employee {

    private final double percentageOnBasicPay;
    private final int revenueThreshold;

    public Manager(String type, double basePay, double percentageOnBasicPay, int revenueThreshold) {
        super(type, basePay);
        this.percentageOnBasicPay = percentageOnBasicPay;
        this.revenueThreshold = revenueThreshold;
    }

    public double getPercentageOnBasicPay() {
        return percentageOnBasicPay;
    }

    public int getRevenueThreshold() {
        return revenueThreshold;
    }

    @Override
    public double calculateSalary(List<Revenue> revenues) {
        double currentRevenue = calculateRevenue(revenues);
        if (currentRevenue > getRevenueThreshold()) {
            double additionalPay = getBasePay() * getPercentageOnBasicPay() / 100;
            return getBasePay() + additionalPay;
        }
        return getBasePay();
    }
}