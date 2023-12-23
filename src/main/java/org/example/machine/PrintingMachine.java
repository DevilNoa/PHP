package org.example.machine;

import org.example.exeotions.PrintingException;
import org.example.paper.Paper;

public class PrintingMachine {
    private int maxSheets;
    private boolean isColorPrinting;
    private int paperPerMinute;

    private int remainingSheets;

    public PrintingMachine(int maxSheets, boolean isColorPrinting, int paperPerMinute, int remeiningSheets) {
        this.maxSheets = maxSheets;
        this.isColorPrinting = isColorPrinting;
        this.paperPerMinute = paperPerMinute;
        this.remainingSheets = remeiningSheets;
    }

    public int getMaxSheets() {
        return maxSheets;
    }

    public void setMaxSheets(int maxSheets) {
        this.maxSheets = maxSheets;
    }

    public boolean isColorPrinting() {
        return isColorPrinting;
    }

    public void setColorPrinting(boolean colorPrinting) {
        isColorPrinting = colorPrinting;
    }

    public int getPaperPerMinute() {
        return paperPerMinute;
    }

    public void setPaperPerMinute(int paperPerMinute) {
        this.paperPerMinute = paperPerMinute;
    }

    public int getRemainingSheets() {
        return remainingSheets;
    }

    public void setRemainingSheets(int remainingSheets) {
        this.remainingSheets = remainingSheets;
    }

    public void loadPaper(Paper paper, int sheets) throws PrintingException {
        if (sheets <= 0 || sheets > maxSheets) {
            throw new PrintingException("Invalid number of sheets loaded.");
        }

        // Check if the loaded paper matches the color printing capability
        if (isColorPrinting && !paper.getType().equalsIgnoreCase("Color")) {
            throw new PrintingException("The machine is configured for color printing. Use color paper.");
        }

        // Check if there are enough sheets in the machine
        if (sheets > remainingSheets) {
            throw new PrintingException("Not enough space in the machine for the loaded sheets.");
        }

        remainingSheets -= sheets;
    }

    public void printDocument(int numberOfPages) throws PrintingException {
        if (numberOfPages <= 0) {
            throw new PrintingException("Invalid number of pages to print.");
        }

        // Simulate printing by consuming sheets
        int sheetsNeeded = numberOfPages / 2; // Assuming 2 pages per sheet
        if (sheetsNeeded > remainingSheets) {
            throw new PrintingException("Not enough paper to print the document.");
        }

        remainingSheets -= sheetsNeeded;
    }

    public void refillPaper() {
        // Refill the paper to the maximum capacity
        remainingSheets = maxSheets;
    }
}