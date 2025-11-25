package org.example;
import java.text.DecimalFormat;
public class Controller {




    private EnvironmentalSystem system;

    public WardInfo[] wards = new WardInfo[3];
    public HumidityFeed humidity = new HumidityFeed();
    public PollutionFeed pollution = new PollutionFeed();

    private DecimalFormat df = new DecimalFormat("0.0");

    public Controller() {
        system = new EnvironmentalSystem();

        wards[0] = new WardInfo("North", 0, 23f);
        wards[1] = new WardInfo("Central", 1, 22f);
        wards[2] = new WardInfo("South", 2, 20f);
        }

        public void updateTemperatures() {
            Temperaturefeed tf = system.getTempfeed();

            for (WardInfo w : wards) {
                w.currenttemperature = tf.getTemperature(wardId);

                if (w.currentTemp < w.idealTemp - 0.5)
                    system.turnHeatingOn(w.id, true);
                else if (w.currentTemp > w.idealTemp + 0.5)
                    system.turnHeatingOn(w.id, false);

                w.heatingOn = system.isHeatingOn(w.id);

                w.outOfRange =
                        (w.currentTemp < w.idealTemp - 0.5) ||
                                (w.currentTemp > w.idealTemp + 0.5);
            }
        }

        public void updateHumidity() {
            HumidityFeed hf = system.getHumidityFeed();

            humidity.inside = hf.getInsideHumidity();
            humidity.outside = hf.getOutsideHumidity();
            humidity.difference = humidity.inside - humidity.outside;

            if (humidity.inside > humidity.outside + 10)
                system.turnDehumidifierOn(true);
            else
                system.turnDehumidifierOn(false);

            humidity.dehumidifierOn = system.isDehumidifierOn();
            humidity.outOfRange = humidity.inside > humidity.outside + 10;
        }

        public void updatePollution() {
            PollutionFeed pf = system.getPollutionFeed();

            pollution.pm25 = pf.getPollution();

            if (pollution.pm25 > 5)
                system.turnAirPurifierOn(true);
            else
                system.turnAirPurifierOn(false);

            pollution.purifierOn = system.isAirPurifierOn();
            pollution.outOfRange = pollution.pm25 > 5;
        }

        public String getCT() {
            return system.getCTScannerStatus();
        }

        public String getUltrasound() {
            return system.getUltrasoundScannerStatus();
        }

        public DecimalFormat df() {
            return df;
        }
    }

    Get Outlook for iOS
}
