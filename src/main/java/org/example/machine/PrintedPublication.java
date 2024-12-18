package org.example.machine;

public class PrintedPublication {
    private String title;
    private int pagesPrinted;

    public PrintedPublication(String title, int pagesPrinted) {
        this.title = title;
        this.pagesPrinted = pagesPrinted;
    }

    public String getTitle() {
        return title;
    }

    public int getPagesPrinted() {
        return pagesPrinted;
    }
}
