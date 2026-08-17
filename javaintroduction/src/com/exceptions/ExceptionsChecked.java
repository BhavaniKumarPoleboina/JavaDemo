package com.exceptions;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class ExceptionsChecked {

	public static void main(String[] args) throws FileNotFoundException{
		System.out.println("main method started!!");
		File f=new File("P:\\VCUBE\\vcube4.txt");
		FileReader fr;
        fr = new FileReader(f);
		
		System.out.println("main method ended!!");
		
	}

}
