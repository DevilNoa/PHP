package org.example.costs;

import org.example.discount.DiscountCalculator;
import org.example.editions.Book;
import org.example.editions.Edition;
import org.example.editions.Newspaper;
import org.example.editions.Poster;
import org.example.machine.PrintingMachine;
import org.example.paper.Paper;

public class CostCalculator {
    private final DiscountCalculator discountCalculator = new DiscountCalculator();

    public double calculateCost(Edition edition) {
        return edition.calculateCost();
    }

    public double calculatePosterCost(Poster poster) {
        Paper paper = poster.getPaper();
        int numberOfPages = poster.getNumberOfPages();
        PrintingMachine printingMachine = poster.getPrintingMachine();

        CalculatePaperCost paperCostCalculator = new CalculatePaperCost();
        double paperCost = paperCostCalculator.calculatePaperCost(paper, numberOfPages, printingMachine);
        double additionalCost = calculateAdditionalCost(paper);
        double baseCost = paperCost + additionalCost;

        return discountCalculator.applyDiscount(baseCost, poster);
    }

    public double calculateBookCost(Book book) {
        Paper paper = book.getPaper();
        int numberOfPages = book.getNumberOfPages();
        PrintingMachine printingMachine = book.getPrintingMachine();

        CalculatePaperCost paperCostCalculator = new CalculatePaperCost();
        double baseCost = paperCostCalculator.calculatePaperCost(paper, numberOfPages, printingMachine);

        return discountCalculator.applyDiscount(baseCost, book);
    }

    public double calculateNewspaperCost(Newspaper newspaper) {
        Paper paper = newspaper.getPaper();
        int numberOfPages = newspaper.getNumberOfPages();
        PrintingMachine printingMachine = newspaper.getPrintingMachine();

        CalculatePaperCost paperCostCalculator = new CalculatePaperCost();
        double baseCost = paperCostCalculator.calculatePaperCost(paper, numberOfPages, printingMachine);

        return discountCalculator.applyDiscount(baseCost, newspaper);
    }

    private double calculateAdditionalCost(Paper paper) {
        double additionalCost = 0;
        if (paper.isColored()) {
            additionalCost += 1.5;
        }
        return additionalCost;
    }
}