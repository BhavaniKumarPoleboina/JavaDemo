package com.collections;

import java.util.LinkedHashSet;
import java.util.Set;

public class UniquePairSum {

    public static void main(String[] args) {
        int[] arr = {2, 4, 1, 5, 3, 6, 0, 7, 8};
        int target = 7;

        Set<String> seen = new LinkedHashSet<>();

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) { // start from i+1 to avoid same pair twice
                if (arr[i] + arr[j] == target) {
                    int min = Math.min(arr[i], arr[j]);
                    int max = Math.max(arr[i], arr[j]);
                    seen.add("(" + min + "," + max + ")");
                }
            }
        }

        // Print result
        for (String pair : seen) {
            System.out.print(pair + " ");
        }
    }
}
