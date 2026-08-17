package com.stringexception;

import java.util.Scanner;

public class RestaurentFeedback {

	public static void main(String[] args) {

		RestaurentFeedback rs = new RestaurentFeedback();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a feedback1:");
		String fed1 = sc.nextLine();
		System.out.println("Enter a feedback2:");
		String fed2 = sc.nextLine();
		System.out.println("Enter a specific word:");
		String spec = sc.nextLine();
		System.out.println("Enter a which word we want replace:");
		String repl = sc.nextLine();
		System.out.println("Enter replace word : ");
		String replword = sc.nextLine();
		String feedback1 = rs.feedback(fed1, repl, spec, replword, "feedback1");
		String feedback2 = rs.feedback(fed2, repl, spec, replword, "feedback2");
		if (feedback1.equals(feedback2)) {
			System.out.println("Both feedbacks are same");
		} else {
			System.out.println("Both feedback are not same");
		}
	}

	String feedback(String feedback, String repl, String search, String replword, String label) {

		feedback = feedback.trim().toLowerCase();
		System.out.println("****************");
		System.out.println(label + ":" + feedback);
		if (feedback.contains(search.toLowerCase())) {
			System.out.println("Specific Word is found in " + label + ":" + search);
		} else {
			System.out.println("your searching word is not availabe in the feedback");
		}
		String update = feedback.replace(repl.toLowerCase(), replword.toLowerCase());
		System.out.println(label + ":" + update);
		return update;
	}

}
