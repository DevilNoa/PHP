package org.example.paper;

public class Paper {
    private final String type;
    private final double basePriceA5;
    private final double sizeIncreasePercentage;

    public Paper(String type, double basePriceA5, double sizeIncreasePercentage) {
        if (type == null || type.isBlank()) {
            throw new IllegalArgumentException("Paper type cannot be empty.");
        }
        if (basePriceA5 <= 0) {
            throw new IllegalArgumentException("The A5 base price must be positive.");
        }
        if (sizeIncreasePercentage < 0) {
            throw new IllegalArgumentException("The size increase percentage cannot be negative.");
        }

        this.type = type;
        this.basePriceA5 = basePriceA5;
        this.sizeIncreasePercentage = sizeIncreasePercentage;
    }

    public String getType() {
        return type;
    }

    public double getBasePriceA5() {
        return basePriceA5;
    }

    public double getSizeIncreasePercentage() {
        return sizeIncreasePercentage;
    }

    public double calculatePrice(int paperSize) {
        if (paperSize < 1 || paperSize > 5) {
            throw new IllegalArgumentException("Paper size must be between A1 and A5.");
        }

        int increasesFromA5 = 5 - paperSize;
        double multiplier = Math.pow(1 + sizeIncreasePercentage / 100, increasesFromA5);
        return basePriceA5 * multiplier;
    }
}
