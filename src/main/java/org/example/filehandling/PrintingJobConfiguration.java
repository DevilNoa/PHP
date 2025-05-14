package org.example.filehandling;

import org.example.editions.Book;
import org.example.editions.Newspaper;
import org.example.editions.Poster;
import org.example.machine.PrintingMachine;
import org.example.paper.Paper;

import java.util.List;

public class PrintingJobConfiguration {
    private final double profitMargin;
    private final List<PrintingMachine> printingMachines;
    private final List<Paper> papers;
    private final List<Poster> posters;
    private final List<Book> books;
    private final List<Newspaper> newspapers;

    public PrintingJobConfiguration(
            double profitMargin,
            List<PrintingMachine> printingMachines,
            List<Paper> papers,
            List<Poster> posters,
            List<Book> books,
            List<Newspaper> newspapers) {
        this.profitMargin = profitMargin;
        this.printingMachines = printingMachines;
        this.papers = papers;
        this.posters = posters;
        this.books = books;
        this.newspapers = newspapers;
    }

    public double getProfitMargin() {
        return profitMargin;
    }

    public List<PrintingMachine> getPrintingMachines() {
        return printingMachines;
    }

    public List<Paper> getPapers() {
        return papers;
    }

    public List<Poster> getPosters() {
        return posters;
    }

    public List<Book> getBooks() {
        return books;
    }

    public List<Newspaper> getNewspapers() {
        return newspapers;
    }
}