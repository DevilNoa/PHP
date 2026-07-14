package org.example.machine;

public class PrintedPublication {
    private final String title;
    private final int pagesPerCopy;
    private final int copies;

    public PrintedPublication(String title, int pagesPerCopy, int copies) {
        this.title = title;
        this.pagesPerCopy = pagesPerCopy;
        this.copies = copies;
    }

    public String getTitle() {
        return title;
    }

    public int getPagesPerCopy() {
        return pagesPerCopy;
    }

    public int getCopies() {
        return copies;
    }

    public int getTotalPages() {
        return pagesPerCopy * copies;
    }
}
