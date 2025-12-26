package com.languagefundamentals;

// Char literals 
// 65 =A, 97 =a
//a
//bb
//cc
/// dddd

public class TestliteralsDemo3 {
	static String s;

	public static void main(String[] args) {
		boolean b1 = true;
		boolean b2 = false;
		if (b2) {
			System.out.println("Hello Good Aftrenoon!!");
		}
		System.out.println(s);
		TestliteralsDemo3 t3 = null;
		String s1 = null;
		// The local variable s1 may not have been intialized
		System.out.println(s1);
		System.out.println(t3);
		t3 = new TestliteralsDemo3();
		int i1 = 'A';
		int i2 = 'm';
		System.out.println(i1);
		System.out.println(i2);
		char c1 = 'A'; // single quote character
		char c2 = 97; // ASCII
		char c3 = '\u0040'; // Unicode
		System.out.println(c1);
		System.out.println(c2);
		System.out.println(c3);

	}

}
