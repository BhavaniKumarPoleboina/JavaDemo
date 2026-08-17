package com.stringexception;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Revature {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input Strings
        System.out.print("Enter first string: ");
        String s = sc.next();  // First string (e.g., "rabbit")

        System.out.print("Enter second string: ");
        String a = sc.next();  // Second string (e.g., "ab")

        sc.close();

        // Create a HashMap to store character frequencies in 's'
        Map<Character, Integer> charCountMap = new HashMap<>();

//        // Count occurrences of each character in 's'
//        for (char c : s.toCharArray()) {
//            charCountMap.put(c, charCountMap.getOrDefault(c, 0) + 1);
//        }
//
//        // Print frequencies for characters in 'a' that exist in 's'
//        for (char c : a.toCharArray()) {
//            if (charCountMap.containsKey(c)) {
//                System.out.println(c + ":" + charCountMap.get(c));
//            }
//        }
        
        
        for(int i=0;i<s.length();i++) {
        	char c=s.charAt(i);
        	if(charCountMap.containsKey(c)) {
        		charCountMap.put(c, charCountMap.get(c)+1);
        	}
        	else {
        		charCountMap.put(c, 1);
        	}
        }
        
        System.out.println(charCountMap);
        
        for(int i=0;i<a.length();i++) {
        	char c1=a.charAt(i);
            if(charCountMap.containsKey(c1)) {
            	System.out.println(c1 + ":" + charCountMap.get(c1));
            }
        }
    }
}
