package com.array;

public class PrimeArrays {
	public static void main(String[] args) {

		int[] a = { 2,5,10,3,30,9,11};

		for (int i = 0; i < a.length; i++) {
			boolean status = true;
			for (int j = 2; j < a[i]; j++) {
				if (a[i] % j == 0) {
					status = false;
					break;
				}
			}

			if (status == true) {
				System.out.print(a[i] + " ");
			}
		}

	}

}
