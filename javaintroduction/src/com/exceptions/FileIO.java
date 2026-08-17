package com.exceptions;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileIO {

	public static void main(String[] args) throws IOException {
		File f=new File("P:\\VCUBE\\abc.pdf");
		System.out.println(f.exists());
	
		f.createNewFile();
		System.out.println(f.exists());
		
		
		File f1=new File("P:\\VCUBE","sql.txt");
		System.out.println();
		f1.createNewFile();
		System.out.println(f1.exists());
		
		
		File f2=new File("P:\\VCUBE\\vcube");
		f2.mkdir();
		File s11=new File("P:\\VCUBE");
		
		System.out.println("****All Files In directory*******");
		String[] s=s11.list();
		
		for(String s1:s) {
			System.out.println(s1);
		}
		FileWriter fw=new FileWriter(f1);
		fw.write("Bhavani");
		fw.write("\t");
		fw.write(89);
		fw.close();
		
		File f5=new File("P:\\VCUBE\\nsm.csv");
		f5.createNewFile();
		FileWriter fw1=new FileWriter(f5,true);
		for(int i=65;i<125;i++) {
			fw1.write(i);
			fw1.write("\n");
			
		}
		fw1.flush();
		fw1.close();
		System.out.println("Successfully Inserted the data into Files");
		
		
		
	}

}
