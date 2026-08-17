package com.stringexception;

public class StringReverseAll {

	public static void main(String[] args) {

		
		String s1 = "Bhavani kumar poleboina";
		String s="";
		
		for (int i = s1.length() - 1; i >= 0; i--) {
			char c=s1.charAt(i);
			s+=c;
		}
		System.out.println(s);
		
		
		String r="Java is a Programming Language";
		String[] r1=r.split(" ");
		
		String m="";
		for(int i=r1.length-1;i>=0;i--) {
			m+=r1[i] +" ";
		}
		
		System.out.println(m);
		
		
		
		String f="Software Services";
		
		for(int i=0;i<f.length();i++) {
			int count =0;
			if(f.charAt(i) !=' ') {
				for(int j=0;j<f.length();j++) {
					if(f.charAt(i) == f.charAt(j) && i!=j) {
						count++;
						break;
					}
				}
				
				
				if(count==0) {
					System.out.println(f.charAt(i));
					break;
				}
			}
		}
		
		//remove duplicates from string
		
		String r12="banaans";
		for(int i=0;i<r12.length();i++) {
			int count=0;
			if(r12.charAt(i) != ' ') {
				for(int j=i+1;j<r12.length();j++) {
					if(r12.charAt(i) == r12.charAt(j)) {
						count++;
					}
					
				}
				
				if(count==0) {
					System.out.print(r12.charAt(i));
				}
			}
			
			
 		}
		
		
		// count each character in string
		
		String c="programming";
	    
		
		char[] arr=new char[c.length()];
		int c1=0;
		for(int i=0;i<c.length();i++) {
			int count=1;
			for(int j=i+1;j<c.length();j++) {
				if(c.charAt(i) == c.charAt(j)) {
					count++;
				}
				
			}
			
			
			if(count ==1) {
				arr[c1++]=c.charAt(i);
				
			}
		}
		
		for(char c2:arr) {
		
			System.out.println( "\n"+c2);
		}
		
		for(int i=0;i<arr.length;i++) {
			
			int count=0;
			
			if(arr[i] >= 'a' && arr[i] <='z' || arr[i] >= 'A' && arr[i] <='Z') {
			  for(int j=0;j<c.length();j++) {
				if(arr[i]==c.charAt(j) ) {
					count++;
				}
			}
			
			System.out.print(arr[i] +" --> " + count + ":");
			
			
			}
		}
		
		
		// print duplicate character and count in the string
		
		
		String sm="programming";
		
		for(int i=0;i<sm.length();i++) {
			int count=1;
			for(int j=i+1;j<sm.length();j++) {
				if(sm.charAt(i) == sm.charAt(j) && i!=j) {
					count++;
				}
				
			}
			
			if(count>1) {
				System.out.print(sm.charAt(i) + "=>" + count );
			}
		}
		
		
		
		
		// print highest occured character
		
		
		String ex="aaaaaabbcddddd";
		int max=0;
		for(int i=0;i<ex.length();i++) {
			int count=1;
			for(int j=i+1;j<ex.length();j++) {
				if(ex.charAt(i) == ex.charAt(j)) {
					count++;
				}
			}
			
			if(max<count) {
				max=count;
				System.out.println("\n"+ex.charAt(i));
			}
		}
		
		
		// character is digit or not
		
		String nn="nacre123";
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
