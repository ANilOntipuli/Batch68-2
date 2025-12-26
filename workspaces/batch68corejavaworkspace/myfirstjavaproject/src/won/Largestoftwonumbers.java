package won;

import java.util.Scanner;

public class Largestoftwonumbers {

	public static void main(String[] args) {
		System.out.println("main method stared!");
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt(), b = sc.nextInt();
		System.out.println(a > b ? a : b);
		sc.close();

	}

}
