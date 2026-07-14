package org.example.machine;

import org.example.editions.Edition;
import org.example.exceptions.PrintingException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PrintingMachine {
    private final String name;
    private final boolean colorPrinting;
    private final int pagesPerMinute;
    private final int maxPaperLoad;
    private final double printingPrice;
    private int remainingSheets;
    private int totalLoadedSheets;
    private int totalPrintedSheets;
    private final List<PrintedPublication> printedPublications = new ArrayList<>();

    public PrintingMachine(String name, boolean colorPrinting, int pagesPerMinute,
                           int maxPaperLoad, double printingPrice) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Machine name cannot be empty.");
        }
        if (pagesPerMinute <= 0 || maxPaperLoad <= 0 || printingPrice < 0) {
            throw new IllegalArgumentException("Invalid machine configuration.");
        }

        this.name = name;
        this.colorPrinting = colorPrinting;
        this.pagesPerMinute = pagesPerMinute;
        this.maxPaperLoad = maxPaperLoad;
        this.printingPrice = printingPrice;
    }

    public String getName() { return name; }
    public boolean isColorPrinting() { return colorPrinting; }
    public int getMaxPagesPerMinute() { return pagesPerMinute; }
    public int getMaxPaperLoad() { return maxPaperLoad; }
    public double getPrintingPrice() { return printingPrice; }
    public int getRemainingSheets() { return remainingSheets; }
    public int getTotalLoadedSheets() { return totalLoadedSheets; }
    public int getTotalPrintedSheets() { return totalPrintedSheets; }
    public List<PrintedPublication> getPrintedPublications() {
        return Collections.unmodifiableList(printedPublications);
    }

    public void loadPaper(int sheets) throws PrintingException {
        if (sheets <= 0) {
            throw new PrintingException("The number of sheets to load must be positive.");
        }
        if (remainingSheets + sheets > maxPaperLoad) {
            throw new PrintingException("Loading this paper would exceed the machine capacity.");
        }

        remainingSheets += sheets;
        totalLoadedSheets += sheets;
    }

    public void printEdition(Edition edition) throws PrintingException {
        if (edition == null) {
            throw new PrintingException("An edition is required for printing.");
        }
        if (edition.getPrintingMachine() != this) {
            throw new PrintingException("The edition is assigned to a different printing machine.");
        }
        if (edition.isColorPrinting() && !colorPrinting) {
            throw new PrintingException("This machine cannot print a color edition.");
        }

        int sheetsNeeded = sheetsNeededFor(edition);
        if (sheetsNeeded > remainingSheets) {
            throw new PrintingException("Not enough loaded paper to print the complete edition.");
        }

        remainingSheets -= sheetsNeeded;
        totalPrintedSheets += sheetsNeeded;
        printedPublications.add(new PrintedPublication(
                edition.getTitle(), edition.getNumberOfPages(), edition.getCopies()));
    }

    public int getTotalPrintedPages() {
        return printedPublications.stream().mapToInt(PrintedPublication::getTotalPages).sum();
    }

    public double calculatePrintingMinutes(Edition edition) {
        return (double) edition.getNumberOfPages() * edition.getCopies() / pagesPerMinute;
    }

    private int sheetsNeededFor(Edition edition) {
        int sheetsPerCopy = (int) Math.ceil(edition.getNumberOfPages() / 2.0);
        return sheetsPerCopy * edition.getCopies();
    }
}
