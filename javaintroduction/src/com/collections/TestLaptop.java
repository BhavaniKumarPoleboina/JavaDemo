package com.collections;

import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

public class TestLaptop {

	public static void main(String[] args) {
		Laptop l1=new Laptop(8,"HP",82333.03);
		Laptop l2=new Laptop(8,"Redmi",32333.03);
		Laptop l3=new Laptop(8,"Asus",42333.03);
		Laptop l4=new Laptop(8,"Lenovo",52333.03);
		Laptop l5=new Laptop(8,"Dell",55333.03);
		
		
		List<Laptop> ll=new LinkedList<>();
		ll.add(l1);
		ll.add(l2);
		ll.add(l3);
		ll.add(l4);
		ll.add(l5);
		
		Comparator<Laptop> cl=new Comparator<Laptop>() {
			public int compare(Laptop o1,Laptop o2) {
				return o1.getBrand().compareTo(o2.getBrand());
			}
		
        };
        Collections.sort(ll,cl);
        for(Laptop l:ll) {
        	System.out.println(l);
        	
        }
	}	
}	


