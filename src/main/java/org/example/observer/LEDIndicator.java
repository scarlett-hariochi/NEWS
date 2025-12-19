package org.example.observer;

import org.example.model.Patient;

import java.util.List;

public class LEDIndicator {
    public void update(List<Patient> patients) {
        // identifica maior risco
        System.out.println("Highest Risk Level: RED");
    }
}
