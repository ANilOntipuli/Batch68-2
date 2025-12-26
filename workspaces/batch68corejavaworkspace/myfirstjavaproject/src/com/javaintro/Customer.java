package com.javaintro;

public class Customer {
	@Override
	protected void finalize() throws Throwable{
		System.out.println("finalize the method !");
	}

	public static void main(String[] args) {
		System.out.println("main method stared !");

		Customer c1 = new Customer(); //@2b2fa4f7// address of the object
		// when ever u create the object it occupies some memory
		
		Customer c2 = new Customer();  //@1dbd16a6
		
		Customer c3 = new Customer();  //@7ad041f3
		
// nullifying the  object reference
		c1 = null;
		
		System.gc(); //-->Runs the garbage collector in the Java Virtual Machine.
		System.out.println(c1);
		System.out.println(c2);
		System.out.println(c3);
	}

}
