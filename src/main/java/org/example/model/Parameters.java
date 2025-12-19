package org.example.model;

public class Parameters {

    private final int respirationRate;
    private final int oxygenSaturation;
    private final boolean supplementalOxygen;
    private final double temperature;
    private final int systolicBP;
    private final int heartRate;
    private final char consciousness; // A, V, P, U

    public Parameters(
            int respirationRate,
            int oxygenSaturation,
            boolean supplementalOxygen,
            double temperature,
            int systolicBP,
            int heartRate,
            char consciousness
    ) {
        this.respirationRate = respirationRate;
        this.oxygenSaturation = oxygenSaturation;
        this.supplementalOxygen = supplementalOxygen;
        this.temperature = temperature;
        this.systolicBP = systolicBP;
        this.heartRate = heartRate;
        this.consciousness = consciousness;
    }

    public boolean isValid() {
        return respirationRate >= 0 && respirationRate <= 150 &&
                oxygenSaturation >= 50 && oxygenSaturation <= 100 &&
                temperature >= 20 && temperature <= 50 &&
                systolicBP >= 0 && systolicBP <= 300 &&
                heartRate >= 15 && heartRate <= 250 &&
                "AVPU".indexOf(consciousness) >= 0;
    }

    public int getRespirationRate() {
        return respirationRate;
    }

    public int getOxygenSaturation() {
        return oxygenSaturation;
    }

    public boolean isSupplementalOxygen() {
        return supplementalOxygen;
    }

    public double getTemperature() {
        return temperature;
    }

    public int getSystolicBP() {
        return systolicBP;
    }

    public int getHeartRate() {
        return heartRate;
    }

    public char getConsciousness() {
        return consciousness;
    }
}