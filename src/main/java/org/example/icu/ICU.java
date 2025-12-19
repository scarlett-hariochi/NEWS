package org.example.icu;

import org.example.model.Parameters;
import org.example.model.Patient;
import org.example.model.Score;
import org.example.service.Calculator;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

public class ICU {

    private final Map<Integer, Patient> beds = new HashMap<>();
    private final Calculator calculator = new Calculator();

    public void menuLoop() {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);

        while (true) {
            System.out.println("\n=== ICU MENU ===");
            System.out.println("n - New patient");
            System.out.println("s - New clinical assessment");
            System.out.println("h - Patient history");
            System.out.println("a - List all patients");
            System.out.println("d - Discharge patient");
            System.out.println("x - Exit");
            System.out.print("Option: ");

            char option = sc.next().charAt(0);

            switch (option) {
                case 'n' -> newPatient(sc);
                case 's' -> newScore(sc);
                case 'h' -> history(sc);
                case 'a' -> printAll();
                case 'd' -> discharge(sc);
                case 'x' -> {
                    System.out.println("Shutting down system...");
                    return;
                }
                default -> System.out.println("Invalid option");
            }
        }
    }

    private void newPatient(Scanner sc) {
        int id = readInt(sc, "Patient ID: ");

        System.out.print("First name: ");
        String firstName = sc.next();
        sc.nextLine();

        System.out.print("Last name: ");
        String lastName = sc.next();
        sc.nextLine();

        int bed = readInt(sc, "Bed number: ");

        Patient patient = new Patient(id, firstName, lastName, bed);
        beds.put(id, patient);

        System.out.println("Patient successfully admitted.");
    }

    private void newScore(Scanner sc) {
        System.out.print("Patient ID: ");
        int id = sc.nextInt();

        Patient patient = beds.get(id);
        if (patient == null) {
            System.out.println("Patient not found.");
            return;
        }

        Parameters p = readParameters(sc);
        Score score = calculator.calculate(p);

        patient.addScore(score);

        System.out.println("Clinical assessment recorded: " + score);
    }

    private void history(Scanner sc) {
        System.out.print("Patient ID: ");
        int id = sc.nextInt();

        Patient patient = beds.get(id);
        if (patient == null) {
            System.out.println("Patient not found.");
            return;
        }

        System.out.println("Patient assessment history:");
        patient.getHistory().forEach(System.out::println);
    }

    private void printAll() {
        if (beds.isEmpty()) {
            System.out.println("No patients currently admitted.");
            return;
        }

        beds.values().forEach(p ->
                System.out.println(p + " | Latest score: " + p.getLatestScore())
        );
    }

    private void discharge(Scanner sc) {
        System.out.print("Patient ID: ");
        int id = sc.nextInt();

        if (beds.remove(id) != null) {
            System.out.println("Patient discharged.");
        } else {
            System.out.println("Patient not found.");
        }
    }

    private Parameters readParameters(Scanner sc) {
        System.out.print("Respiratory rate (rpm): ");
        int resp = sc.nextInt();

        System.out.print("Oxygen saturation (%): ");
        int oxy = sc.nextInt();

        System.out.print("Supplemental oxygen (true/false): ");
        boolean supp = sc.nextBoolean();

        System.out.print("Temperature (Celsius): ");
        double temp = sc.nextDouble();

        System.out.print("Systolic blood pressure: ");
        int sys = sc.nextInt();

        System.out.print("Heart rate: ");
        int hr = sc.nextInt();

        System.out.print("Consciousness level (A/V/P/U): ");
        char cons = sc.next().charAt(0);

        return new Parameters(resp, oxy, supp, temp, sys, hr, cons);
    }

    private int readInt(Scanner sc, String message) {
        while (true) {
            System.out.print(message);

            if (sc.hasNextInt()) {
                int value = sc.nextInt();
                sc.nextLine(); // clear buffer
                return value;
            } else {
                System.out.println("Invalid input. Please enter an integer value.");
                sc.nextLine(); // discard invalid input
            }
        }
    }

}