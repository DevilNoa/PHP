package org.example.editions;

import org.example.costs.CostCalculator;
import org.example.machine.PrintingMachine;
import org.example.paper.Paper;

public class Edition {
    private String title;
    private int numberOfPages;
    private int paperSize;
    private Paper paper;



    public Edition(String title, int numberOfPages, int sizeOfPages, Paper paper) {
        this.title = title;
        this.numberOfPages = numberOfPages;
        this.paperSize = sizeOfPages;
        this.paper = paper;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getNumberOfPages() {
        return numberOfPages;
    }

    public void setNumberOfPages(int numberOfPages) {
        this.numberOfPages = numberOfPages;
    }

    public int getPaperSize() {
        return paperSize;
    }

    public void setPaperSize(int sizeOfPages) {
        this.paperSize = sizeOfPages;
    }

    public Paper getPaper() {
        return paper;
    }

    public double calculateCost(){
        CostCalculator costCalculator = new CostCalculator();
        return costCalculator.calculateCost(this);
    }
}
