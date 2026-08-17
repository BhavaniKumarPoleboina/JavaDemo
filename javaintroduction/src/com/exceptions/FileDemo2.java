package com.exceptions;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class FileDemo2 {

	public static void main(String[] args) throws IOException {
		File f=new File("P:\\VCUBE\\Files\\SQL1.csv");
		f.createNewFile();
		
		System.out.println(f.exists());
		FileWriter fw=new FileWriter(f);
		
		fw.write(100);
		fw.write(101);
		fw.write(102);
		fw.write(103);
		fw.write(104);
		fw.write(105);
		fw.write(106);
		
		
		
		BufferedWriter bw=new BufferedWriter(fw);
		bw.write("Bhavani");
		bw.newLine();
		bw.write("Kumar");
		
		bw.write("Poleboina");
		bw.flush();
	
		PrintWriter pw=new PrintWriter(fw);
		pw.write(66);
		pw.write(67);
		pw.write(68);
		
		
		
		
		FileReader fr=new FileReader(f);	
		BufferedReader br=new BufferedReader(fr);
		String line=br.readLine();
		while(line!=null) {
			System.out.println(line);
			line=br.readLine();
			
		}
		
		
		
		
		
		
		
	}

}
