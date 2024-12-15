package org.example.costs;

import org.example.machine.PrintingMachine;
import org.example.paper.Paper;

public class CalculatePaperCost {
    public double calculatePaperCost(Paper paper, int numberOfPages, PrintingMachine printingMachine) {
        double paperPrice = paper.calculatePrice();
        double printingMultiplier = getPrintingMachineMultiplier(printingMachine);
        return paperPrice * printingMultiplier * numberOfPages;
    }

    private double getPrintingMachineMultiplier(PrintingMachine printingMachine) {
        return printingMachine.getPrintingPrice();
    }
}