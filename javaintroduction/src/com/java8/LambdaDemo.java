package com.java8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

@FunctionalInterface
interface Demo{
	String info(String name,int age,float height, double fee);
}


public class LambdaDemo {

	public static void main(String[] args) {
	 Demo d1=(name,age,height,fee)-> {
			return "Name: "+ name +"\n" +"Age:"+age+"\n" + "Height:" + height + "\n" + "Fees:" +fee;	
		};
		
	System.out.println(d1.info("Bhavani",20,5.6F,45500.0));
		
	
	
	
	
	
	List<Integer> al= Arrays.asList(1,2,3,4,5,6,8,10,12,14);
	
	System.out.println(al);
	
	
	
	
	
	
	Scanner sc=new Scanner(System.in);
//	System.out.println("Enter an String:");
//	String s=sc.nextLine();
//	String[] s2=s.split(";");
//	System.out.println("Enter searching String:");
//	String s1=sc.next();
//	int count=0;
//	for(int i=0;i<s2.length;i++) {
//		if(s1.equals(s2[i])) {
//			count++;
//		}
//	}
//	
//	System.out.println(count);
	
	System.out.println("Enter an Integer");
	int n=sc.nextInt();
	int sum=0;
	while(n>0) {
		int n1=n%10;
		sum+=n1*n1;
		n=n/10;
	}
	
	System.out.println(sum);
	
	
	
	
	
	
	 
	String s="The java programming";
	
	String vowels="";

	
	List<Character> lc=new ArrayList<>();
	List<Character> cons=new ArrayList<>();

	
	for(int i=0;i<s.length();i++) {
		char c=s.charAt(i);
		if(c !=' ') { 
		  if(c=='a' ||c=='A' || c=='e' || c=='E' || c =='I' || c=='i' || c=='o' || c=='O' || c=='e' || c=='E') {
			if(!lc.contains(c)) {
			  
			  lc.add(c);
			  
			}
		}
		else {
			
			if(!cons.contains(c)) {
			
			cons.add(c);
		}
	  }	
	}
	
	
	
	 

	}
	System.out.println("Vowels:" + lc);
	System.out.println("Consonants:" + cons);

	}
	}
