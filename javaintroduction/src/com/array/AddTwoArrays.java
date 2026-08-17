package com.array;

import java.util.ArrayList;
import java.util.Iterator;

public class AddTwoArrays {

	public static void main(String[] args) {
//		int[] arr1 = { 12, 13, 14, 15, 90 };
//		int[] arr2 = { 23, 45, 67, 67, 77 };// 12+23=35;13+45=58;14+67=81;
//
//		int size = arr1.length;
//		int[] add1 = new int[size];
//
//		for (int i = 0; i < add1.length; i++) {
//			add1[i] = arr1[i] + arr2[i];
//		}
//		System.out.println("Add:");
//		for (int i = 0; i < add1.length; i++) {
//			System.out.print(add1[i] + " ");
//		}
		
		int[] a= {1,3,5,6,7,10,12,14,16,10};
		int target=2;
		ArrayList<int[]> al=new ArrayList<>();
		for(int i=0;i<a.length;i++) {
			for(int j=i+1;j<a.length;j++) {
				if(a[j]-a[i]==target) {
					al.add(new int[]{a[i],a[j]});	
				}
		   }
		}
		
		 for (int[] pairs : al) {
	            System.out.print("Pair: " + pairs[0] + ", " + pairs[1]);
	        }
		 int paircount = 0;
	        for (int i = 0; i < a.length; i++) {
	            for (int j = i + 1; j < a.length; j++) {
	                if (a[j] - a[i] == target) {
	                    paircount++;
	                }
	            }
	        }

	        // Step 2: Create a 2D array to store the pairs
	        int[][] an = new int[paircount][2];

	        // Step 3: Store the pairs in the 2D array
	        int k = 0; // Row index for 2D array
	        for (int i = 0; i < a.length; i++) {
	            for (int j = i + 1; j < a.length; j++) {
	                if (a[j] - a[i] == target) {
	                    an[k][0] = a[i];
	                    an[k][1] = a[j];
	                    k++;
	                }
	            }
	        }

	        // Step 4: Print the pairs
	        for (int i = 0; i < paircount; i++) {
	            System.out.println("Pair: [" + an[i][0] + ", " + an[i][1] + "]");
	        }
	}
}	


