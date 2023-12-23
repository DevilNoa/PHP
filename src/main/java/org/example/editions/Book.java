package org.example.editions;

import org.example.paper.Paper;

public class Book extends Edition {
    private final String author;

    public Book(String title, String author, int numberOfPages, int sizeOfPages, Paper paper) {
        super(title, numberOfPages, sizeOfPages, paper);
        this.author = author;
    }


    public String getAuthor() {
        return author;
    }
}

