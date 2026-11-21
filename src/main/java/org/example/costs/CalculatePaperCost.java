package org.example.costs;

import org.example.paper.Paper;
import org.example.paper.PaperSize;

public class CalculatePaperCost {
    public double calculatePaperCost(Paper paper, int numberOfPages, int copies, PaperSize paperSize) {
        int sheetsPerCopy = (int) Math.ceil(numberOfPages / 2.0);
        int totalSheets = sheetsPerCopy * copies;
        return paper.calculatePrice(paperSize) * totalSheets;
    }
}
