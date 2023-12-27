package org.example.machine;

import org.example.exeotions.PrintingException;
import org.example.paper.Paper;

public class PrintingMachine {
    private int maxSheets;
    private boolean isColorPrinting;
    private int paperPerMinute;
    private int remainingSheets;
    private int maxPagesPerMinute;
    private int maxPaperLoad;
    private double printingPrice;

    public PrintingMachine(boolean isColorPrinting, int maxPagesPerMinute, int maxPaperLoad, double printingPrice) {
        this.isColorPrinting = isColorPrinting;
        this.maxPagesPerMinute = maxPagesPerMinute;
        this.maxPaperLoad = maxPaperLoad;
        this.remainingSheets = maxPaperLoad;
        this.printingPrice = printingPrice;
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

    public int getRemainingSheets() {
        return remainingSheets;
    }

    public double getPrintingPrice() {
        return printingPrice;
    }

    public void loadPaper(Paper paper, int sheets) throws PrintingException {
        if (sheets <= 0 || sheets > maxPaperLoad) {
            throw new PrintingException("Invalid number of sheets loaded.");
        }

        if (isColorPrinting && !paper.getType().equalsIgnoreCase("Color")) {
            throw new PrintingException("The machine is configured for color printing. Use color paper.");
        }

        if (sheets > remainingSheets) {
            throw new PrintingException("Not enough space in the machine for the loaded sheets.");
        }

        remainingSheets -= sheets;
    }

    public void printDocument(int numberOfPages) throws PrintingException {
        if (numberOfPages <= 0) {
            throw new PrintingException("Invalid number of pages to print.");
        }

        int sheetsNeeded = numberOfPages / 2; // Assuming 2 pages per sheet
        if (sheetsNeeded > remainingSheets) {
            throw new PrintingException("Not enough paper to print the document.");
        }

        remainingSheets -= sheetsNeeded;
    }

    public void refillPaper() {
        remainingSheets = maxPaperLoad;
    }
}