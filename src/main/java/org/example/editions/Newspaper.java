package org.example.editions;

import org.example.machine.PrintingMachine;
import org.example.paper.Paper;
import org.example.paper.PaperSize;

public class Newspaper extends Edition {
    private final String date;

    public Newspaper(String title, int numberOfPages, PaperSize paperSize, String date, Paper paper,
                     PrintingMachine printingMachine, int copies, double pricePerCopy,
                     int discountThreshold, double discountPercentage, boolean colorPrinting) {
        super(title, numberOfPages, paperSize, paper, printingMachine, copies, pricePerCopy,
                discountThreshold, discountPercentage, colorPrinting);
        this.date = date;
    }

    public String getDate() {
        return date;
    }
}
