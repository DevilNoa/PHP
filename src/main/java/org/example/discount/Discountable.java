package org.example.discount;

public interface Discountable {
    int getCopies();

    double getPricePerCopy();

    int getDiscountThreshold();

    double getDiscountPercentage();
}
