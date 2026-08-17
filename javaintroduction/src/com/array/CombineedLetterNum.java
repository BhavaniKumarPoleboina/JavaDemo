package com.array;

public class CombineedLetterNum {

	public static void main(String[] args) {
		
		String s="a3b4c5";
		String m="";
		for(int i=0;i<s.length();i++) {
			   char c=s.charAt(i);
			   if(Character.isDigit(c)) {
				   	int a=Character.getNumericValue(c);
				   	char c1=s.charAt(i-1);
				   	System.out.println(c1);
				   	for(int j=0;j<a;j++) {
				   	  m=m+c1;
				   	}
			   }
		}
        System.out.println(m);
        
	}

}
