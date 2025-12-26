package com.javaintro;

public class TestDemo2 {
	 
	static void method9() {
		System.out.println("method9 called");
		
	}
	
	void method5() {
		method6();
		System.out.println("Hello method5 !");
	}
	void method6() {
		method7();
		System.out.println("Hello method6 !");
	}
	void method7() {
		method8();
		System.out.println("Hello method7 !");
	}
	void method8() {
		method9();
		System.out.println("Hello method8 !");
	}
	static void method1() {
		method2();
		System.out.println("method1 called ");
		
	}

	static void method2() {
		method3();
		System.out.println("method2 called ");
	}

	static void method3() {
		method4();
		System.out.println("method3 called ");
	}

	static void method4() {
		TestDemo2 t5 = new TestDemo2();
		t5.method5();
		System.out.println("method4 called ");
	}

	public static void main(String[] args) {
		System.out.println("Main method started !");
		method1();
		System.out.println("main method ended !");
	}

}
