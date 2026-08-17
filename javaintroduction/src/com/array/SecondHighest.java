package com.array;

public class SecondHighest {

	public static void main(String[] args) {
		int[] s= {10,22,24,44,20};
		
		int firstmax=s[0];
		int secondmax=s[0];
		
		for(int num:s) {
			if(num > firstmax) {
				secondmax=firstmax;
				firstmax=num;
				
			}
			else if (num > secondmax && num != firstmax) {
                secondmax = num;  // Update second max if it's not the first max
            }
		}
		System.out.println(secondmax);

	}

}
