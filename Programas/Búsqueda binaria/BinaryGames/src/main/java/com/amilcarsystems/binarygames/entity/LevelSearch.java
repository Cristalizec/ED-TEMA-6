package com.amilcarsystems.binarygames.entity;

public class LevelSearch {
    public static int binarySearch(int[] levels, int target) {
        int low = 0;
        int high = levels.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (levels[mid] == target) {
                return mid; // Nivel encontrado
            } else if (levels[mid] < target) {
                low = mid + 1; // Ir a la derecha
            } else {
                high = mid - 1; // Ir a la izquierda
            }
        }
        return -1; // No encontrado
    }

}
