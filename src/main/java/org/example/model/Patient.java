package org.example.model;

import java.util.ArrayList;
import java.util.List;

public class Patient {

    private final int id;
    private final String firstName;
    private final String lastName;
    private final int bedNumber;
    private final List<Score> history = new ArrayList<>();

    public Patient(int id, String firstName, String lastName, int bedNumber) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.bedNumber = bedNumber;
    }

    public void addScore(Score score) {
        history.add(score);
    }

    public List<Score> getHistory() {
        return history;
    }

    public Score getLatestScore() {
        return history.isEmpty() ? null : history.get(history.size() - 1);
    }

    @Override
    public String toString() {
        return "Patient " + id + " - " + firstName + " " + lastName +
                " (Bed " + bedNumber + ")";
    }
}