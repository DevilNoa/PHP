package org.example.editions;

import org.example.paper.Paper;

public class Newspaper extends Edition {
    private final String date;

    public Newspaper(String title, String date, int numberOfPages, int sizeOfPages, Paper paper) {
        super(title, numberOfPages, sizeOfPages, paper);
        this.date = date;
    }

    public String getDate() {
        return date;
    }
}
