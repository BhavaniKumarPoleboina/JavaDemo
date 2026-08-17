package com.array;

import java.util.Stack;

public class Brackets {
	
	public static void main(String[] args) {
		
		String[] s={"[{()}]","{[})","({})","{}","[]"};
		Stack<Character> sv=new Stack<>();
		int count=0;
		for(String s1:s) {
		      for(int i=0;i<s1.length();i++) {
		    	  char c=s1.charAt(i);
		    	  if(c == '('|| c=='{' || c=='[') {
		    		  sv.push(c);
		    	  }
		    	  char top = sv.peek();
                  if ((c == ')' && top == '(') || (c == '}' && top == '{') || (c == ']' && top == '[')) {
                      sv.pop();
                      count++;
                  } 
		    	 
		      }
		}
		
		System.out.println(count);
		
	}

}
