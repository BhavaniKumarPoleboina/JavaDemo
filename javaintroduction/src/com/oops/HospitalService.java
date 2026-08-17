package com.oops;

public class HospitalService implements Hospital {

	@Override
	public void emergencyService() {
		System.out.println("All emergency cases are accepted");

	}

	@Override
	public void bloodService() {
		System.out.println("All blood groups are available here!!!");

	}

	@Override
	public void xRay() {
		System.out.println("All types of the xrays will do");

	}

	@Override
	public void medicines() {
		System.out.println("All type of the medicines are available related to all diseases");

	}
   
	

}
