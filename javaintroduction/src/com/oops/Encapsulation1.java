package com.oops;

public class Encapsulation1 {

	private int nid=0;
	private String name="bhavani";
	private long ph=253522525L;

	public void setNid(int n) {
		this.nid = n;
	}

	public int getNid() {
		return nid;
	}

	public void setName(String name) {
		this.name = name;

	}

	public String getName() {
		return name;
	}

	public void setPhn(long phn) {
		this.ph = phn;
	}

	public long getPhn() {
		return ph;
	}
}
