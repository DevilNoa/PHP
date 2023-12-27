package org.example;

import org.example.costs.CostCalculator;
import org.example.costs.Revenue;
import org.example.editions.Book;
import org.example.editions.Newspaper;
import org.example.editions.Poster;
import org.example.employees.Manager;
import org.example.employees.PressOperator;
import org.example.machine.PrintingMachine;
import org.example.paper.Paper;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        double profitMargin = 5.2;

        PressOperator pressOperator1 = new PressOperator("Go6o lo6o" , 1000);
        Manager manager1 = new Manager("Go6o lo6o 6efa" , 1000, 15,50);

        CostCalculator costCalculator = new CostCalculator();

        PrintingMachine colorPrintingMachine = new PrintingMachine(true, 50, 500, 1);
        PrintingMachine bwPrintingMachine = new PrintingMachine(false, 30, 300, 2);


        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

        System.out.println("poster");
        // mock poster calculation
        Paper posterPaper = new Paper("plain", 3, 3, true);
        Poster poster = new Poster("Awesome Poster", 889, 3, "2023-12-12", posterPaper, colorPrintingMachine);
        double posterCost = costCalculator.calculatePosterCost(poster);
        System.out.println("Poster cost: " + posterCost);
        Revenue posterRevenue = new Revenue(posterCost * (profitMargin / 100), "poster");
        double totalPosterRevenue = posterRevenue.getAmount();

        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

        System.out.println("book");
        //mock book calculation
        Paper bookPaper = new Paper("glossy", 2, 278, true);
        Book book = new Book("Awesome Book", "steff curry", 7077, 5, bookPaper, colorPrintingMachine);
        double bookCost = costCalculator.calculateBookCost(book);
        System.out.println("Book cost: " + bookCost);
        Revenue bookRevenue = new Revenue(bookCost * (profitMargin / 100), "book");
        double totalBookRevenue = bookRevenue.getAmount();

        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

        System.out.println("newspaper");
        //mock newspaper calculation
        Paper newspaperPaper = new Paper("newspaper", 2, 3, true);
        Newspaper newspaper = new Newspaper("Awesome Newspaper", "2021-12-12", (60 * 334), 2, newspaperPaper, bwPrintingMachine);
        double newspaperCost = costCalculator.calculateNewspaperCost(newspaper);
        System.out.println("Newspaper cost: " + newspaperCost);
        Revenue newspaperRevenue = new Revenue(newspaperCost * (profitMargin / 100), "newspaper");
        double totalNewspaperRevenue = newspaperRevenue.getAmount();

        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

        //mock total revenue calculation
        System.out.println("Total poster revenue:" + totalPosterRevenue);
        System.out.println("Total book revenue:" + totalBookRevenue);
        System.out.println("Total newspaper revenue:" + totalNewspaperRevenue);
        List<Revenue> totalRevenue = List.of(posterRevenue, bookRevenue, newspaperRevenue);
        double totalRevenueAmount = Revenue.calculateRevenue(totalRevenue);
        System.out.println("Total revenue:" + totalRevenueAmount);


        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

        //mock total salary calculation
        System.out.println("Total salary for all the  " + pressOperator1.getType() + " is " + pressOperator1.calculateSalary(totalRevenue));
        System.out.println("Total salary for all the  " + manager1.getType() + " is " + manager1.calculateSalary(totalRevenue));

        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

    }
}