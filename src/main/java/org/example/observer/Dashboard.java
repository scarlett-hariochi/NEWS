package org.example.observer;

import org.example.model.Patient;

import java.util.List;

public class Dashboard {
    public void update(List<Patient> patients) {
        System.out.println("=== DASHBOARD ===");
        // print patients
    }
}
