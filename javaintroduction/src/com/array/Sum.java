package com.array;

import java.util.HashSet;
import java.util.Set;

public class Sum {

	public static void main(String[] args) {
		int[] a = { 10, 3, 4, 56, 677, 888 };
		int sum = 0;
		double avg;

		for (int i = 0; i < a.length; i++) {
			sum += a[i];
		}
		avg=sum/a.length;

		System.out.println("sum of the array:" + sum);
		System.out.println("Avg of the array:" + avg);
		
		
		
		
		int[] arr = {2, 4, 1, 5, 3, 6, 3, 7, 8,0};
        int target = 7;

        Set<String> seenPairs = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    int a1 = Math.min(arr[i], arr[j]);
                    int b1 = Math.max(arr[i], arr[j]);
                    String pair = a1 + "," + b1;

                    if (!seenPairs.contains(pair)) {
                        seenPairs.add(pair);
                        System.out.println("(" + a1 + ", " + b1 + ")");
                    }
                }
            }
        }
	}

}
