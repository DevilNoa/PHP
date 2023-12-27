package org.example.costs;

import java.util.List;

public class Revenue {
    private final double amount;
    private final String editionType;

    public Revenue(double amount, String editionType) {
        this.amount = amount;
        this.editionType = editionType;
    }

    public double getAmount() {
        return amount;
    }

    public String getEditionType() {
        return editionType;
    }

    public static double calculateRevenue(List<Revenue> revenues) {
        double totalRevenue = 0;
        for (Revenue revenue : revenues) {
            totalRevenue += revenue.getAmount();
//            System.out.println("Revenue Amount in Revenue.java: " + revenue.getAmount());
        }
        return totalRevenue;
    }

}