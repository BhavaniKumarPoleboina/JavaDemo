package com.java8;

import java.util.function.Function;
import java.util.function.Supplier;

public class FunctionDemo2 {

	public static void main(String[] args) {
		Function<Integer,Integer> f=(a)-> {
			return a*a;
			};
			
		System.out.println(f.apply(20));
		
		
		
		Supplier<Integer> s=()->
		{
			return 10;
		};
		System.out.println(s.get());
		
		//predicate-->test() //onearguement -->return boolean
		//function -->apply(); // oneargement-->return 
		//consumer --> accept(); // one arguement -->return nothing
		//supplier--> get()  -->dont take arguement and return something
	}

}
