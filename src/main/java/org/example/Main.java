package org.example;

import org.example.filehandling.FileHandler;
import org.example.filehandling.PrintingJobConfiguration;
import org.example.exceptions.PrintingException;

import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        try {
            // Initialize the file handler
            FileHandler fileHandler = new FileHandler();

            // Read configuration from JSON file (now in import directory)
            PrintingJobConfiguration config = fileHandler.readConfig("import/input.json");
            System.out.println("Configuration loaded successfully");

            fileHandler.processPrinting(config);
            System.out.println("Printing completed successfully");

            fileHandler.writeReportToJson(config);
            System.out.println("Report generation completed successfully");

        } catch (IOException | PrintingException e) {
            System.err.println("Error during processing: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
