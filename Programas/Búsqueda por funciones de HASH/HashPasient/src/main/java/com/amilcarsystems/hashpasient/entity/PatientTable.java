package com.amilcarsystems.hashpasient.entity;

import java.util.HashMap;

public class PatientTable {

    private HashMap<String, Patient> table = new HashMap<>();

    public void addPatient(Patient patient) {
        table.put(patient.getExpediente(), patient);
    }

    public Patient search(String expediente) {
        return table.get(expediente); // null si no existe
    }

    public HashMap<String, Patient> getAll() {
        return table;
    }
}
