package com.java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

class Employe{
	int id;
	String name;
	double salary;
	
	Employe(int id,String name,double salary){
		this.id=id;
		this.name=name;
		this.salary=salary;
	}
	
}
public class Filter_Map {

	public static void main(String[] args) {
		List<Employe> l=Arrays.asList(
		new Employe(1,"A",10000),
		new Employe(2,"B",13000),
		new Employe(3,"C",25000),
		new Employe(4,"D",20000));
		
		
		
	 List<String> l1=l.stream()
				.filter(e->e.salary >=15000)
				.map(e->e.id + " " + e.name + " " + e.salary)
				.collect(Collectors.toList());
        System.out.println(l1);
        
	}

}
