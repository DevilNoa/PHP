package org.example.report;

import org.example.filehandling.FileHandler;
import org.example.filehandling.PrintingJobConfiguration;

import java.io.IOException;

public class PrintReport {
    private static final String INPUT_FILE_PATH = "import/input.json";

    public void printReportToFile() {
        FileHandler fileHandler = new FileHandler();
        try {
            PrintingJobConfiguration configuration = fileHandler.readConfig(INPUT_FILE_PATH);
            fileHandler.writeReportToJson(configuration);
        } catch (IOException e) {
            throw new IllegalStateException("Unable to generate printing house report.", e);
        }
    }
}
