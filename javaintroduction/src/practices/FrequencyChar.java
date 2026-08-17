package practices;

import java.util.Scanner;

public class FrequencyChar {

	public static void main(String[] args) {
		
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter an String:");
		String s=sc.next();
		int[] freq=new int[s.length()];
		
		char[] string=s.toCharArray();
		for(int i=0;i<s.length();i++) {
			freq[i]=1;
			for(int j=i+1;j<s.length();j++) {
				if(string[i]==string[j]) {
					freq[i]++;
					string[j]='0';
					
				}
			}
		}
				
	    for(int i=0;i<freq.length;i++) {
	    	if(string[i]!=' ' && string[i]!='0') {
	    		System.out.println(string[i]+":"+freq[i]);
	    	}
	    }
	}

}
