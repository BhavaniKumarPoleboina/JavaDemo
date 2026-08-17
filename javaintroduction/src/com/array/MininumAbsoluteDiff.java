package com.array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MininumAbsoluteDiff {

	public static void main(String[] args) {
		int[] arr= {-1,0,3,6,-5};
		List<int[]> l=new ArrayList();
		Arrays.sort(arr);
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[j]-arr[i]==3) {
					 l.add(new int[]{arr[i], arr[j]});
					
				}
			}
		}
	  System.out.println(l);
       for(int[] s:l) {
    	   for(int k=0;k<s.length;k++) {
    		   System.out.print(s[k] + " ");
    	   }
    	   
       }
	}

}
