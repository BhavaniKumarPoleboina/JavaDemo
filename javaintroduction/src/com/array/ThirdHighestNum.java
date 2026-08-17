package com.array;

public class ThirdHighestNum {

	public static void main(String[] args) {
		int[] a = { 36, 67, 1, 78, 22, 90, 12 };
		int temp = 0;
		for (int i = 0; i < a.length; i++) {
			int flag = 0;
			for (int j = 0; j < a.length - 1 - i; j++) {
				if (a[j] > a[j + 1]) {
					temp = a[j];
					a[j] = a[j + 1];
					a[j + 1] = temp;
					flag = 1;
				}

			}
			if (flag == 0)
				break;
		}

		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i] + " ");
		}
		int a1=a.length-1;
        System.out.println();
		System.out.println("third Highest Number:" + a[2]);
		System.out.println("Second highest Number:" + a[1]);
        System.out.println("largest Number:"+ a[a1]);
	}

}
