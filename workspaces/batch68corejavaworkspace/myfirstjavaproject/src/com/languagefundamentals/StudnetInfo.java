package com.languagefundamentals;

public class StudnetInfo {
	// Instance data
	// primitive + instance
	int studentId = 101;
	// Object+instance
	String studentName = "Anil";
	// static data
	// primitive + static
	static int collegeId = 555;
	// object + static
	static String collegeName = "Vcube Software Solutions";

	public static void main(String[] args) {
		System.out.println("main method started!");
		StudnetInfo s1 = new StudnetInfo();
		// static data we can access directly in a same class
		System.out.println(collegeId);
		System.out.println(collegeName);
		System.out.println("************");
		// if we want to access static data in a different class or in a same class
		// we can also access through class name
		System.out.println(StudnetInfo.collegeId);
		System.out.println(StudnetInfo.collegeName);
		// Whenever we want to access instance data in static area
		// we must need to create an object and we can access through Object reference
		// variable
		System.out.println(s1.studentId);
		System.out.println(s1.studentName);
		// we cannot access instance data using class name!!
		// but we can access static data by using object reference variable.
		// System.out.println(StudnetInfo.studentId);
//		Accessing static data using object reference variable is not recommended, our code
//		always Error free and Warning free.
//		Firstly, We will get a warning from compiler like below :
//		Warning : The static field StudentInfo.collegId should be accessed in a static way
		System.out.println("********");
		System.out.println(s1.collegeId);
		System.out.println(s1.collegeName);
		StudnetInfo s2 = null;
		//System.out.println(s2.studentId);// null dot anything is NPE:NullPointerException
		System.out.println(s2.collegeId);

	}

}
