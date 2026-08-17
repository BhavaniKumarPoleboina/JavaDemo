package com.javafunda;

import java.math.BigDecimal;
import java.math.BigInteger;


public class BigInt1 {
	
	boolean b;
	String s;
	Dog d;
	BigInteger bi=new BigInteger("93393797747487373483438483483478437878384384738478438");
	BigInteger bi1=new BigInteger("93393797747487373483438483483478437878384384738859674");
	BigDecimal bd=new BigDecimal("354.56");
	BigDecimal b2=new BigDecimal(bi);
	BigInteger sum1=bi.add(bi1);
	BigInteger sub=bi.subtract(bi1);
	BigInteger mul=bi.multiply(bi1);
	BigInteger div=bi.divide(bi1);
	BigInteger sum2=bd.toBigInteger();
	BigInteger sum3=sum2.add(bi);
	
	
	
	public static void main(String[] args) {
	
		  BigInt1 b2=new BigInt1();
		  System.out.println(b2.b);
		  System.out.println(b2.d);
		  System.out.println(b2.s);
		  System.out.println(b2.bi);
		  System.out.println(b2.bi1);
		  System.out.println(b2.bd);
		  System.out.println("Addition :" +b2.sum1);
		  System.out.println(b2.sum3);
		  System.out.println("Subtractions:"+b2.sub);
		  System.out.println("Multiplication:"+b2.mul);
		  System.out.println("Division:" +b2.div);
		  
		  
		  
		
	}

}
