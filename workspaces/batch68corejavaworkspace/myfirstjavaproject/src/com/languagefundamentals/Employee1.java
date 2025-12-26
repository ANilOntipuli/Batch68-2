package com.languagefundamentals;

public class Employee1 {
	int empid;
	double empsal;
	static String orgName = "vcube";
	static int orgId = 123;

	public static void main(String[] args) {
		var id = 101;
		var name = "Anil";
		System.out.println(id);
		System.out.println(name);
		int a;
		// CE : The local variable a may not have been initialized
		// System.out.println(a);
		// Local Variables
		// primitive + local
		int orgid = 666;
		// Object + primitive
		String orgName = "VSS";
		// Illegal modifier for parameter name; only final is permitted
		String name1 = "Yaswanth";
		Employee1 e1 = new Employee1();
		System.out.println(e1.empid);
		System.out.println(e1.empsal);
		System.out.println(orgName);
		System.out.println(orgid);
		System.out.println(Employee1.orgId);
		System.out.println(Employee1.orgName);

	}

}
