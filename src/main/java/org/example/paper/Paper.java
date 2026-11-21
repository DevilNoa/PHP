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

    public double calculatePrice(PaperSize paperSize) {
        if (paperSize == null) {
            throw new IllegalArgumentException("Paper size is required.");
        }

        double multiplier = Math.pow(
                1 + sizeIncreasePercentage / 100,
                paperSize.getIncreasesFromA5());
        return basePriceA5 * multiplier;
    }
}
