package com.java8;

import java.util.function.Predicate;
class Student{
	String name;
	int marks;
	Student(String name,int marks){
		this.name=name;
		this.marks=marks;
	}
    
}
public class PredicateDemo1 {
	//Wherever condition checking then use the predicate;
	public static void main(String[] args) {
		Student[] s= {new Student("Bhavani",80),
				new Student("jashwanth",90),
				new Student("siva",70),
				new Student("subbu",75),
				new Student("narendra",85)
				};
		
		Predicate<Student> p=s1->s1.marks > 70;
		 
	    for(Student a:s) {
	    	if(p.test(a)) {
	    		System.out.println(a.name + " :" + a.marks);
	    		
	    	}
	    }
		
	}

}
