package org.example.editions;

import org.example.machine.PrintingMachine;
import org.example.paper.Paper;

public class Book extends Edition {
    private final String author;
    private final PrintingMachine printingMachine;

    public Book(String title, String author, int numberOfPages, int sizeOfPages, Paper paper, PrintingMachine printingMachine) {
        super(title, numberOfPages, sizeOfPages, paper);
        this.printingMachine = printingMachine;
        this.author = author;
    }


    public String getAuthor() {
        return author;
    }
    public PrintingMachine getPrintingMachine() {
        return printingMachine;
    }

    @Override
    public double calculateCost() {
return 0;    }
}

