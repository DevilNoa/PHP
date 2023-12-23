package org.example.editions;

import org.example.paper.Paper;

public class Poster extends Edition {
    private final String date;

    public Poster(String title, int numberOfPages, int sizeOfPages, String date, Paper paper) {
        super(title, numberOfPages, sizeOfPages, paper);
        this.date = date;
    }

    public String getDate() {
        return date;
    }
}
