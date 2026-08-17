package com.patterns;

public class Pattern31 {

	public static void main(String[] args) {
		int a=5;
		for(int i=1;i<a;i++) {
			int current =i;
			for(int j=1;j<=i;j++) {
				System.out.print(current + " ");
				current +=1;
			}
			System.out.println();
		}

	}

}
