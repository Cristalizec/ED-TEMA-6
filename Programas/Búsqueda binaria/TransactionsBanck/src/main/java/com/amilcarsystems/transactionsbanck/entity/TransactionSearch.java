package com.amilcarsystems.transactionsbanck.entity;

public class TransactionSearch {
    public static int binarySearch(double[] amounts, double target) {
        int low = 0;
        int high = amounts.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (amounts[mid] == target) {
                return mid; // encontrado
            } else if (amounts[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1; // no aparece
    }

}
