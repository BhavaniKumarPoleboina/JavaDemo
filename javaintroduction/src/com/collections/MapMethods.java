package com.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class MapMethods {

	public static void main(String[] args) {
		Map<Integer,String> m=new HashMap();
		
		m.put(1,"One");
		m.put(2, "Two");
		m.put(3, "Three");
		m.put(4, "Four");
		
		System.out.println(m);
		
		Map<Character,Character> m1=new HashMap();
        m1.put('A','a');
        m1.put('B','b');
        m1.put('C','c');
        m1.put('D','d');
        m1.put('A','e');
        m1.put('2','A');
        System.out.println("Keys:"+ m1.keySet());
        System.out.println("Values:"+ m1.values());
        System.out.println(m1);
        
        Set<Entry<Character,Character>> enter=m1.entrySet();
        
        for(Entry<Character,Character> entries:enter) {
        	
        	System.out.println(entries.getKey() + " : " + entries.getValue());
        	
        }
        
        
        Map m2=new HashMap();
        m2.putAll(m1);
        System.out.println(m2);
        
        
        Collection d=new ArrayList();
        
        d.add(3);
        d.add(0);
        d.add(1);
        d.add(2);
        d.add(4);
        
        
        Collection d1=new ArrayList();
        d1.add(2);
        d1.add(10);
        
        
        System.out.println(d.removeAll(d1));
        System.out.println(d);
        
        List l=new ArrayList();
        l.add(10);
        l.add(9);
        l.add(8);
        l.add(7);
        l.add(6);
        l.add(5);
        l.add(4);
        
        System.out.println(l);
        
        List l1=new ArrayList();
        int si=l.size();
        System.out.println(si);
        int j=0;
        for(int i=si-1;i>=0;i--) {
        	l1.add(l.get(i));
        	j++;
        }
        System.out.println(l1);
        
        
       
        
        
	}

}
