package com.exceptions;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class ExceptionChecked {

	public static void main(String[] args) throws IOException, InterruptedException  {
		
		File f=new File("P:\\\\VCUBE\\\\vcube.txt");
		FileReader fr=new FileReader(f);
		
		f.createNewFile();
		fr.read();
		
		
		//IOException:Whenever we want read content from the file then we uses the read method 
		//then shows an ioexceptions
		int i=fr.read();
		//whenever the thread is waiting and sleeping state 
		//then we will get the interrupted exception
//		
		while(i!=-1) {
			System.out.print((char)i);
			
			Thread.sleep(4000);
			i=fr.read();
			
		}
		
		
		

	}

}
