package com.javaintro;

public class Mobile {

	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalize method called !");
	}

	void hello() {
		System.out.println("Hello");

		// object created inside the method
		Mobile m1 = new Mobile();
	}

	
	void main(String[] args) {

		Mobile m1 = new Mobile();
		Mobile m2 = new Mobile();
		Mobile m3 = new Mobile();

		// nullify the objects
		m1 = null;

		// Re-assigning the object
		m2 = m3;

		// Anonymous object
		new Mobile();
		hello();

		// Runs the garbage collector in the java virtual machine.
		System.gc();

		System.out.println(m1);
		System.out.println(m2);
		System.out.println(m3);
	}

}
