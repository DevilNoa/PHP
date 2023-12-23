package org.example.paper;

public class Paper {
    private final String type;
    private final int paperSize;


    public Paper(String type, int price, int sizeOfPages) {
        this.type = type.toLowerCase();
        this.paperSize = sizeOfPages;
    }

    public String getType() {
        return type;
    }


    public int getPaperSize() {
        return paperSize;
    }


}
