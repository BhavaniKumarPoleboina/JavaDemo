package com.stringexception;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.SortedSet;
import java.util.TreeSet;

class Employee{
	
	int id;
	String name;
	double salary;
	
	Employee(int id,String name,double salary){
		this.id=id;
		this.name=name;
		this.salary=salary;
		
	}
	

	
}

public class Latentview {

	public static void main(String[] args) {
		
		List<Employee> e=Arrays.asList(
				new Employee(1,"bhavani",20000.20),
				new Employee(2,"poleboina",89000.00),
				new Employee(3,"saanvi",34400.0));
		
		e.stream().filter(e1->e1.salary > 30000).map(emp->emp.name.toUpperCase()).forEach(System.out::println);
	
		
		List name=Arrays.asList(1,34,"bhavani",1.33,444.34,"Kumar");
		System.out.println(name);
		
		
		ListIterator m=name.listIterator();
		while(m.hasNext()) {
			System.out.println(m.next());
		}
		
		
		LinkedList<Integer> s=new LinkedList<>();	
		
		s.add(452);
		s.add(45);
		s.add(456);
		s.add(4568);
		
		System.out.println(s);
		s.addFirst(78);
		System.out.println(s);
		s.addLast(789);
		System.out.println(s);
		int a=s.getFirst();
		
		HashSet h=new HashSet();
		h.add(1);
		h.add(2);
		h.add(2);
		System.out.println(h);
		
		int[] arr= {1,2,3};
		System.out.println(arr);
		
		TreeSet t=new TreeSet();
		t.add(10);
		t.add(1);
		t.add(12);
		
		
		
		
		String n="hello world";
		
		char[] chars=n.toCharArray();
		
		boolean[] bool=new boolean[chars.length];
		
		
		
		for(int i=0;i<chars.length-1;i++) {
			
			if(bool[i]) continue;
			
			int count=1;
			
			for(int j=i+1;j<chars.length-1;j++) {
				
				if(chars[i] == chars[j]) {
					count++;
					bool[j]=true;
				}
			}
			
			System.out.println(chars[i] + "-->" + count);
		}
		

	}

}
