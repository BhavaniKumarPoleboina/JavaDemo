package com.javaintroduction;

public class GarbageCollection {

	public static void main(String[] args) {
		System.out.println();
		GarbageCollection g = new GarbageCollection();
		GarbageCollection g1 = new GarbageCollection();
		g = null;
		g1 = null;
		System.gc();

	}

	public void finalize() {
		System.out.println("finalize method called !!");
	}
}
