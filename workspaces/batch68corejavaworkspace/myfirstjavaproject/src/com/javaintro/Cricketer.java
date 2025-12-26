package com.javaintro;

public class Cricketer {

	int jno;
	String name;

	static int countryId;
	static String CountryName;

	public static void main(String[] args) {
		System.out.println("Welcome to Indian Cricket Team info !");

		// Creating an object for a Cricketer class
		System.out.println("Object1 info : *****");
		Cricketer msd = new Cricketer();

		// Initialization
		countryId = 91;
		CountryName = "India";

		msd.jno = 7;
		msd.name = "Mahendra singh Dhoni";

		// Accessing static data
		System.out.println("Country ID : " + countryId);
		System.out.println("Contry Name : " + CountryName);

		// Accessing instance data
		System.out.println("Jersy No : " + msd.jno);
		System.out.println("name of the Cricketer : " + msd.name);

		System.out.println("Object2 info : *****");
		Cricketer jaddu = new Cricketer();
		jaddu.jno = 8;
		jaddu.name = "Ravendra jadeja";
		System.out.println("Country ID : " + countryId);
		System.out.println("Contry Name : " + CountryName);
		System.out.println("Jersy No : " + jaddu.jno);
		System.out.println("name of the Cricketer : " + jaddu.name);

		System.out.println("Object3 info : *****");
		Cricketer kl = new Cricketer();
		countryId = 92;
		CountryName = "Bharath";

		kl.jno = 1;
		kl.name = "kl Rahul";
		System.out.println("Country ID : " + countryId);
		System.out.println("Contry Name : " + CountryName);
		System.out.println("Jersy No : " + kl.jno);
		System.out.println("name of the Cricketer : " + kl.name);
		
		System.out.println("Object4 info : *****");
		Cricketer rs = new Cricketer();
		

		rs.jno = 45;
		rs.name = "Rohit Sharma";
		System.out.println("Country ID : " + countryId);
		System.out.println("Contry Name : " + CountryName);
		System.out.println("Jersy No : " + rs.jno);
		System.out.println("name of the Cricketer : " + rs.name);
		
		
	}

}
