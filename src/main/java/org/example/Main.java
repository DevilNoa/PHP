package org.example;

import org.example.costs.CostCalculator;
import org.example.costs.Revenue;
import org.example.editions.Book;
import org.example.editions.Newspaper;
import org.example.editions.Poster;
import org.example.paper.Paper;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        CostCalculator costCalculator = new CostCalculator();

        //mock poster calculation
        Paper posterPaper = new Paper("plain", 21, 3);
        Poster poster = new Poster("Awesome Poster", 889, 3, "2023-12-12", posterPaper);
        double posterCost = costCalculator.calculatePosterCost(poster);
        System.out.println("Poster cost: " + posterCost);

        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

        //mock book calculation
        Paper bookPaper = new Paper("glossy", 21, 2);
        Book book = new Book("Awesome Book", "steff curry", 3862, 5, bookPaper);
        double bookCost = costCalculator.calculateBookCost(book);
        System.out.println("Book cost: " + bookCost);

        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

        //mock newspaper calculation
        Paper newspaperPaper = new Paper("newspaper", 420, 2);
        Newspaper newspaper = new Newspaper("Awesome Newspaper", "2021-12-12", 324, 2, newspaperPaper);
        double newspaperCost = costCalculator.calculateNewspaperCost(newspaper);
        System.out.println("Newspaper cost: " + newspaperCost);

    }

    public static int calculateRevenue(List<Revenue> revenues) {
        int totalRevenue = 0;
        for (Revenue revenue : revenues) {
            totalRevenue += revenue.getAmount();
        }
        return totalRevenue;
    }
}
