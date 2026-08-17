package com.java8;

import java.util.function.Predicate;

class Employee{
	 String name;
	 double salary;
	 Employee(String name,double salary)
	 {
		 this.name=name;
		 this.salary=salary;
	 }
	 
}

public class FunctionDemo {

	public static void main(String[] args) {
		
		Predicate<Employee> p=s->s.salary>5000;
		
		Employee[] e= {new Employee("Bhavani",8000),
			new Employee("jashwanth",6000),
			new Employee("siva",4000),
			new Employee("subbu",5000),
			new Employee("narendra",5555)
			};
		
		for(Employee m:e) {
			if(p.test(m)) {
				System.out.println("name:"+m.name);
				System.out.println("Salary:"+m.salary);
			}
			
		}
		
	}

}
