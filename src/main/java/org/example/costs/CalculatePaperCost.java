package org.example.costs;


import org.example.machine.PrintingMachine;
import org.example.paper.Paper;

public class CalculatePaperCost {
    public double calculatePaperCost(Paper paper, int numberOfPages, PrintingMachine printingMachine) {
        double baseCost = getBasePrice(paper.getType());
        double sizeMultiplier = getSizeMultiplier(paper.getPaperSize());
        double printingMultiplier = getPrintingMachineMultiplier(printingMachine);
        return baseCost * sizeMultiplier * printingMultiplier * numberOfPages;
    }

    private double getBasePrice(String paperType) {
        return switch (paperType) {
            case "plain" -> {
                System.out.println("Paper Type: Plain");
                yield 0.05;
            }
            case "glossy" -> {
                System.out.println("Paper Type: Glossy");
                yield 0.10;
            }
            case "newspaper" -> {
                System.out.println("Paper Type: Newspaper");
                yield 0.01;
            }
            default -> {
                System.out.println("Paper Type: Unknown");
                throw new IllegalArgumentException("Unknown paper type");
            }
        };
    }

    private double getSizeMultiplier(int sizeOfPages) {
        return switch (sizeOfPages) {
            case 1 -> // A1
                    1.5;
            case 2 -> // A2
                    1.2;
            case 3 -> // A3
                    1.0;
            case 4 -> // A4
                    0.8;
            case 5 -> // A5
                    0.5;
            default -> 0.0;
        };
    }

    private double getPrintingMachineMultiplier(PrintingMachine printingMachine) {
        return printingMachine.getPrintingPrice();
    }
}