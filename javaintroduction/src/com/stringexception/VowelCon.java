package com.stringexception;

public class VowelCon {

	public static void main(String[] args) {

		String vowel = "aeiouAEIOU";

		String s = "Bhavani Kumar";

		String even = "";
		String odd = "";

		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			if (vowel.contains(String.valueOf(c))) {
				even += c;
			} else {
				odd += c;
			}
		}
		System.out.println("Vowels:" + even);
		System.out.println("Consonant:" + odd);
		
		String m2="";
		
		String[] s1=s.split(" ");
		for(String s3:s1) {
			for(int i=0;i<s3.length();i++) {
				char m=s3.charAt(i);
				m2=m+m2;
			}
		}
        System.out.println(m2);
	}

}
