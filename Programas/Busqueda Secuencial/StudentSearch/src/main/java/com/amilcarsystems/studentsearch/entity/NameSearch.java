package com.amilcarsystems.studentsearch.entity;

public class NameSearch {
    public static int search(String[] list, String target) {
        for (int i = 0; i < list.length; i++) {
            if (list[i].equalsIgnoreCase(target)) {
                return i;  // encontrado
            }
        }
        return -1; // no encontrado
    }
}
