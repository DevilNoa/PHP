package org.example.filehandling;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import org.example.costs.CostCalculator;
import org.example.costs.Revenue;
import org.example.editions.Book;
import org.example.editions.Edition;
import org.example.editions.Newspaper;
import org.example.editions.Poster;
import org.example.exceptions.PrintingException;
import org.example.machine.PrintingMachine;
import org.example.paper.Paper;
import org.example.paper.PaperSize;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class FileHandler {
    private final ObjectMapper objectMapper;
    private final CostCalculator costCalculator;
    private static final String REPORTS_DIR = "Reports/";

    public FileHandler() {
        this.objectMapper = new ObjectMapper();
        this.costCalculator = new CostCalculator();
    }

    private void ensureDirectoryExists(String dirPath) {
        Path path = Paths.get(dirPath);
        if (!Files.exists(path)) {
            try {
                Files.createDirectories(path);
            } catch (IOException e) {
                throw new RuntimeException("Failed to create directory: " + dirPath, e);
            }
        }
    }

    public PrintingJobConfiguration readConfig(String filePath) throws IOException {
        JsonNode rootNode = objectMapper.readTree(new File(filePath));

        // Extract profit margin
        double profitMargin = rootNode.path("settings").path("profitMargin").asDouble();

        // Extract printing machines
        List<PrintingMachine> printingMachines = new ArrayList<>();
        JsonNode machinesNode = rootNode.path("printingMachines");
        for (JsonNode machineNode : machinesNode) {
            String name = machineNode.path("name").asText();
            boolean isColor = machineNode.path("isColor").asBoolean();
            int pagesPerMinute = machineNode.path("pagesPerMinute").asInt();
            int maxPaperLoad = machineNode.path("maxPaperLoad").asInt();
            int initialSheets = machineNode.path("initialSheets").asInt();
            double printingPrice = machineNode.path("printingPrice").asDouble();

            PrintingMachine machine = new PrintingMachine(
                    name, isColor, pagesPerMinute, maxPaperLoad, printingPrice);
            try {
                machine.loadPaper(initialSheets);
            } catch (PrintingException e) {
                throw new IOException("Invalid initial paper load for machine: " + name, e);
            }
            printingMachines.add(machine);
        }

        // Extract papers
        List<Paper> papers = new ArrayList<>();
        JsonNode papersNode = rootNode.path("papers");
        for (JsonNode paperNode : papersNode) {
            String type = paperNode.path("type").asText();
            double basePriceA5 = paperNode.path("basePriceA5").asDouble();
            double sizeIncreasePercentage = paperNode.path("sizeIncreasePercentage").asDouble();

            papers.add(new Paper(type, basePriceA5, sizeIncreasePercentage));
        }

        // Extract posters
        List<Poster> posters = new ArrayList<>();
        JsonNode postersNode = rootNode.path("publications").path("posters");
        for (JsonNode posterNode : postersNode) {
            String title = posterNode.path("title").asText();
            int pages = posterNode.path("pages").asInt();
            PaperSize size = readPaperSize(posterNode.path("size").asText());
            String date = posterNode.path("date").asText();
            int paperIndex = posterNode.path("paperIndex").asInt();
            int machineIndex = posterNode.path("machineIndex").asInt();
            int copies = posterNode.path("copies").asInt();
            double pricePerCopy = posterNode.path("pricePerCopy").asDouble();
            int discountThreshold = posterNode.path("discountThreshold").asInt();
            double discountPercentage = posterNode.path("discountPercentage").asDouble();
            boolean colorPrinting = posterNode.path("colorPrinting").asBoolean();

            posters.add(new Poster(title, pages, size, date,
                    papers.get(paperIndex), printingMachines.get(machineIndex), copies, pricePerCopy,
                    discountThreshold, discountPercentage, colorPrinting));
        }

        // Extract books
        List<Book> books = new ArrayList<>();
        JsonNode booksNode = rootNode.path("publications").path("books");
        for (JsonNode bookNode : booksNode) {
            String title = bookNode.path("title").asText();
            String author = bookNode.path("author").asText();
            int pages = bookNode.path("pages").asInt();
            PaperSize size = readPaperSize(bookNode.path("size").asText());
            int paperIndex = bookNode.path("paperIndex").asInt();
            int machineIndex = bookNode.path("machineIndex").asInt();
            int copies = bookNode.path("copies").asInt();
            double pricePerCopy = bookNode.path("pricePerCopy").asDouble();
            int discountThreshold = bookNode.path("discountThreshold").asInt();
            double discountPercentage = bookNode.path("discountPercentage").asDouble();
            boolean colorPrinting = bookNode.path("colorPrinting").asBoolean();

            books.add(new Book(title, author, pages, size,
                    papers.get(paperIndex), printingMachines.get(machineIndex), copies, pricePerCopy,
                    discountThreshold, discountPercentage, colorPrinting));
        }

        // Extract newspapers
        List<Newspaper> newspapers = new ArrayList<>();
        JsonNode newspapersNode = rootNode.path("publications").path("newspapers");
        for (JsonNode newspaperNode : newspapersNode) {
            String title = newspaperNode.path("title").asText();
            int pages = newspaperNode.path("pages").asInt();
            PaperSize size = readPaperSize(newspaperNode.path("size").asText());
            String date = newspaperNode.path("date").asText();
            int paperIndex = newspaperNode.path("paperIndex").asInt();
            int machineIndex = newspaperNode.path("machineIndex").asInt();
            int copies = newspaperNode.path("copies").asInt();
            double pricePerCopy = newspaperNode.path("pricePerCopy").asDouble();
            int discountThreshold = newspaperNode.path("discountThreshold").asInt();
            double discountPercentage = newspaperNode.path("discountPercentage").asDouble();
            boolean colorPrinting = newspaperNode.path("colorPrinting").asBoolean();

            newspapers.add(new Newspaper(title, pages, size, date,
                    papers.get(paperIndex), printingMachines.get(machineIndex), copies, pricePerCopy,
                    discountThreshold, discountPercentage, colorPrinting));
        }

        return new PrintingJobConfiguration(profitMargin, printingMachines, papers, posters, books, newspapers);
    }

    private PaperSize readPaperSize(String value) throws IOException {
        try {
            return PaperSize.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException | NullPointerException e) {
            throw new IOException("Paper size must be one of: A1, A2, A3, A4, A5.", e);
        }
    }

    public void processPrinting(PrintingJobConfiguration configuration) throws PrintingException {
        printEditions(configuration.getPosters());
        printEditions(configuration.getBooks());
        printEditions(configuration.getNewspapers());
    }

    private void printEditions(List<? extends Edition> editions) throws PrintingException {
        for (Edition edition : editions) {
            edition.getPrintingMachine().printEdition(edition);
        }
    }

    public void writeReportToJson(PrintingJobConfiguration config) throws IOException {
        ensureDirectoryExists(REPORTS_DIR);
        ObjectNode reportNode = objectMapper.createObjectNode();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        reportNode.put("generatedAt", dateFormat.format(new Date()));
        reportNode.put("profitMargin", config.getProfitMargin());

        // Calculate costs and revenue for posters
        double totalPosterRevenue = 0;
        double totalPosterCost = 0;
        ArrayNode postersArray = reportNode.putArray("posters");
        for (Poster poster : config.getPosters()) {
            double posterCost = costCalculator.calculatePosterCost(poster);
            double posterRevenueAmount = poster.calculateRevenue();
            totalPosterCost += posterCost;
            totalPosterRevenue += posterRevenueAmount;

            ObjectNode posterNode = postersArray.addObject();
            posterNode.put("title", poster.getTitle());
            posterNode.put("copies", poster.getCopies());
            posterNode.put("cost", posterCost);
            posterNode.put("revenue", posterRevenueAmount);
        }

        // Calculate costs and revenue for books
        double totalBookRevenue = 0;
        double totalBookCost = 0;
        ArrayNode booksArray = reportNode.putArray("books");
        for (Book book : config.getBooks()) {
            double bookCost = costCalculator.calculateBookCost(book);
            double bookRevenueAmount = book.calculateRevenue();
            totalBookCost += bookCost;
            totalBookRevenue += bookRevenueAmount;

            ObjectNode bookNode = booksArray.addObject();
            bookNode.put("title", book.getTitle());
            bookNode.put("author", book.getAuthor());
            bookNode.put("copies", book.getCopies());
            bookNode.put("cost", bookCost);
            bookNode.put("revenue", bookRevenueAmount);
        }

        // Calculate costs and revenue for newspapers
        double totalNewspaperRevenue = 0;
        double totalNewspaperCost = 0;
        ArrayNode newspapersArray = reportNode.putArray("newspapers");
        for (Newspaper newspaper : config.getNewspapers()) {
            double newspaperCost = costCalculator.calculateNewspaperCost(newspaper);
            double newspaperRevenueAmount = newspaper.calculateRevenue();
            totalNewspaperCost += newspaperCost;
            totalNewspaperRevenue += newspaperRevenueAmount;

            ObjectNode newspaperNode = newspapersArray.addObject();
            newspaperNode.put("title", newspaper.getTitle());
            newspaperNode.put("copies", newspaper.getCopies());
            newspaperNode.put("cost", newspaperCost);
            newspaperNode.put("revenue", newspaperRevenueAmount);
        }

        // Calculate total summary
        ObjectNode totalNode = reportNode.putObject("totals");
        totalNode.put("posterCost", totalPosterCost);
        totalNode.put("posterRevenue", totalPosterRevenue);
        totalNode.put("bookCost", totalBookCost);
        totalNode.put("bookRevenue", totalBookRevenue);
        totalNode.put("newspaperCost", totalNewspaperCost);
        totalNode.put("newspaperRevenue", totalNewspaperRevenue);

        double totalCost = totalPosterCost + totalBookCost + totalNewspaperCost;
        double totalRevenue = totalPosterRevenue + totalBookRevenue + totalNewspaperRevenue;

        totalNode.put("totalCost", totalCost);
        totalNode.put("totalRevenue", totalRevenue);
        totalNode.put("profit", totalRevenue - totalCost);

        // Write to file
        String filename = REPORTS_DIR + "report_" + System.currentTimeMillis() + ".json";
        objectMapper.writerWithDefaultPrettyPrinter().writeValue(new File(filename), reportNode);
    }
}
