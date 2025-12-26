package com.languagefundamentals.methods;
// No return type + with Arguments : BODMAS

public class TestMethodDemo3 {
	static void subtraction(int a, int b) {
		System.out.println("in addition method");
		System.out.println("Differnce between two numbers:" + (a - b));
	}

	public static void main(String[] args) {

		System.out.println("main method started");
// calling addition
		subtraction(100, 200);
		System.out.println("main method ended");
	}

}
