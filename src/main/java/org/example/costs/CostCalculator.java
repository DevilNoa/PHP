package org.example.costs;

import org.example.editions.Edition;
import org.example.paper.Paper;

public class CostCalculator {
    public double calculateEditionCost(Edition edition) {
        Paper paper = edition.getPaper();
        int numberOfPages = edition.getNumberOfPages();
        int sizeOfPage = paper.getPaperSize();

        CalculatePaperCost paperCostCalculator = new CalculatePaperCost();
        double paperCost = paperCostCalculator.calculatePaperCost(paper.getType(), sizeOfPage) * numberOfPages;


        return paperCost;
    }

    public double calculateBookCost(Edition Book) {
        Paper paper = Book.getPaper();
        int numberOfPages = Book.getNumberOfPages();
        int sizeOfPage = paper.getPaperSize();

        CalculatePaperCost paperCostCalculator = new CalculatePaperCost();
        double paperCost = paperCostCalculator.calculatePaperCost(paper.getType(), sizeOfPage) * numberOfPages;

        return paperCost;
    }

    public double calculateNewspaperCost(Edition Newspaper) {
        Paper paper = Newspaper.getPaper();
        int numberOfPages = Newspaper.getNumberOfPages();
        int sizeOfPage = paper.getPaperSize();

        CalculatePaperCost paperCostCalculator = new CalculatePaperCost();
        double paperCost = paperCostCalculator.calculatePaperCost(paper.getType(), sizeOfPage) * numberOfPages;

        return paperCost;
    }

    public double calculatePosterCost(Edition Poster) {
        Paper paper = Poster.getPaper();
        int numberOfPages = Poster.getNumberOfPages();
        int paperSize = Poster.getPaperSize();
        CalculatePaperCost paperCostCalculator = new CalculatePaperCost();
        double paperCost = paperCostCalculator.calculatePaperCost(paper.getType(), paperSize) * numberOfPages;

        return paperCost;

    }

}
