package com.javaintro;

public class TestDemo1 {
	void hello() {
		System.out.println("hello");
	}

	public static void main(String[] args) {
		System.out.println("main method started !");
		TestDemo1 t1 = new TestDemo1();

		welcome();
		t1.hello();
	}

	static void welcome() {
		System.out.println("Welcome to java !!");
	}
}
