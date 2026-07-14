package org.example.costs;

import org.example.editions.Book;
import org.example.editions.Edition;
import org.example.editions.Newspaper;
import org.example.editions.Poster;

public class CostCalculator {
    private final CalculatePaperCost paperCostCalculator = new CalculatePaperCost();

    public double calculateCost(Edition edition) {
        return paperCostCalculator.calculatePaperCost(
                edition.getPaper(),
                edition.getNumberOfPages(),
                edition.getCopies(),
                edition.getPaperSize());
    }

    public double calculatePosterCost(Poster poster) { return calculateCost(poster); }
    public double calculateBookCost(Book book) { return calculateCost(book); }
    public double calculateNewspaperCost(Newspaper newspaper) { return calculateCost(newspaper); }
}
