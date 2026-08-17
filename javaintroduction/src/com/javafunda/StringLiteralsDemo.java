package com.javafunda;


//== operator is always checks the address of the object.
// where as .equals() method check the content of the string.
//String literals will always store into SCP(String Constant Pool).
//If the content is same for two string scp will not create new space and will pointing to the same address.

public class StringLiteralsDemo {

	public static void main(String[] args) {

		String s = "Vcube";
		String s1="Vcube";
		System.out.println(s);
		System.out.println(s1);
		if (s==s1) {
			System.out.println("Both are same");
		}
		else {
			System.out.println("Both are not same");
		}
		if (s.equals(s1)) {
			System.out.println("Both are same");
			
		}
		else {
			System.out.println("Both are not same");
		}
       
		String s3=new String("Java is simple");
		String s4=new String("Java is simple");
	    if (s3==s4) {
	    	System.out.println("Both are same");
	    	
	    }
	    else {
	    	System.out.println("Both are not same");
	    }
	    if (s3.equals(s4)) {
	    	System.out.println("Both are same");
	    }
	    else {
	    	System.out.println("Both are not same");
	    	
	    }
	    
	    String s5="Java";
	    String s6=new String("Java");
	    if (s5==s6) {
	    	System.out.println("Both are same4");
	    	
	    }
	    else {
	    	System.out.println("Both are not same");
	    }
	    if (s5.equals(s6)) {
	    	System.out.println("Both are same");
	    }
	    else {
	    	System.out.println("Both are not same");
	    	
	    }
	}

}
