package practices;

import java.util.Scanner;

public class ReplaceString {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter an String:");
		String s=sc.nextLine();
		
		System.out.println("Enter an older string:");
		String old=sc.nextLine();
		
		System.out.println("Enter an Newest string:");
		String news=sc.nextLine();
		
		String m=s.replace(old, news);
		System.out.println(m);

	}

}
