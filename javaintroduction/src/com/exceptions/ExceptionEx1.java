package com.exceptions;

import java.io.IOException;

public class ExceptionEx1 {

	public static void main(String[] args) throws IOException {
	   try {
		   System.out.println("My name is bhavani");
		   System.exit(41);
	   }
	   finally {
		   System.out.println("This is finally");
		   return;
	   }
	}

}
