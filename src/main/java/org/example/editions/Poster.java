package org.example.editions;

import org.example.discount.Discountable;
import org.example.machine.PrintingMachine;
import org.example.paper.Paper;

public class Poster extends Edition implements Discountable {
    private final String date;
    private final PrintingMachine printingMachine;
    private final double discount;

    public Poster(String title, int numberOfPages, int sizeOfPages, String date, Paper paper, PrintingMachine printingMachine, double discount) {
        super(title, numberOfPages, sizeOfPages, paper);
        this.printingMachine = printingMachine;
        this.date = date;
        this.discount = discount;
    }

    public String getDate() {
        return date;
    }

    public PrintingMachine getPrintingMachine() {
        return printingMachine;
    }

    @Override
    public double getDiscount() {
        return discount;
    }
}
