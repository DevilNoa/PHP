package org.example.editions;

import org.example.discount.Discountable;
import org.example.machine.PrintingMachine;
import org.example.paper.Paper;

public class Book extends Edition implements Discountable {
    private final String author;
    private final PrintingMachine printingMachine;
    private final double discount;

    public Book(String title, String author, int numberOfPages, int sizeOfPages, Paper paper, PrintingMachine printingMachine, double discount) {
        super(title, numberOfPages, sizeOfPages, paper);
        this.author = author;
        this.printingMachine = printingMachine;
        this.discount = discount;
    }

    public String getAuthor() {
        return author;
    }

    public PrintingMachine getPrintingMachine() {
        return printingMachine;
    }

    @Override
    public double getDiscount() {
        return discount;
    }

    @Override
    public double calculateCost() {
        return 0; // Implement the cost calculation logic here
    }
}

