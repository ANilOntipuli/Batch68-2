package com.constructors;

public class Student {
	int sid;
	String Sname;

	// no arg constructor
	//Student() {
	//	System.out.println("no arg consturctor called!!");
	//	sid = 100;
		//Sname = "unknown";
	//}

	Student(int sid, String Sname) {
		System.out.println("parameterized constructor called!!");
		this.sid = sid;
		this.Sname = Sname;

	}

	public static void main(String[] args) {
		// The below Object is created with the help of default constructor.
		// The below Object is create with the help of no arg constructor.
		// Student s1 = new Student();
		// System.out.println(s1.sid);
		// System.out.println(s1.Sname);
		Student s2 = new Student(18, "virat");
		System.out.println(s2.sid);
		System.out.println(s2.Sname);
		//Student s3 = new Student();
		// System.out.println(s3.sid);
		// System.out.println(s3.Sname);
		 System.out.println("main method ended");
	}

}
