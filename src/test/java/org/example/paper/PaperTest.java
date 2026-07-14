package org.example.paper;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PaperTest {
    @Test
    void calculatesPriceFromA5BasePriceForEveryLargerSize() {
        Paper paper = new Paper("plain", 0.05, 20);

        assertEquals(0.05, paper.calculatePrice(5), 0.000001);
        assertEquals(0.06, paper.calculatePrice(4), 0.000001);
        assertEquals(0.072, paper.calculatePrice(3), 0.000001);
        assertEquals(0.0864, paper.calculatePrice(2), 0.000001);
        assertEquals(0.10368, paper.calculatePrice(1), 0.000001);
    }

    @Test
    void rejectsUnknownPaperSize() {
        Paper paper = new Paper("plain", 0.05, 20);

        assertThrows(IllegalArgumentException.class, () -> paper.calculatePrice(0));
        assertThrows(IllegalArgumentException.class, () -> paper.calculatePrice(6));
    }
}
