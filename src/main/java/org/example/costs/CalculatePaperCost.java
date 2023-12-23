package org.example.costs;

public class CalculatePaperCost {
    public double calculatePaperCost(String paperType, int paperSize) {
        double baseCost = getBasePrice(paperType);
        double sizeMultiplier = getSizeMultiplier(paperSize);
        return baseCost * sizeMultiplier;
    }

    private double getBasePrice(String paperType) {
        switch (paperType) {
            case "plain":
                System.out.println("Paper Type: Plain");
                return 0.05;
            case "glossy":
                System.out.println("Paper Type: Glossy");
                return 0.10;
            case "newspaper":
                System.out.println("Paper Type: Newspaper");
                return 0.01;
            default:
                System.out.println("Paper Type: Unknown");
                return 0.0;
        }
    }


    private double getSizeMultiplier(int sizeOfPages) {
        switch (sizeOfPages) {
            case 1: // A1
                return 1.5;
            case 2: // A2
                return 1.2;
            case 3: // A3
                return 1.0;
            case 4: // A4
                return 0.8;
            case 5: // A5
                return 0.5;
            default:
                return 0.0;
        }
    }

}
