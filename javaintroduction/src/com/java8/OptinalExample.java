package com.java8;

import java.util.Optional;
public class OptinalExample {
	public static void main(String[] args) {
	   String[] s=new String[6];
	   s[0]="bhavani";
	   s[1]="kumar";
	   s[3]="poleboina";
	   s[4]="nspalli";
	   Optional<String> s1=Optional.ofNullable(s[2]);
	   System.out.println(s1);// Optional.empty
       if(s1.isPresent()) {
    	   System.out.println("Given value is avaiable:" + s1.get());
       }
       else {
    	   System.out.println("value is not present in array");
       }
	}
}
