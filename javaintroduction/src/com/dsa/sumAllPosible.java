package com.dsa;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class sumAllPosible {
	
	
	public static void main(String[] args) {
		
		int n=5;
		List<Integer> numbers=Arrays.asList(1,2,4);
		
		System.out.println(sumAP(n,numbers,new HashMap<>()));
		
		
		
	}
    private static boolean sumAP(int n,List<Integer> numbers,Map<Integer,Boolean> memo) {
    	 
    	 if(n==0) {
    		 return true;
    	 }
    	 
    	 if(n<0) return false;
    	 
    	 
    	 if(memo.containsKey(n)) {
    		 return memo.get(n);
    	 }
    	 for(int num:numbers) {
    		 int a=n-num;
    		 if(sumAP(a,numbers,memo)) {
    			 memo.put(n,true);
    			 System.out.println(memo);
    			 return true;
    			 
    		 }
    	 }
    	
    	 
    	 memo.put(n, false);
    	 
    	 System.out.println(memo);
    	 return false;
    	
    	
    	
    	
    }

}
