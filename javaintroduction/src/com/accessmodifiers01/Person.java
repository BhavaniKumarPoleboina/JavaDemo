package com.accessmodifiers01;

public class Person {
	private String name="Bhavani";
    protected int age=20;
    public String country="India";
    String gender="male";
    Person(){}
    
    private void name1() {
    	System.out.println("Name:"+name);
    }
    protected void age1() {
    	System.out.println("Age:"+age);
    }
    public void country1() {
    	System.out.println("Country:"+country);
    }
    void gender1() {
    	System.out.println("gender:"+gender);
    }
    
	public static void main(String[] args) {
	
		Person p1=new Person();
		p1.name1();
		p1.gender1();
		p1.age1();
		p1.country1();
	}

}
