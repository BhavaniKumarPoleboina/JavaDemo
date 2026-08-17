package com.java8;

import java.util.function.Function;

class Student1 {
	String name;
	int marks;

	Student1(String name, int marks) {
		this.name = name;
		this.marks = marks;
	}
}

public class FunctionDemo1 {

	public static void main(String[] args) {

		Student1[] s = { new Student1("Bhavani", 82), new Student1("jashwanth", 92), new Student1("siva", 71),
				new Student1("subbu", 75), new Student1("narendra", 85),new Student1("praveen", 50),new Student1("vcube", 10)};
		Function<Student1, String> f = s1 -> {
			int marks = s1.marks;
			String grade = "";

			if (marks > 90) {
				grade = "A";
			} else if (marks > 80) {
				grade = "B";
			} else if (marks > 70) {
				grade = "C";
			} else if (marks > 60) {
				grade = "e";
			} else {
				grade = "Just passed!!";
			}
			return grade;
		};

		for (Student1 m : s) {
			System.out.println("Name of the student:" + m.name + "\nmarks of the student :" + m.marks
					+ "\ngrade of the student:" + f.apply(m));
		}

	}

}
