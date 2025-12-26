package com.languagefundamentals; // identifiers in this line is 1,2

public class TestIdentifiersDemo1 { // 3

	// instance data
	int student_id = 101; // 4,
	String student_name = "Srinu"; // 5,6
	int _age = 22;
	String $money;

	// instance method
	void welcome_1() { // 7
		System.out.println("welocme to lang funda !"); // 8,9,10
	}

	public static void main(String[] args) { // 11,12
		// creating object
		TestIdentifiersDemo1 t1 = new TestIdentifiersDemo1(); // 13

		// Accessing the data
		System.out.println(t1.student_id);
		System.out.println(t1.student_name);

		// calling the method
		t1.welcome_1();
	}

}
