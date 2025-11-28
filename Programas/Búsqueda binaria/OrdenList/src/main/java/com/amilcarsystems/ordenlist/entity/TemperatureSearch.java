package com.amilcarsystems.ordenlist.entity;

public class TemperatureSearch {
    public static int binarySearch(int[] temps, int target) {
        int low = 0;
        int high = temps.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (temps[mid] == target) {
                return mid;
            } else if (temps[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

}
