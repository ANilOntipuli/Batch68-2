package com.javaintro;

public class TestDemo {
	void hello() {
		System.out.println("Hello Good Evening !");
		System.out.println("Hello Good Evening !");
		System.out.println("Hello Good Evening !");
		System.out.println("****" + Thread.currentThread().getName());

	}

	public static void main(String[] args) {
		System.out.println("Hello main method");
		System.out.println("Hello main method");
		System.out.println("Hello main method");
		System.out.println("****" + Thread.currentThread().getName());

		TestDemo t = new TestDemo();

		Welcome();
		t.hello();
	}

	static void Welcome() {
		System.out.println("Welcome to JVM Architecture !");
		System.out.println("Welcome to JVM Architecture !");
		System.out.println("Welcome to JVM Architecture !");
		System.out.println("****" + Thread.currentThread().getName());
	}

}
