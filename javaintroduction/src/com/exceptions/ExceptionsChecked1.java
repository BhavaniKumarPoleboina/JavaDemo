package com.exceptions;


public class ExceptionsChecked1 {
	
	public static void main(String[] args) {
		String s="Java is simple,robust,platform independent good morning hello vcube kphb hyderabad";
		
		String s1=s.replace(" ", "");
		String s2=s1.replace(",","");
		System.out.println(s2);
		
		char[] c=s2.toCharArray();
		for(char c1:c) {
			System.out.print(c1+" ");
		}
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println("***String Representation***");
		int k=0;
		for(int i=0;i<9;i++) {
			for(int j=0;j<8;j++) {
				if(k>=c.length) {
					break;
				}
				
				System.out.print(c[k] + " ");
				k++;
			}
			System.out.println();
			if(k>=c.length) {
				break;
			}
			
		}

//
//		int col=1;
//for(int i=0;i<s.length();i++) {
//	char c = s.charAt(i);
//	if(c==' ' || c==',') {
//		continue;
//	}
//	else {
//		if(col==8) {
//			col=1;
//			System.out.println(c+" ");
//		}
//		else {
//			System.out.print(c+" ");
//			col++;
//		}
//	}
//}

	}

}
