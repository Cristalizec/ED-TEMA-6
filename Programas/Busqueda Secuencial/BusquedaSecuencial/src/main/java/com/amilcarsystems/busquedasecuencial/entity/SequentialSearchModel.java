package com.amilcarsystems.busquedasecuencial.entity;

import java.util.Random;

public class SequentialSearchModel {

    private int[] array;

    public SequentialSearchModel(int size) {
        array = new int[size];
        generateArray();
    }

    private void generateArray() {
        Random rand = new Random();
        for (int i = 0; i < array.length; i++) {
            array[i] = rand.nextInt(100) + 1;
        }
    }

    public int[] getArray() {
        return array;
    }

    // Sequential Search
    public String sequentialSearch(int target) {
        int steps = 0;

        for (int i = 0; i < array.length; i++) {
            steps++;
            if (array[i] == target) {
                return "FOUND at index: " + i + " | Steps: " + steps;
            }
        }

        return "NOT FOUND | Steps: " + steps;
    }

    public void regenerateArray() {
        generateArray();
    }
}
