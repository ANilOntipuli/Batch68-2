package com.constructors;

public class Customer {
	int cid;
	String cname;
	int cage;

	// no arg constructor
	Customer() {
		System.out.println("no arg constructor called!");
		cid = 101;
		cname = "unknown";
		cage = 18;
	}

	// one arg constructor
	Customer(int cid) {
		this();
		System.out.println("1-arg constructor called!");
		this.cid = cid;
	}

	// Two arg constructor
	Customer(int cid, String cname) {
		this(cid);
		System.out.println("2-arg construcor called!");
		this.cname = cname;
	}

	// three arg constructor
	Customer(int cid, String cname, int cage) {
		this(cid, cname);
		System.out.println("3-arg constructor called!");
		this.cage = cage;
	}

	public static void main(String[] args) {
		System.out.println("mian method started!");
		Customer c1 = new Customer();
		c1.display();
		Customer c2 = new Customer(102);
		c2.display();
		Customer c3 = new Customer(103, "sajan");
		c3.display();
		Customer c4 = new Customer(104, "Mahi", 23);
		c4.display();
	}

	void display() {
		System.out.println("***********");
		System.out.println("Customer ID:" + cid);
		System.out.println("Customer Name:" + cname);
		System.out.println("Customer Age:" + cage);
		System.out.println("*******");
	}
}
