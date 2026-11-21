package org.example.editions;

import org.example.costs.CostCalculator;
import org.example.discount.DiscountCalculator;
import org.example.discount.Discountable;
import org.example.machine.PrintingMachine;
import org.example.paper.Paper;
import org.example.paper.PaperSize;

public abstract class Edition implements Discountable {
    private String title;
    private int numberOfPages;
    private PaperSize paperSize;
    private final Paper paper;
    private final PrintingMachine printingMachine;
    private final int copies;
    private final double pricePerCopy;
    private final int discountThreshold;
    private final double discountPercentage;
    private final boolean colorPrinting;

    protected Edition(String title, int numberOfPages, PaperSize paperSize, Paper paper,
                      PrintingMachine printingMachine, int copies, double pricePerCopy,
                      int discountThreshold, double discountPercentage, boolean colorPrinting) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Edition title cannot be empty.");
        }
        if (numberOfPages <= 0) {
            throw new IllegalArgumentException("Number of pages must be positive.");
        }
        if (paperSize == null) {
            throw new IllegalArgumentException("Paper size is required.");
        }
        if (paper == null || printingMachine == null) {
            throw new IllegalArgumentException("Paper and printing machine are required.");
        }
        if (copies <= 0 || pricePerCopy <= 0) {
            throw new IllegalArgumentException("Copies and price per copy must be positive.");
        }
        if (discountThreshold < 0 || discountPercentage < 0 || discountPercentage > 100) {
            throw new IllegalArgumentException("Invalid discount settings.");
        }

        this.title = title;
        this.numberOfPages = numberOfPages;
        this.paperSize = paperSize;
        this.paper = paper;
        this.printingMachine = printingMachine;
        this.copies = copies;
        this.pricePerCopy = pricePerCopy;
        this.discountThreshold = discountThreshold;
        this.discountPercentage = discountPercentage;
        this.colorPrinting = colorPrinting;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public int getNumberOfPages() { return numberOfPages; }
    public void setNumberOfPages(int numberOfPages) { this.numberOfPages = numberOfPages; }
    public PaperSize getPaperSize() { return paperSize; }
    public void setPaperSize(PaperSize paperSize) { this.paperSize = paperSize; }
    public Paper getPaper() { return paper; }
    public PrintingMachine getPrintingMachine() { return printingMachine; }
    @Override public int getCopies() { return copies; }
    @Override public double getPricePerCopy() { return pricePerCopy; }
    @Override public int getDiscountThreshold() { return discountThreshold; }
    @Override public double getDiscountPercentage() { return discountPercentage; }
    public boolean isColorPrinting() { return colorPrinting; }

    public double calculateCost() {
        return new CostCalculator().calculateCost(this);
    }

    public double calculateRevenue() {
        return new DiscountCalculator().calculateRevenue(this);
    }
}
