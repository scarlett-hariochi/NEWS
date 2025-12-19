package org.example.service;

import org.example.model.Parameters;
import org.example.model.RiskLevel;
import org.example.model.Score;
import org.example.util.DateUtil;

public class Calculator {

    public Score calculate(Parameters p) {

        int total = 0;
        boolean hasCriticalParameter = false;

        int r = respirationScore(p.getRespirationRate());
        total += r;
        hasCriticalParameter |= (r == 3);

        int o = oxygenScore(p.getOxygenSaturation());
        total += o;
        hasCriticalParameter |= (o == 3);

        if (p.isSupplementalOxygen()) {
            total += 2;
        }

        int t = temperatureScore(p.getTemperature());
        total += t;
        hasCriticalParameter |= (t == 3);

        int s = systolicScore(p.getSystolicBP());
        total += s;
        hasCriticalParameter |= (s == 3);

        int h = heartRateScore(p.getHeartRate());
        total += h;
        hasCriticalParameter |= (h == 3);

        int c = consciousnessScore(p.getConsciousness());
        total += c;
        hasCriticalParameter |= (c == 3);

        RiskLevel risk = classifyRisk(total, hasCriticalParameter);

        return new Score(total, risk, DateUtil.now());
    }

    private RiskLevel classifyRisk(int total, boolean hasCritical) {
        if (total >= 7) return RiskLevel.HIGH;
        if (total >= 5) return RiskLevel.MEDIUM;
        if (hasCritical) return RiskLevel.LOW_MEDIUM;
        return RiskLevel.LOW;
    }

    private int respirationScore(int value) {
        if (value <= 8) return 3;
        if (value <= 11) return 1;
        if (value <= 20) return 0;
        if (value <= 24) return 2;
        return 3;
    }

    private int oxygenScore(int value) {
        if (value <= 91) return 3;
        if (value <= 93) return 2;
        if (value <= 95) return 1;
        return 0;
    }

    private int temperatureScore(double value) {
        if (value <= 35.0) return 3;
        if (value <= 36.0) return 1;
        if (value <= 38.0) return 0;
        if (value <= 39.0) return 1;
        return 2;
    }

    private int systolicScore(int value) {
        if (value <= 90) return 3;
        if (value <= 100) return 2;
        if (value <= 110) return 1;
        if (value <= 219) return 0;
        return 3;
    }

    private int heartRateScore(int value) {
        if (value <= 40) return 3;
        if (value <= 50) return 1;
        if (value <= 90) return 0;
        if (value <= 110) return 1;
        if (value <= 130) return 2;
        return 3;
    }

    private int consciousnessScore(char value) {
        return value == 'A' ? 0 : 3;
    }
}