package org.example.report;

import org.example.machine.PrintedPublication;
import org.example.machine.PrintingMachine;

import java.io.*;

public class MachineReport {
    public void recordPrintedPublications(PrintingMachine printingMachine) {
        String directoryPath = "Reports/";
        String filePath = directoryPath + printingMachine.getName() + "_printed_publications.txt";

        File directory = new File(directoryPath);
        if (!directory.exists()) {
            if (directory.mkdirs()) {
                System.out.println("Directory created: " + directoryPath);
            } else {
                System.out.println("Failed to create directory: " + directoryPath);
                return;
            }
        }

        File file = new File(filePath);
        int totalPrintedPages = 0;
        int totalPrintedPublications = 0;

        if (file.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    if (line.startsWith("Total Printed Pages:")) {
                        totalPrintedPages = Integer.parseInt(line.split(":")[1].trim());
                    } else if (line.startsWith("Total Printed Publications:")) {
                        totalPrintedPublications = Integer.parseInt(line.split(":")[1].trim());
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        for (PrintedPublication publication : printingMachine.getPrintedPublications()) {
            totalPrintedPages += publication.getTotalPages();
            totalPrintedPublications += publication.getCopies();
        }

        try (FileWriter fileWriter = new FileWriter(filePath)) {
            fileWriter.write("Total Printed Pages: " + totalPrintedPages + "\n");
            fileWriter.write("Total Printed Publications: " + totalPrintedPublications + "\n");
            for (PrintedPublication publication : printingMachine.getPrintedPublications()) {
                fileWriter.write("Publication: " + publication.getTitle()
                        + ", Copies: " + publication.getCopies()
                        + ", Total pages: " + publication.getTotalPages() + "\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
