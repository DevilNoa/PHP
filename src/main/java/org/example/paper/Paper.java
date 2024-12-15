package org.example.paper;

public class Paper {
    private final String type;
    private final int paperSize;
    private final boolean isColored;

    public Paper(String type, int paperSize, boolean isColored) {
        this.type = type;
        this.paperSize = paperSize;
        this.isColored = isColored;
    }

    public String getType() {
        return type;
    }

    public int getPaperSize() {
        return paperSize;
    }

    public boolean isColored() {
        return isColored;
    }

    public double calculatePrice() {
        double basePrice;
        switch (type) {
            case "plain":
                basePrice = 0.05;
                break;
            case "glossy":
                basePrice = 0.10;
                break;
            case "newspaper":
                basePrice = 0.01;
                break;
            default:
                throw new IllegalArgumentException("Unknown paper type");
        }

        double sizeMultiplier;
        switch (paperSize) {
            case 1:
                sizeMultiplier = 1.5;
                break;
            case 2:
                sizeMultiplier = 1.2;
                break;
            case 3:
                sizeMultiplier = 1.0;
                break;
            case 4:
                sizeMultiplier = 0.8;
                break;
            case 5:
                sizeMultiplier = 0.5;
                break;
            default:
                throw new IllegalArgumentException("Unknown paper size");
        }

        return basePrice * sizeMultiplier;
    }
}