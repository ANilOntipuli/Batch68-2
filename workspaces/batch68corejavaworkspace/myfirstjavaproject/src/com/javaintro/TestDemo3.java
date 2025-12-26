package com.javaintro;

public class TestDemo3 {

	static TestDemo3 t = new TestDemo3();
	static int a = 10;

	static {
		System.out.println(a);
		System.out.println("staic block1 called ");
	}

	public static void main(String[] args) {
		System.out.println("main method started ");

	}

	{
		System.out.println(a);
		System.out.println("instance block called ");

	}

}
