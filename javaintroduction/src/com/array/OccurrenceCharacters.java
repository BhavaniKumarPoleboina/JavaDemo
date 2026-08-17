package com.array;

import java.util.Arrays;

public class OccurrenceCharacters {

    public static void main(String[] args) {
        int[] arr = {12,33,44,44, 12, 45, 33};

        Arrays.sort(arr);  // 12 12 33 33 33 44 44 45
        
        for (int i = 0; i < arr.length; i++) {
            int count = 1; 
            int num=arr[i];
            
            while(i<arr.length-1 && num==arr[i+1]) {
            	i++;
            	count++;
            }
                            
            System.out.println(arr[i] + " ---> " + count);
        }
    }
}
