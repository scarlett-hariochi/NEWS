package org.example.observer;

import org.example.model.Patient;
import java.util.List;

public interface Observer {
    void update(List<Patient> patients);
}