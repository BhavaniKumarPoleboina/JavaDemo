package com.stringexception;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class StringMethod {

	public static void main(String[] args) {
		
		String s="Bhavani";
		String s2="Poleboina";
		 
		boolean e=s.equals(s2);
		System.out.println(e);
		
		int c=s.compareTo(s2);
		System.out.println(c);
		
		char c2=s.charAt(2);
		System.out.println(c2);
		
		int cp=s.codePointAt(3);
		System.out.println(cp);
		
		
		boolean ed=s.endsWith("ni");
		System.out.println(ed);
		
		
		boolean sd=s.startsWith("Bh");
		System.out.println(sd);
		
		int io=s.indexOf('B');
		System.out.println(io);
		
	    int lo=s.lastIndexOf('i');
	    System.out.println(lo);
	    
	    String sn=s.replace('a','A');
	    System.out.println(sn);
	    
	    
	    String sf=s.replaceFirst("h","H");
	    System.out.println(sf);
	    
	    String sa=s.replaceAll("a","A");
	    System.out.println(sa);
	    
	    String ne=s.concat("Kumar");
	    System.out.println(ne);
	    
	    boolean cc=s.contains("a");
	    System.out.println(cc);
	    
	    
	    String[] sp=ne.split(" ");
	    for(String sp1:sp) {
	    	System.out.println(sp1);
	    }
	    
	    String sl=s.toLowerCase();
	    System.out.println(sl);
	    
	    String su=s2.toUpperCase();
	    System.out.println(su);
	    
	    System.out.println(s2.trim());
	    String s10=String.valueOf(s);
	    System.out.println("s10:"+s10);
	    
	    char[] tca=s.toCharArray();
	    for(char ca:tca) {
	    	System.out.println(ca);
	    }
	    
	    
	    String dd=s.substring(2,6);
	    
	    System.out.println(dd);
	    
	    
	    List l=new ArrayList();
	    l.add(20);
	    l.add(23);
	    System.out.println(l);
	    boolean sfff=l.contains(20);
	    Iterator si=l.iterator();
	    while(si.hasNext()) {
	    	System.out.println(si.next());
	    }

	    
	    Object d=l.get(0);
	    System.out.println(d);
	    l.set(1, 222);
	    System.out.println(l);

	
	
	
	int ar[]= {1,3,4,56,6,7};
	System.out.println("Enter a number:");
	Scanner sc=new Scanner(System.in);
	int is=sc.nextInt();
	boolean status=false;
	for(int i=0;i<ar.length;i++) {
		if(ar[i]==is) {
			System.out.println(i);
			status=true;
		}
	}
	
	if(!status)
	   System.out.println(-1);
	

}
}
