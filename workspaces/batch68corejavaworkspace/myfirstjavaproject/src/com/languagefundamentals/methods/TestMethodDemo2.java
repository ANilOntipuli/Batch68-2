package com.languagefundamentals.methods;

//1)No return type + no arguments
//WAP to do calculator operations using methods.
//Arithmetic Operations:+-*/%
public class TestMethodDemo2 {
	public static void main(String[] args) {
		System.out.println("main method started!");
		// Creating an Object
		TestMethodDemo2 t2 = new TestMethodDemo2();
		// calling all the methods
		t2.addition();
		t2.subtraction();
		t2.multiplication();
		t2.division();
		t2.modulus();

	}

	void addition() {
		int a = 10;
		int b = 20;
		int c = a + b;
		System.out.println("sum of the two numbers:" + c);

	}

	void subtraction() {
		int a = 100;
		int b = 200;
		int c = b - a;
		System.out.println("differnce of the two numbers:" + c);
	}

	void multiplication() {
		int x = 8;
		int y = 5;
		int z = x * y;
		System.out.println("product of two numbers:" + z);
	}

	void division() {
		int a = 36;
		int b = 6;
		int x = a / b;
		System.out.println("divsion of two numbers:" + x);

	}

	void modulus() {
		int k = 99;
		int l = 8;
		int m = k % l;
		System.out.println("reminder of the two numbers :" + m);

	}
}
