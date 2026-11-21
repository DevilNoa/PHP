package org.example.costs;

import org.example.editions.Book;
import org.example.machine.PrintingMachine;
import org.example.paper.Paper;
import org.example.paper.PaperSize;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CostCalculatorTest {
    @Test
    void calculatesPaperCostForAllCopiesUsingTwoSidedSheets() {
        Paper paper = new Paper("plain", 0.05, 20);
        PrintingMachine machine = new PrintingMachine("Book machine", false, 300, 100, 1);
        Book book = new Book("Test book", "Test author", 5, PaperSize.A5, paper, machine,
                10, 10, 100, 10, false);

        assertEquals(1.50, new CostCalculator().calculateBookCost(book), 0.000001);
        assertEquals(1.50, book.calculateCost(), 0.000001);
    }
}
