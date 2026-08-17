package com.stringexception;

public class StringBuffer1 {

	public static void main(String[] args) {

		StringBuffer sb = new StringBuffer();
		sb.append("Hell0 Bhavani kumar Bhavani bhavani bhavani");
		sb.ensureCapacity(100);
		System.out.println(sb);
		System.out.println(sb.length());
		System.out.println(sb.capacity());
		// reverse() :this methods is reverse the entire string.

//		insert(index,string s):insert the string at specific index.
		sb.insert(3, "Bhavani");
		System.out.println(sb);

		// 18+16=34
		System.out.println("Start:"+System.currentTimeMillis());
		StringBuffer sb2=new StringBuffer("java");
		String s="Vcube Javafull stack Developer";
		sb2.append("Bhavani");
		
		
	
		for (int i=0;i<10;i++) {
			sb2.append("Bhavani");
		}
		
		long s11=System.currentTimeMillis();
		System.out.println("END:"+s11);
	    
		
		long sbb=System.currentTimeMillis();
		System.out.println("Start:"+sbb);
		
		StringBuilder sbbb=new StringBuilder("Java");
		
		for(int i=0;i<10;i++) {
			sbbb.append("kphb");
		}
		
		long sbb1=System.currentTimeMillis();
		System.out.println("End:"+sbb1);
		System.out.println("difference:" + (sbb1-sbb));
		
		

	}

}
