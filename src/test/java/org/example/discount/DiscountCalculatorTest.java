package org.example.discount;

import org.example.editions.Book;
import org.example.machine.PrintingMachine;
import org.example.paper.Paper;
import org.example.paper.PaperSize;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DiscountCalculatorTest {
    private final DiscountCalculator calculator = new DiscountCalculator();

    @Test
    void doesNotApplyDiscountAtTheThreshold() {
        Book book = createBook(100);

        assertEquals(1000, calculator.calculateRevenue(book), 0.000001);
    }

    @Test
    void appliesDiscountWhenCopiesExceedThreshold() {
        Book book = createBook(101);

        assertEquals(909, calculator.calculateRevenue(book), 0.000001);
    }

    private Book createBook(int copies) {
        Paper paper = new Paper("plain", 0.05, 20);
        PrintingMachine machine = new PrintingMachine("Book machine", false, 300, 100, 1);
        return new Book("Test book", "Test author", 100, PaperSize.A5, paper, machine,
                copies, 10, 100, 10, false);
    }
}
