package org.example.exeotions;

import org.example.costs.CostCalculator;
import org.example.costs.Revenue;
import org.example.editions.Book;
import org.example.editions.Newspaper;
import org.example.editions.Poster;
import org.example.machine.PrintingMachine;
import org.example.paper.Paper;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class PrintReport {
    private final CostCalculator costCalculator;

    public PrintReport() {
        this.costCalculator = new CostCalculator();
    }

//    public void printReportToFile() {
//        double profitMargin = 5.2;
//
//        PrintingMachine colorPrintingMachine = new PrintingMachine(true, 50, 500, 1);
//        PrintingMachine bwPrintingMachine = new PrintingMachine(false, 30, 300, 2);
public void printReportToFile() {
    double profitMargin = 5.2;

    PrintingMachine colorPrintingMachine = new PrintingMachine(true, 50, 500, 1);
    PrintingMachine bwPrintingMachine = new PrintingMachine(false, 30, 300, 2);

    // Specify the directory path
    String directoryPath = "Reports/";

    File directory = new File(directoryPath);
    if (!directory.exists()) {
        if (directory.mkdirs()) {
            System.out.println("Directory created: " + directoryPath);
        } else {
            System.out.println("Failed to create directory: " + directoryPath);
            return;
        }
    }

    // Create the file path
    String filePath = directoryPath + "report.txt";


        try (FileWriter fileWriter = new FileWriter("Reports/report.txt")) {
            fileWriter.write("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~\n");
            fileWriter.write("poster\n");

            // mock poster calculation
            Paper posterPaper = new Paper("plain", 3, 3, true);
            List<Poster> posters = List.of(
                    new Poster("Awesome Poster", 8899, 3, "2023-12-12", posterPaper, colorPrintingMachine),
                    new Poster("Awesome Poster", 889, 3, "2023-12-12", posterPaper, colorPrintingMachine),
                    new Poster("Awesome Poster", 889, 3, "2023-12-12", posterPaper, colorPrintingMachine),
                    new Poster("Awesome Poster", 889, 3, "2023-12-12", posterPaper, colorPrintingMachine)
            );

            double totalPosterRevenue = 0;
            double totalPosterCost = 0;

            for (Poster poster : posters) {
                double posterCost = costCalculator.calculatePosterCost(poster);
                fileWriter.write("Poster cost: " + posterCost + "\n");
                Revenue posterRevenue = new Revenue(posterCost * (profitMargin / 100), "poster");
                totalPosterCost += posterCost;
                totalPosterRevenue += posterRevenue.getAmount();
            }

            fileWriter.write("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~\n");
            fileWriter.write("book\n");

            // mock book calculation
            Paper bookPaper = new Paper("glossy", 2, 278, true);
            List<Book> books = List.of(
                    new Book("Awesome Book", "steff curry", 7077, 5, bookPaper, colorPrintingMachine),
                    new Book("Awesome Book", "steff curry", 7077, 5, bookPaper, colorPrintingMachine),
                    new Book("Awesome Book", "steff curry", 7077, 5, bookPaper, colorPrintingMachine),
                    new Book("Awesome Book", "steff curry", 7077, 5, bookPaper, colorPrintingMachine)
            );

            double totalBookRevenue = 0;
            double totalBookCost = 0;

            for (Book book : books) {
                double bookCost = costCalculator.calculateBookCost(book);
                fileWriter.write("Book cost: " + bookCost + "\n");
                Revenue bookRevenue = new Revenue(bookCost * (profitMargin / 100), "book");
                totalBookCost += bookCost;
                totalBookRevenue += bookRevenue.getAmount();
            }

            fileWriter.write("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~\n");
            fileWriter.write("newspaper\n");

            // mock newspaper calculation
            Paper newspaperPaper = new Paper("newspaper", 2, 3, true);
            List<Newspaper> newspapers = List.of(
                    new Newspaper("Awsome Newspaper", "2023-12-12", (60 * 335), 3, newspaperPaper, bwPrintingMachine),
                    new Newspaper("Awsome Newspaper", "2023-12-12", (60 * 335), 3, newspaperPaper, bwPrintingMachine),
                    new Newspaper("Awsome Newspaper", "2023-12-12", (60 * 335), 3, newspaperPaper, bwPrintingMachine),
                    new Newspaper("Awsome Newspaper", "2023-12-12", (60 * 335), 3, newspaperPaper, bwPrintingMachine)
            );

            double totalNewspaperRevenue = 0;
            double totalNewspaperCost = 0;

            for (Newspaper newspaper : newspapers) {
                double newspaperCost = costCalculator.calculateNewspaperCost(newspaper);
                fileWriter.write("Newspaper cost: " + newspaperCost + "\n");
                Revenue newspaperRevenue = new Revenue(newspaperCost * (profitMargin / 100), "newspaper");
                totalNewspaperCost += newspaperCost;
                totalNewspaperRevenue += newspaperRevenue.getAmount();
            }
            fileWriter.write("Total newspaper cost:" + totalNewspaperCost + "\n");
            fileWriter.write("Total newspaper revenue:" + totalNewspaperRevenue + "\n");

            fileWriter.write("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~\n");

            // mock total revenue calculation
            fileWriter.write("Total poster revenue:" + totalPosterRevenue + "\n");
            fileWriter.write("Total book revenue:" + totalBookRevenue + "\n");
            fileWriter.write("Total newspaper revenue:" + totalNewspaperRevenue + "\n");
            List<Revenue> totalRevenue = List.of(
                    new Revenue(totalPosterRevenue, "poster"),
                    new Revenue(totalBookRevenue, "book"),
                    new Revenue(totalNewspaperRevenue, "newspaper")
            );
            double totalRevenueAmount = Revenue.calculateRevenue(totalRevenue);
            fileWriter.write("Total revenue:" + totalRevenueAmount + "\n");

            fileWriter.write("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}