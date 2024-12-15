package org.example.discount;

public class DiscountCalculator {
    public double applyDiscount(double baseCost, Discountable discountable) {
        double discount = discountable.getDiscount();
        return baseCost * (1 - discount / 100);
    }
}
