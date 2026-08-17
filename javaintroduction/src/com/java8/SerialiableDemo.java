package com.java8;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Emp implements Serializable{
	  String name;
	  String add;
}
public class SerialiableDemo {
	//one object location move from one location to another location such as file,memory,database then called "serialization" ;
	public static void main(String[] args) throws IOException, ClassNotFoundException {
	 	Emp e=new Emp();
	 	e.name="bhavani";
	 	e.add="NSP";
		
		FileOutputStream fileout =new FileOutputStream("P:\\VCUBE\\abc2.txt");
        ObjectOutputStream out=new ObjectOutputStream(fileout);
	    out.writeObject(e);
	    out.close();
	    fileout.close();
	    System.out.println("Serialized data is saved in the file");
       
	    
	    
	    FileInputStream fis=new FileInputStream("P:\\VCUBE\\abc2.txt");
	    ObjectInputStream ois=new ObjectInputStream(fis);
	    Emp e1=(Emp) ois.readObject();
	    System.out.println(e1.name);
	    System.out.println(e1.add);
	    
	}

}
