package org.example.model;

import java.time.LocalDateTime;

public class Score {

    private final int totalScore;
    private final RiskLevel riskLevel;
    private final LocalDateTime timestamp;

    public Score(int totalScore, RiskLevel riskLevel, LocalDateTime timestamp) {
        this.totalScore = totalScore;
        this.riskLevel = riskLevel;
        this.timestamp = timestamp;
    }

    public int getTotalScore() {
        return totalScore;
    }

    public RiskLevel getRiskLevel() {
        return riskLevel;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return "Score{" +
                "totalScore=" + totalScore +
                ", riskLevel=" + riskLevel +
                ", timestamp=" + timestamp +
                '}';
    }
}