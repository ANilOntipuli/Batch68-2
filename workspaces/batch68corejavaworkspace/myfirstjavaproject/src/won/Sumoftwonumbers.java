package won;

import java.util.Scanner;

public class Sumoftwonumbers {
	int a = 55;
	int b = 55;

	public static void main(String[] args) {
		System.out.println("main method stared !");
		System.out.println("sum of two numbers");
		Sumoftwonumbers t = new Sumoftwonumbers();
		t.hello();
		int a1 = 25;
		int b1 = 25;
		System.out.println(a1 + b1);

		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt(), b = sc.nextInt();
		System.out.println(a + b);
		sc.close();
		System.out.println("main method ended !");

	}

	void hello() {
		int c = 11;
		int d = 11;
		System.out.println(c + d);
	}
}
