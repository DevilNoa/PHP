package org.example.machine;

import org.example.editions.Book;
import org.example.exceptions.PrintingException;
import org.example.paper.Paper;
import org.example.paper.PaperSize;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PrintingMachineTest {
    @Test
    void printsTheWholeCirculationAndTracksPaperAndPages() throws PrintingException {
        PrintingMachine machine = new PrintingMachine("Color press", true, 300, 20, 1);
        Book book = createBook(machine, true, 3, 4);
        machine.loadPaper(20);

        machine.printEdition(book);

        assertEquals(12, machine.getRemainingSheets());
        assertEquals(20, machine.getTotalLoadedSheets());
        assertEquals(8, machine.getTotalPrintedSheets());
        assertEquals(12, machine.getTotalPrintedPages());
        assertEquals(4, machine.getPrintedPublications().get(0).getCopies());
        assertEquals(0.04, machine.calculatePrintingMinutes(book), 0.000001);
    }

    @Test
    void rejectsColorEditionOnBlackAndWhiteMachine() throws PrintingException {
        PrintingMachine machine = new PrintingMachine("BW press", false, 300, 20, 1);
        machine.loadPaper(20);

        assertThrows(PrintingException.class, () -> machine.printEdition(createBook(machine, true, 2, 1)));
    }

    @Test
    void rejectsPaperOverCapacityAndIncompletePrint() throws PrintingException {
        PrintingMachine machine = new PrintingMachine("Small press", false, 300, 5, 1);
        machine.loadPaper(5);

        assertThrows(PrintingException.class, () -> machine.loadPaper(1));
        assertThrows(PrintingException.class, () -> machine.printEdition(createBook(machine, false, 4, 3)));
    }

    private Book createBook(PrintingMachine machine, boolean colorPrinting, int pages, int copies) {
        return new Book("Test book", "Author", pages, PaperSize.A5,
                new Paper("plain", 0.05, 20), machine,
                copies, 10, 100, 10, colorPrinting);
    }
}
