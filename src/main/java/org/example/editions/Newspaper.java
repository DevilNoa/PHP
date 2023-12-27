package org.example.editions;

import org.example.machine.PrintingMachine;
import org.example.paper.Paper;

public class Newspaper extends Edition {
    private final String date;
    private final PrintingMachine printingMachine;

    public Newspaper(String title, String date, int numberOfPages, int sizeOfPages, Paper paper, PrintingMachine printingMachine) {
        super(title, numberOfPages, sizeOfPages, paper);
        this.date = date;
        this.printingMachine = printingMachine;
    }

    public String getDate() {
        return date;
    }

    public PrintingMachine getPrintingMachine() {
        return printingMachine;
    }
}
