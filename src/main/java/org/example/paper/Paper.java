package org.example.paper;

public class Paper {
    private final String type;
    private final int paperSize;
    private final int price;
    private final boolean isColored;

    public Paper(String type, int paperSize, int price, boolean isColored) {
        this.type = type;
        this.paperSize = paperSize;
        this.price = price;
        this.isColored = isColored;
    }

    public String getType() {
        return type;
    }

    public int getPrice() {
        return price;
    }

    public int getPaperSize() {
        return paperSize;
    }

    public boolean isColored() {
        return isColored;
    }
}
