package com.collections;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.Map.Entry;

public class CountLetters {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String:");
		String s=sc.nextLine();
		
		Map<Character,Integer> m= new HashMap<>();
		for(int i=0;i<s.length();i++) {
			char d=s.charAt(i);
			if(m.containsKey(d)) {
				m.put(d,m.get(d)+1);
			}
			else {
				m.put(d,1);
			}
		}
		 Set<Entry<Character,Integer>> enter = m.entrySet();
		 
		 for(Entry<Character,Integer> entries:enter) {
			 System.out.println(entries.getKey() + ":" +entries.getValue());
		 }
	}

}
