package com.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class CGIExam {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter a Array Size:");
		int size=s.nextInt();
		int[] flowers = new int[size];
		for(int i=0;i<size;i++) {
			System.out.println("Enter"+i+"Flower:");
			flowers[i]=s.nextInt();
		}
		
		System.out.println("Enter a Random Number:");
      
      int random=s.nextInt();
      int[] a=flower(flowers,random);
      List<Integer> c2=new ArrayList<>();
      for(int i=0;i<a.length;i++) {
    	  c2.add(a[i]);
      }
      System.out.println(c2);
      
	}
	static int[] flower(int[] flowerStream,int random) {
		
		
		List<Integer> c1=new ArrayList<>();
		List<Integer> c2=new ArrayList<>();
		for(int i=0;i<random;i++) {
			c1.add(flowerStream[i]);
		}
		
		
		while(random<flowerStream.length) {
			c2.add(flowerStream[random]);
			random+=1;
		}
		Collections.sort(c1);
		Collections.sort(c2,Collections.reverseOrder());
		System.out.println(c1);
		System.out.println(c2);
		int[] answer=new int[flowerStream.length];
		int index=0;
		for(int num:c1) {
			answer[index++]=num;
		}
		for(int num:c2) {
			answer[index++]=num;
		}
		return answer;
		
	}
	
	//15, 12, 18, 11, 20, 14, 13, 17, 19, 16}
}
