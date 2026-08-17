package com.oops;

public interface Hospital {

	public static final int op = 1;

	public void emergencyService();

	public abstract void bloodService();

	public abstract void xRay();

	public abstract void medicines();

	default void patients() {
		System.out.println("All patients");
		 bloodPressure();
		
	
	}

	public static void patient() {
		System.out.println("All patients is");
	
	}

	private void bloodPressure() {
		System.out.println("check the blood pressure of the all patients");
	}

}
