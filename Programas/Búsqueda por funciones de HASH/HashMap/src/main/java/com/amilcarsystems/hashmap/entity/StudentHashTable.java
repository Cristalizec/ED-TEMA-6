package com.amilcarsystems.hashmap.entity;

import java.util.HashMap;

public class StudentHashTable {

    private HashMap<String, String> table = new HashMap<>();

    public void addStudent(String id, String name) {
        table.put(id, name);
    }

    public String searchStudent(String id) {
        return table.get(id); // retorna null si no existe
    }

    public HashMap<String, String> getAll() {
        return table;
    }
}
