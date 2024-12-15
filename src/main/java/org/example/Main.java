package org.example;

import org.example.costs.CostCalculator;
import org.example.costs.Revenue;
import org.example.costs.SalaryCalculation;
import org.example.editions.Book;
import org.example.editions.Newspaper;
import org.example.editions.Poster;
import org.example.employees.Employee;
import org.example.employees.Manager;
import org.example.employees.PressOperator;
import org.example.exeotions.PrintReport;
import org.example.machine.PrintingMachine;
import org.example.paper.Paper;

import java.io.IOException;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        double profitMargin = 5.2;

        PressOperator pressOperator1 = new PressOperator("Press Operator", 1000);
        Manager manager1 = new Manager("Manager", 1000, 15, 50);

        CostCalculator costCalculator = new CostCalculator();

        PrintingMachine colorPrintingMachine = new PrintingMachine(true, 50, 500, 1);
        PrintingMachine bwPrintingMachine = new PrintingMachine(false, 30, 300, 2);

        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

        System.out.println("poster");
        // mock poster calculation
        Paper posterPaper = new Paper("plain", 3, true);
        List<Poster> posters = List.of(
                new Poster("Awesome Poster", 889, 3, "2023-12-12", posterPaper, colorPrintingMachine, 10.0),
                new Poster("Awesome Poster", 889, 3, "2023-12-12", posterPaper, colorPrintingMachine, 10.0),
                new Poster("Awesome Poster", 889, 3, "2023-12-12", posterPaper, colorPrintingMachine, 10.0),
                new Poster("Awesome Poster", 889, 3, "2023-12-12", posterPaper, colorPrintingMachine, 10.0)
        );
        double totalPosterRevenue = 0;
        double totalPosterCost = 0;

        for (Poster poster : posters) {
            double posterCost = costCalculator.calculatePosterCost(poster);
            System.out.println("Poster cost: " + posterCost);
            Revenue posterRevenue = new Revenue(posterCost * (profitMargin / 100), "poster");
            totalPosterCost += posterCost;
            totalPosterRevenue += posterRevenue.getAmount();
        }

        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

        System.out.println("book");
        //mock book calculation
        Paper bookPaper = new Paper("glossy", 2, true);
        List<Book> books = List.of(
                new Book("Awesome Book", "steff curry", 7077, 5, bookPaper, colorPrintingMachine, 15.0),
                new Book("Awesome Book", "steff curry", 7077, 5, bookPaper, colorPrintingMachine, 15.0),
                new Book("Awesome Book", "steff curry", 7077, 5, bookPaper, colorPrintingMachine, 15.0),
                new Book("Awesome Book", "steff curry", 7077, 5, bookPaper, colorPrintingMachine, 15.0)
        );

        double totalBookRevenue = 0;
        double totalBookCost = 0;

        for (Book book : books) {
            double bookCost = costCalculator.calculateBookCost(book);
            System.out.println("Book cost: " + bookCost);
            Revenue bookRevenue = new Revenue(bookCost * (profitMargin / 100), "book");
            totalBookCost += bookCost;
            totalBookRevenue += bookRevenue.getAmount();
        }

        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

        System.out.println("newspaper");
        //mock newspaper calculation
        Paper newspaperPaper = new Paper("newspaper", 2, true);
        List<Newspaper> newspapers = List.of(
                new Newspaper("Awsome Newspaper", (60 * 335), 3, "2023-12-12", newspaperPaper, bwPrintingMachine, 5.0),
                new Newspaper("Awsome Newspaper", (60 * 335), 3, "2023-12-12", newspaperPaper, bwPrintingMachine, 5.0),
                new Newspaper("Awsome Newspaper", (60 * 335), 3, "2023-12-12", newspaperPaper, bwPrintingMachine, 5.0),
                new Newspaper("Awsome Newspaper", (60 * 335), 3, "2023-12-12", newspaperPaper, bwPrintingMachine, 5.0)
        );

        double totalNewspaperRevenue = 0;
        double totalNewspaperCost = 0;

        for (Newspaper newspaper : newspapers) {
            double newspaperCost = costCalculator.calculateNewspaperCost(newspaper);
            System.out.println("Newspaper cost: " + newspaperCost);
            Revenue newspaperRevenue = new Revenue(newspaperCost * (profitMargin / 100), "newspaper");
            totalNewspaperCost += newspaperCost;
            totalNewspaperRevenue += newspaperRevenue.getAmount();
        }
        System.out.println("Total newspaper cost:" + totalNewspaperCost);
        System.out.println("Total newspaper revenue:" + totalNewspaperRevenue);

        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

        //mock total revenue calculation
        System.out.println("Total poster revenue:" + totalPosterRevenue);
        System.out.println("Total book revenue:" + totalBookRevenue);
        System.out.println("Total newspaper revenue:" + totalNewspaperRevenue);
        List<Revenue> totalRevenue = List.of(new Revenue(totalPosterRevenue, "poster"), new Revenue(totalBookRevenue, "book"), new Revenue(totalNewspaperRevenue, "newspaper"));
        double totalRevenueAmount = Revenue.calculateRevenue(totalRevenue);
        System.out.println("Total revenue:" + totalRevenueAmount);

        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

        //mock total salary calculation
        List<Employee> employees = List.of(pressOperator1, manager1);
        SalaryCalculation salaryCalculation = new SalaryCalculation();
        double totalSalary = salaryCalculation.calculateTotalSalary(employees, totalRevenue);
        System.out.println("Total salary for all employees: " + totalSalary);

        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("print report");
        PrintReport printReport = new PrintReport();
        printReport.printReportToFile();
    }
}