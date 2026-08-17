package com.array;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class Duplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       int[] n= {0,1,0,1};
       Map<Integer,Integer> m=new LinkedHashMap<>();
       List<Integer> l=new ArrayList<>();
       for(int n1:n) {
    	   if(m.containsKey(n1)) {
    		   m.put(n1,m.get(n1)+1);
    	   }
    	   else {
    		   m.put(n1, 1);
    	   }
       }
       Set<Map.Entry<Integer,Integer>> entry=m.entrySet();
       for(Entry<Integer, Integer> entries:entry) {
    	   if(entries.getValue()>=2) {
    		   l.add(entries.getKey());
    	   }
       }
       System.out.println(l);
       int[] s= new int[l.size()];
       for(int j=0;j<s.length;j++) {
    	   s[j]=l.get(j);
       }
       System.out.println(s);
       
	}

}
