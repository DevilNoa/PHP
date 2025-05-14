package org.example.report;

import com.fasterxml.jackson.databind.JsonNode;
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
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class PrintReport {
    private final CostCalculator costCalculator;
    private final ObjectMapper objectMapper;
    private final String inputFilePath = "import/input.json";

    public PrintReport() {
        this.costCalculator = new CostCalculator();
        this.objectMapper = new ObjectMapper();
    }

    public void printReportToFile() {
        try {
            // Read input.json
            JsonNode rootNode = objectMapper.readTree(new File(inputFilePath));

            // Extract configuration values
            double profitMargin = rootNode.path("settings").path("profitMargin").asDouble();

            // Extract printing machines
            List<PrintingMachine> printingMachines = new ArrayList<>();
            JsonNode machinesNode = rootNode.path("printingMachines");
            for (JsonNode machineNode : machinesNode) {
                String name = machineNode.path("name").asText();
                boolean isColor = machineNode.path("isColor").asBoolean();
                int pagesPerMinute = machineNode.path("pagesPerMinute").asInt();
                double printingPrice = machineNode.path("printingPrice").asDouble();

                printingMachines.add(new PrintingMachine(name, isColor, pagesPerMinute, printingPrice));
            }

            // Extract papers
            List<Paper> papers = new ArrayList<>();
            JsonNode papersNode = rootNode.path("papers");
            for (JsonNode paperNode : papersNode) {
                String type = paperNode.path("type").asText();
                int price = paperNode.path("price").asInt();
                boolean isColored = paperNode.path("isColored").asBoolean();

                papers.add(new Paper(type, price, isColored));
            }

            // Create JSON structure for report
            ObjectNode reportJson = objectMapper.createObjectNode();
            reportJson.put("generatedAt", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
            reportJson.put("profitMargin", profitMargin);

            // Create sections for different publication types
            ArrayNode posterCostsArray = objectMapper.createArrayNode();
            ArrayNode bookCostsArray = objectMapper.createArrayNode();
            ArrayNode newspaperCostsArray = objectMapper.createArrayNode();

            // Specify directory path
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

            // Process posters
            double totalPosterCost = 0;
            double totalPosterRevenue = 0;
            JsonNode postersNode = rootNode.path("publications").path("posters");
            for (JsonNode posterNode : postersNode) {
                String title = posterNode.path("title").asText();
                int pages = posterNode.path("pages").asInt();
                int size = posterNode.path("size").asInt();
                String date = posterNode.path("date").asText();
                int paperIndex = posterNode.path("paperIndex").asInt();
                int machineIndex = posterNode.path("machineIndex").asInt();
                double discount = posterNode.path("discount").asDouble();

                Poster poster = new Poster(title, pages, size, date, papers.get(paperIndex),
                        printingMachines.get(machineIndex), discount);

                double posterCost = costCalculator.calculatePosterCost(poster);
                ObjectNode outPosterNode = objectMapper.createObjectNode();
                outPosterNode.put("title", poster.getTitle());
                outPosterNode.put("cost", posterCost);

                Revenue posterRevenue = new Revenue(posterCost * (profitMargin / 100), "poster");
                outPosterNode.put("revenue", posterRevenue.getAmount());

                posterCostsArray.add(outPosterNode);
                totalPosterCost += posterCost;
                totalPosterRevenue += posterRevenue.getAmount();
            }

            // Process books
            double totalBookCost = 0;
            double totalBookRevenue = 0;
            JsonNode booksNode = rootNode.path("publications").path("books");
            for (JsonNode bookNode : booksNode) {
                String title = bookNode.path("title").asText();
                String author = bookNode.path("author").asText();
                int pages = bookNode.path("pages").asInt();
                int size = bookNode.path("size").asInt();
                int paperIndex = bookNode.path("paperIndex").asInt();
                int machineIndex = bookNode.path("machineIndex").asInt();
                double discount = bookNode.path("discount").asDouble();

                Book book = new Book(title, author, pages, size, papers.get(paperIndex),
                        printingMachines.get(machineIndex), discount);

                double bookCost = costCalculator.calculateBookCost(book);
                ObjectNode outBookNode = objectMapper.createObjectNode();
                outBookNode.put("title", book.getTitle());
                outBookNode.put("author", book.getAuthor());
                outBookNode.put("cost", bookCost);

                Revenue bookRevenue = new Revenue(bookCost * (profitMargin / 100), "book");
                outBookNode.put("revenue", bookRevenue.getAmount());

                bookCostsArray.add(outBookNode);
                totalBookCost += bookCost;
                totalBookRevenue += bookRevenue.getAmount();
            }

            // Process newspapers
            double totalNewspaperCost = 0;
            double totalNewspaperRevenue = 0;
            JsonNode newspapersNode = rootNode.path("publications").path("newspapers");
            for (JsonNode newspaperNode : newspapersNode) {
                String title = newspaperNode.path("title").asText();
                int pages = newspaperNode.path("pages").asInt();
                int size = newspaperNode.path("size").asInt();
                String date = newspaperNode.path("date").asText();
                int paperIndex = newspaperNode.path("paperIndex").asInt();
                int machineIndex = newspaperNode.path("machineIndex").asInt();
                double discount = newspaperNode.path("discount").asDouble();

                Newspaper newspaper = new Newspaper(title, pages, size, date, papers.get(paperIndex),
                        printingMachines.get(machineIndex), discount);

                double newspaperCost = costCalculator.calculateNewspaperCost(newspaper);
                ObjectNode outNewspaperNode = objectMapper.createObjectNode();
                outNewspaperNode.put("title", newspaper.getTitle());
                outNewspaperNode.put("cost", newspaperCost);

                Revenue newspaperRevenue = new Revenue(newspaperCost * (profitMargin / 100), "newspaper");
                outNewspaperNode.put("revenue", newspaperRevenue.getAmount());

                newspaperCostsArray.add(outNewspaperNode);
                totalNewspaperCost += newspaperCost;
                totalNewspaperRevenue += newspaperRevenue.getAmount();
            }

            // Add publication arrays to report
            reportJson.set("posters", posterCostsArray);
            reportJson.set("books", bookCostsArray);
            reportJson.set("newspapers", newspaperCostsArray);

            // Add totals to report
            ObjectNode totalsNode = objectMapper.createObjectNode();
            totalsNode.put("posterCost", totalPosterCost);
            totalsNode.put("posterRevenue", totalPosterRevenue);
            totalsNode.put("bookCost", totalBookCost);
            totalsNode.put("bookRevenue", totalBookRevenue);
            totalsNode.put("newspaperCost", totalNewspaperCost);
            totalsNode.put("newspaperRevenue", totalNewspaperRevenue);

            double totalCost = totalPosterCost + totalBookCost + totalNewspaperCost;
            double totalRevenue = totalPosterRevenue + totalBookRevenue + totalNewspaperRevenue;
            double profit = totalRevenue - totalCost;

            totalsNode.put("totalCost", totalCost);
            totalsNode.put("totalRevenue", totalRevenue);
            totalsNode.put("profit", profit);

            reportJson.set("totals", totalsNode);

            // Write the JSON to file with timestamp
            String timestamp = String.valueOf(System.currentTimeMillis());
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(
                    new File(directoryPath + "report_" + timestamp + ".json"), reportJson);
            System.out.println("JSON report created successfully");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}