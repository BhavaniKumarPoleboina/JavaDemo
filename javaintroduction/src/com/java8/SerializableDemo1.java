package com.java8;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Employee1 implements Serializable{
	 String name;
	 String address;
	 transient long number;
}

public class SerializableDemo1 {

	public static void main(String[] args) throws IOException, ClassNotFoundException {
		Employee1 e=new Employee1();
		e.name="Bhavani";
		e.address="NSP";
		e.number=6305580326L;
		
		
		FileOutputStream fs=new FileOutputStream("P:\\VCUBE\\abc3.txt");
		ObjectOutputStream os=new ObjectOutputStream(fs);
		os.writeObject(e);
		os.close();
		fs.close();
		System.out.println("Serialiazable successful");
		
		
		FileInputStream fi=new FileInputStream("P:\\VCUBE\\abc3.txt");
		ObjectInputStream oi=new ObjectInputStream(fi);
		Employee1 em=(Employee1) oi.readObject();
		System.out.println(em.name);
		System.out.println(em.address);
		System.out.println(em.number);
		
		
	}
	 void method1() {
		
	}

}
