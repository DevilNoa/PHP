package org.example.discount;

public class DiscountCalculator {
    public double calculateRevenue(Discountable discountable) {
        double totalPrice = discountable.getPricePerCopy() * discountable.getCopies();

        if (discountable.getCopies() > discountable.getDiscountThreshold()) {
            return totalPrice * (1 - discountable.getDiscountPercentage() / 100);
        }

        return totalPrice;
    }
}
