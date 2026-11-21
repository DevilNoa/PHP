package org.example.paper;

public enum PaperSize {
    A1(4),
    A2(3),
    A3(2),
    A4(1),
    A5(0);

    private final int increasesFromA5;

    PaperSize(int increasesFromA5) {
        this.increasesFromA5 = increasesFromA5;
    }

    public int getIncreasesFromA5() {
        return increasesFromA5;
    }
}
