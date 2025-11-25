package org.example;

public class Temperaturefeed extends WardInfo {
    private float currenttemperature;
    private float idealtemperature;
    ;

    public Temperaturefeed(String name, int wardID, float currenttemperature, float idealtemperature) {
        super(name, wardID);
        this.currenttemperature = currenttemperature;
        this.idealtemperature = idealtemperature;
    }

    public float getTemperature(int wardID) {

        if (wardID == 0){
            return 23.f;}
        if (wardID == 1){
            return 22.f;}
        if (wardID == 2){
            return 20.f;}


    }
}