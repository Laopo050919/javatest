package org.example;
import org.example.HumidityFeed;
import org.example.Temperaturefeed;

public class EnvironmentalSystem {

    private Temperaturefeed temFeed=new Temperaturefeed();
    private HumidityFeed humidityFeed=new HumidityFeed();
    private PollutionFeed pollutionFeed=new PollutionFeed();
    private boolean[] heating=new boolean[3];
    private boolean dehumidifierOn=false;
    private boolean airPurifierOn=false;

    public Temperaturefeed getTemFeed(){
        return temFeed;
    }
    public HumidityFeed getHumidityFeed(){
        return humidityFeed;
    }
    public PollutionFeed getPollutionFeed(){
        return pollutionFeed;
    }
    public void turnHeatingOn(int wardID,boolean on){
        heating[wardID]=on;
    }
    public void turnAirPurifierOn(boolean on){
        dehumidifierOn=on;

    }
    public void turnDehumidifierOn(boolean on){
        airPurifierOn=on;
    }
    public boolean isHeatingOn(int wardID){
        return heating[wardID];
    }
    public boolean isAirPurifierOn(){
        return airPurifierOn;

    }
    public boolean isDehumidifierOn(){
        return dehumidifierOn;
    }
    public String getUltrasoundScannerStatus(){
        return"Ultrasound is OK.";
    }
    public String getCTScannerStatus(){

        return"CT is OK.";
    }


}

