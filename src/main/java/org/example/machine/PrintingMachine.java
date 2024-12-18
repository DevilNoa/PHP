package org.example.machine;

import org.example.paper.Paper;

import java.util.ArrayList;
import java.util.List;

public class PrintingMachine {
    private String name;
    private boolean isColorPrinting;
    private int maxPagesPerMinute;
    private int maxPaperLoad;
    private double printingPrice;
    private int remainingSheets;
    private int totalPapersUsed;
    private List<PrintedPublication> printedPublications;

    public PrintingMachine(String name, boolean isColorPrinting, int maxPagesPerMinute, double printingPrice) {
        this.name = name;
        this.isColorPrinting = isColorPrinting;
        this.maxPagesPerMinute = maxPagesPerMinute;
        this.printingPrice = printingPrice;
        this.remainingSheets = 0; // Initialize remainingSheets to 0
        this.totalPapersUsed = 0; // Initialize totalPapersUsed to 0
        this.printedPublications = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public boolean isColorPrinting() {
        return isColorPrinting;
    }

    public int getMaxPagesPerMinute() {
        return maxPagesPerMinute;
    }

    public int getMaxPaperLoad() {
        return maxPaperLoad;
    }

    public void setMaxPaperLoad(int maxPaperLoad) {
        this.maxPaperLoad = maxPaperLoad;
    }

    public double getPrintingPrice() {
        return printingPrice;
    }

    public int getTotalPapersUsed() {
        return totalPapersUsed;
    }

    public int getRemainingSheets() {
        return remainingSheets;
    }

    public List<PrintedPublication> getPrintedPublications() {
        return printedPublications;
    }

    public void loadPaper(Paper paper, int sheets) throws PrintingException {
        if (sheets <= 0 || sheets > maxPaperLoad - remainingSheets) {
            throw new PrintingException("Invalid number of sheets loaded.");
        }

        if (isColorPrinting && !paper.getType().equalsIgnoreCase("Color")) {
            throw new PrintingException("The machine is configured for color printing. Use color paper.");
        }

        remainingSheets += sheets;
        totalPapersUsed += sheets;
    }

    public void printDocument(String publicationTitle, int numberOfPages, boolean isColorPublication) throws PrintingException {
        if (numberOfPages <= 0) {
            throw new PrintingException("Invalid number of pages to print.");
        }

        if (isColorPublication && !isColorPrinting) {
            throw new PrintingException("The machine is not configured for color printing.");
        }

        int sheetsNeeded = (int) Math.ceil(numberOfPages / 2.0); // Assuming 2 pages per sheet
        if (sheetsNeeded > remainingSheets) {
            throw new PrintingException("Not enough paper to print the document.");
        }

        remainingSheets -= sheetsNeeded;
        printedPublications.add(new PrintedPublication(publicationTitle, numberOfPages));
    }

    public void refillPaper() {
        remainingSheets = maxPaperLoad;
    }
}