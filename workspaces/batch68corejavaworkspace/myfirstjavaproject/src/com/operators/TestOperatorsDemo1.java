package com.operators;

import java.util.Scanner;
//1) Arithmetic Operators:+ - * / %

public class TestOperatorsDemo1 {

	public static void main(String[] args) {
		System.out.println("main method statred!!");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int a = sc.nextInt();
		System.out.println("Enter b number:");
		int b = sc.nextInt();
		// BODMAS
		System.out.println("Addition of two numbers:" + (a + b));
// The operator - is undefined for the argument type(s) String, int
		System.out.println("Subtraction of two numbers:" + (b - a));
		System.out.println("Multiplication of two numbers:" + (a * b));
		// Division will give Quotient
		System.out.println("Division of two numbers:" + a / b);
		// modulus will give Remainder
		System.out.println("Modulus of two numbers" + a % b);
	}

}
