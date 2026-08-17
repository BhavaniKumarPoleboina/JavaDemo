package com.multithreading;

public class DemoRunn extends Thread implements Runnable{

	public static void main(String[] args) {
		DemoRunn t =new DemoRunn();
//		Thread t3=new Thread(t);
		t.start();
		
		for(int i=0;i<40;i++)
			   System.out.println("main Class!!" + i);
			

		

	}

	@Override
	public void run() {
		for(int i=0;i<40;i++)
			   System.out.println("Runnable Class!!" + i);
			
		
		
	}
	
	

}
