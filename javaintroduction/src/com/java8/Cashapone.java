package com.java8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class Cashapone {

	public static void main(String[] args) {
		int[] arr = {5, 2, 9, 1, 7, 6, 9, 2, 1, 5, 5};
		
		HashMap<Integer,Integer> count1=new HashMap<>();
		for(int c:arr) {
			if(count1.containsKey(c)) {
				count1.put(c,count1.get(c)+1);
			}
			else {
				count1.put(c,1);
			}
			
		}
		
		System.out.println(count1);
		
		ArrayList<Map.Entry<Integer, Integer>> arrr=new ArrayList<>(count1.entrySet());
        arrr.sort(Comparator.comparing(Map.Entry::getValue));
        
        for(Map.Entry<Integer, Integer> name: arrr) {
        	System.out.println(name.getKey() + ":" + name.getValue());
        	
        }
        
        
        
        List<Integer> l=Arrays.asList(1,90,20,30,9,8,5,10);
        
        Optional<Integer>  a=l.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst();//.collect(Collectors.toList());
         
        System.out.println(a.get());
	}

}
