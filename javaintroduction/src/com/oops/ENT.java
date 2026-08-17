package com.oops;

public class ENT implements Hospital {

	@Override
	public void emergencyService() {
		System.out.println("All only ENT Emergency services");

	}

	@Override
	public void bloodService() {
		System.out.println("All blood groups are available here!!!");

	}

	@Override
	public void xRay() {
		System.out.println("only do x-ray for related to Ear,Nose,Teeth");

	}

	@Override
	public void medicines() {
		System.out.println("Available only the related to ENT");

	}

}
