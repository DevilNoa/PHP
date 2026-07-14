package org.example.filehandling;

import org.junit.jupiter.api.Test;
import org.example.exceptions.PrintingException;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FileHandlerTest {
    @Test
    void readsPricingCopiesAndDiscountSettingsFromJson() throws IOException, PrintingException {
        FileHandler fileHandler = new FileHandler();
        PrintingJobConfiguration configuration = fileHandler.readConfig("import/input.json");

        assertEquals(1, configuration.getPosters().size());
        assertEquals(1, configuration.getBooks().size());
        assertEquals(1, configuration.getNewspapers().size());
        assertEquals(1200, configuration.getPosters().get(0).getCopies());
        assertEquals(2700, configuration.getPosters().get(0).calculateRevenue(), 0.000001);
        assertEquals(7200, configuration.getBooks().get(0).calculateCost(), 0.000001);
        assertEquals(2850, configuration.getNewspapers().get(0).calculateRevenue(), 0.000001);

        fileHandler.processPrinting(configuration);

        assertEquals(121200, configuration.getPrintingMachines().get(0).getTotalPrintedPages());
        assertEquals(72000, configuration.getPrintingMachines().get(1).getTotalPrintedPages());
        assertEquals(3800, configuration.getPrintingMachines().get(0).getRemainingSheets());
        assertEquals(4000, configuration.getPrintingMachines().get(1).getRemainingSheets());
    }
}
