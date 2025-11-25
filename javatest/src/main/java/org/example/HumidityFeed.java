package org.example;



public class HumidityFeed {
    private int insidehumity;
    private int outsidehumity;
    public HumidityFeed(int insidehumity, int outsidehumity){
        this.insidehumity = insidehumity;
        this.outsidehumity = outsidehumity;
    }
    public int getInsidehumity() {
        return insidehumity;

    }
    public int getOutsidehumity() {
        return outsidehumity;
    }

}

