package com.oops;

public class HospitalDemo {

	public static void main(String[] args) {
		Hospital h = new HospitalService();
		h.emergencyService();
		h.bloodService();
		h.xRay();
		h.medicines();
	    h.patients();
		
		
		
		
		System.out.println("*************************************");
		Hospital h1 = new ENT();
		h1.bloodService();
		h1.emergencyService();
		h1.xRay();
		h1.medicines();
	}

}
