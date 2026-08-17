package com.java8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

class Student2{
	int id;
	String name;
	char grade;
	Student2(int id,String name,char grade){
		this.id=id;
		this.name=name;
		this.grade=grade;
	}
}

public class FlatMap_Map {

	public static void main(String[] args) {
		
		List<Student2> list1=new ArrayList<>();
		list1.add(new Student2(1,"A",'a'));
		list1.add(new Student2(2,"B",'b'));
		list1.add(new Student2(3,"C",'c'));
	    
		
		List<Student2> list2=new ArrayList<>();
		list2.add(new Student2(1,"D",'d'));
		list2.add(new Student2(2,"E",'e'));
		list2.add(new Student2(3,"F",'f'));
		
		List<List<Student2>> list=Arrays.asList(list1,list2);
		List<Character> l=list.stream().flatMap(i->i.stream().filter(n->n.name.equals("A")).map(a->a.grade)).collect(Collectors.toList());
	    System.out.println(l);
	    
	    
	    
	    
	    
	    
	    
	    
	    
	   
	}

}
