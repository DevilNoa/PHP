package org.example.exeotions;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.example.costs.CostCalculator;
import org.example.costs.Revenue;
import org.example.editions.Book;
import org.example.editions.Newspaper;
import org.example.editions.Poster;
import org.example.machine.PrintingMachine;
import org.example.paper.Paper;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class PrintReport {
    private final CostCalculator costCalculator;
    private final ObjectMapper objectMapper;

    public PrintReport() {
        this.costCalculator = new CostCalculator();
        this.objectMapper = new ObjectMapper();
    }

    public void printReportToFile() {
        double profitMargin = 5.2;

        PrintingMachine colorPrintingMachine = new PrintingMachine(true, 50, 500, 1);
        PrintingMachine bwPrintingMachine = new PrintingMachine(false, 30, 300, 2);

        // Create root JSON object
        ObjectNode reportJson = objectMapper.createObjectNode();

        // Create sections for different publication types
        ObjectNode postersSection = objectMapper.createObjectNode();
        ObjectNode booksSection = objectMapper.createObjectNode();
        ObjectNode newspapersSection = objectMapper.createObjectNode();

        // Create arrays for individual publication costs
        ArrayNode posterCostsArray = objectMapper.createArrayNode();
        ArrayNode bookCostsArray = objectMapper.createArrayNode();
        ArrayNode newspaperCostsArray = objectMapper.createArrayNode();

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

        // mock poster calculation
        Paper posterPaper = new Paper("plain", 3, true);
        List<Poster> posters = List.of(
                new Poster("Awesome Poster", 8899, 3, "2023-12-12", posterPaper, colorPrintingMachine, 10.0),
                new Poster("Awesome Poster", 889, 3, "2023-12-12", posterPaper, colorPrintingMachine, 10.0),
                new Poster("Awesome Poster", 889, 3, "2023-12-12", posterPaper, colorPrintingMachine, 10.0),
                new Poster("Awesome Poster", 889, 3, "2023-12-12", posterPaper, colorPrintingMachine, 10.0)
        );

        double totalPosterRevenue = 0;
        double totalPosterCost = 0;

        for (Poster poster : posters) {
            double posterCost = costCalculator.calculatePosterCost(poster);
            ObjectNode posterNode = objectMapper.createObjectNode();
            posterNode.put("title", poster.getTitle());
            posterNode.put("pages", poster.getNumberOfPages());
            posterNode.put("cost", posterCost);
            posterCostsArray.add(posterNode);

            Revenue posterRevenue = new Revenue(posterCost * (profitMargin / 100), "poster");
            totalPosterCost += posterCost;
            totalPosterRevenue += posterRevenue.getAmount();
        }

        postersSection.set("items", posterCostsArray);
        postersSection.put("totalCost", totalPosterCost);
        postersSection.put("totalRevenue", totalPosterRevenue);

        // mock book calculation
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
            ObjectNode bookNode = objectMapper.createObjectNode();
            bookNode.put("title", book.getTitle());
            bookNode.put("author", book.getAuthor());
            bookNode.put("pages", book.getNumberOfPages());
            bookNode.put("cost", bookCost);
            bookCostsArray.add(bookNode);

            Revenue bookRevenue = new Revenue(bookCost * (profitMargin / 100), "book");
            totalBookCost += bookCost;
            totalBookRevenue += bookRevenue.getAmount();
        }

        booksSection.set("items", bookCostsArray);
        booksSection.put("totalCost", totalBookCost);
        booksSection.put("totalRevenue", totalBookRevenue);

        // mock newspaper calculation
        Paper newspaperPaper = new Paper("newspaper", 2, true);
        List<Newspaper> newspapers = List.of(
                new Newspaper("Awesome Newspaper", (60 * 335), 3, "2023-12-12", newspaperPaper, bwPrintingMachine, 5.0),
                new Newspaper("Awesome Newspaper", (60 * 335), 3, "2023-12-12", newspaperPaper, bwPrintingMachine, 5.0),
                new Newspaper("Awesome Newspaper", (60 * 335), 3, "2023-12-12", newspaperPaper, bwPrintingMachine, 5.0),
                new Newspaper("Awesome Newspaper", (60 * 335), 3, "2023-12-12", newspaperPaper, bwPrintingMachine, 5.0)
        );

        double totalNewspaperRevenue = 0;
        double totalNewspaperCost = 0;

        for (Newspaper newspaper : newspapers) {
            double newspaperCost = costCalculator.calculateNewspaperCost(newspaper);
            ObjectNode newspaperNode = objectMapper.createObjectNode();
            newspaperNode.put("title", newspaper.getTitle());
            newspaperNode.put("date", newspaper.getDate());
            newspaperNode.put("pages", newspaper.getNumberOfPages());
            newspaperNode.put("cost", newspaperCost);
            newspaperCostsArray.add(newspaperNode);

            Revenue newspaperRevenue = new Revenue(newspaperCost * (profitMargin / 100), "newspaper");
            totalNewspaperCost += newspaperCost;
            totalNewspaperRevenue += newspaperRevenue.getAmount();
        }

        newspapersSection.set("items", newspaperCostsArray);
        newspapersSection.put("totalCost", totalNewspaperCost);
        newspapersSection.put("totalRevenue", totalNewspaperRevenue);

        // Build final report JSON
        reportJson.set("posters", postersSection);
        reportJson.set("books", booksSection);
        reportJson.set("newspapers", newspapersSection);

        // Calculate and add total revenue
        double totalRevenueAmount = totalPosterRevenue + totalBookRevenue + totalNewspaperRevenue;
        reportJson.put("totalRevenue", totalRevenueAmount);

        try {
            // Write the JSON to file
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(
                    new File(directoryPath + "report.json"), reportJson);
            System.out.println("JSON report created successfully");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}