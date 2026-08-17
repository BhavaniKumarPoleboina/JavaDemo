package com.collections;

import java.util.HashMap;
import java.util.Map;

public class RomanInte {
    
    static int roman(String s) {
        
        Map<Character, Integer> rm = new HashMap<>();
        rm.put('I', 1);
        rm.put('V', 5);
        rm.put('X', 10);
        rm.put('L', 50);
        rm.put('C', 100);
        rm.put('D', 500);
        rm.put('M', 1000);
        
        int total = 0;
        int prev = 0;
        
        for (int i = s.length() - 1; i >= 0; i--) {
            int curr = rm.get(s.charAt(i));
            
            if (curr < prev) {
                total += curr;
            } else {
                total -= curr;
            }
            
            prev = curr;
        }
        
        return total;
    }

    public static void main(String[] args) {
        String s = "MCM";  // Output should be 1994
        int total = roman(s);
        System.out.println("The integer value of " + s + " is: " + (-total));
    }
}
