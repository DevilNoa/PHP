package org.example.editions;

import org.example.machine.PrintingMachine;
import org.example.paper.Paper;
import org.example.paper.PaperSize;

public class Book extends Edition {
    private final String author;

    public Book(String title, String author, int numberOfPages, PaperSize paperSize, Paper paper,
                PrintingMachine printingMachine, int copies, double pricePerCopy,
                int discountThreshold, double discountPercentage, boolean colorPrinting) {
        super(title, numberOfPages, paperSize, paper, printingMachine, copies, pricePerCopy,
                discountThreshold, discountPercentage, colorPrinting);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }
}
