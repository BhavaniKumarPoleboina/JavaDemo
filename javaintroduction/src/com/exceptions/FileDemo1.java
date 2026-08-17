package com.exceptions;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileDemo1 {

	public static void main(String[] args) throws IOException {
		File f = new File("P:\\VCUBE\\Files");
		System.out.println(f.exists());
		f.mkdir();
		System.out.println(f.exists());

		File f1 = new File(f, "abc.csv");
		f1.createNewFile();
		System.out.println(f1.exists());

		System.out.println(f1.isFile());

		FileWriter fw = new FileWriter(f1);

		fw.write(99);
		fw.write('\n');
		fw.write(97);
		fw.write('\n');
		fw.write(98);
		fw.write('\n');
		fw.write(100);
		fw.write('\n');
		fw.write("Bhavani");
		fw.write('\t');
		fw.write("Kumar");
		fw.write('\n');
		char[] c= {'s','A','x'};
		fw.write(c);
		
		
		fw.flush();
		fw.close();

		FileReader fr = new FileReader(f1);
//		int i=fr.read();
//		while(i!=-1) {
//			System.out.print((char)i);
//			i=fr.read();
//		}

		int i = fr.read();
		while (i != -1) {
			System.out.print((char) i);
			i = fr.read();
		}
       fr.close();
      //filereader and filewriter not recommender to use the programmer.
       //because filereader read the data character by character which is not convenient to programmer.
       //and FileWriter we have to insert line seperators manually which varies from system to system.
       //To overcome this problem they introduced a bufferWriter and BufferReader
       
	}

}
