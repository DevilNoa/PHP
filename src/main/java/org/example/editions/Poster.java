package org.example.editions;

import org.example.machine.PrintingMachine;
import org.example.paper.Paper;

public class Poster extends Edition {
    private final String date;
    private final PrintingMachine printingMachine;

    public Poster(String title, int numberOfPages, int sizeOfPages, String date, Paper paper, PrintingMachine printingMachine) {
        super(title, numberOfPages, sizeOfPages, paper);
        this.printingMachine = printingMachine;
        this.date = date;
    }

    public String getDate() {
        return date;
    }

    public PrintingMachine getPrintingMachine() {
        return printingMachine;
    }
}
