package com.collections;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.Map.Entry;

public class HashMapDem0 {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter a String:");
		
		String str=sc.nextLine();
		
	   char[] ch=str.toCharArray();//JAva is Simple
	   Map<Character,Integer> m=new HashMap<>();

	   for(char c:ch) {
		   if(m.containsKey(Character.toLowerCase(c))) {
			   m.put(Character.toLowerCase(c), m.get(Character.toLowerCase(c))+1);
			   if(m.get(Character.toLowerCase(c))>=2) {
				   System.out.println(c +":" + m.get(Character.toLowerCase(c)));
			   }
		   }else {
			   m.put(Character.toLowerCase(c), 1);
		   }
	   }
	   
	   System.out.println(m);
	   
	   Set<Entry<Character, Integer>> enter=m.entrySet();
	   
	   for(Entry<Character,Integer> entries:enter) {
		   
		if(entries.getValue()>=2) {
       	
       	System.out.println(entries.getKey() + " : " + entries.getValue());
       	
       }
	   

	}

	}
}
