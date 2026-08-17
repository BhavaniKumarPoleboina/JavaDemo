package com.multithreading;



class ThreadJoin1 extends Thread{
	ThreadJoin2 t2;
	ThreadJoin1(ThreadJoin2 t1){
		this.t2=t1;
	}
	int sum1=0;
	public void run() {
		for(int i=0;i<50;i++) {
			if(i==25) {
				try {
					t2.join();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
			sum1=sum1+i;
			System.out.println("Thread1:" + i);
		}
		System.out.println("Thread Sum:" + sum1);	
	}
	
	

	
}

class ThreadJoin2 extends Thread{
	public void run() {
		for(int i=0;i<50;i++) {
			System.out.println("Thread2:" + i);
		}
		
		
	}
	
}

public class ThreadJoin {

	public static void main(String[] args) {
	ThreadJoin2 t2=new ThreadJoin2();
	ThreadJoin1 t1=new ThreadJoin1(t2);
	t2.start();
	t1.start();
	
	}

}
