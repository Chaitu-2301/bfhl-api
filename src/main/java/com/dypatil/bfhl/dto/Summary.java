package com.dypatil.bfhl.dto;

public class Summary {

    private int totalElementsReceived;
    private int validElementsProcessed;
    private int invalidElementsIgnored;

    public Summary() {
    }

    
    public Summary(int totalElementsReceived,
                   int validElementsProcessed,
                   int invalidElementsIgnored) {
        this.totalElementsReceived = totalElementsReceived;
        this.validElementsProcessed = validElementsProcessed;
        this.invalidElementsIgnored = invalidElementsIgnored;
    }

  

    public int getTotalElementsReceived() {
        return totalElementsReceived;
    }

    public int getValidElementsProcessed() {
        return validElementsProcessed;
    }

    public int getInvalidElementsIgnored() {
        return invalidElementsIgnored;
    }


    

    public void setTotalElementsReceived(int totalElementsReceived) {
        this.totalElementsReceived = totalElementsReceived;
    }

    public void setValidElementsProcessed(int validElementsProcessed) {
        this.validElementsProcessed = validElementsProcessed;
    }

    public void setInvalidElementsIgnored(int invalidElementsIgnored) {
        this.invalidElementsIgnored = invalidElementsIgnored;
    }
}