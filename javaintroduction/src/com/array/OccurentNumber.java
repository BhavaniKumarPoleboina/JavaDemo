package com.array;

public class OccurentNumber {
	
	public static void main(String[] args) {
            int[] arr= {2,3,45,5,6,2};
            
            int a=2;
            int count=0;
            for(int i=0;i<arr.length;i++) {
            	if (arr[i]==a) {
            		count++;
            	}
            }
            System.out.println(count);
	}
}
