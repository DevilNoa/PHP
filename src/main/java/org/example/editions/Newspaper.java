package org.example.editions;

import org.example.machine.PrintingMachine;
import org.example.paper.Paper;

public class Newspaper extends Edition {
    private final String date;

    public Newspaper(String title, int numberOfPages, int paperSize, String date, Paper paper,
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
