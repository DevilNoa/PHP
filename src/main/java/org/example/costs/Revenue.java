package org.example.costs;

public class Revenue {
    private final int amount;
    private final String editionType;

    public Revenue(int amount, String editionType) {
        this.amount = amount;
        this.editionType = editionType;
    }

    public int getAmount() {
        return amount;
    }

    public String getEditionType() {
        return editionType;
    }
}
