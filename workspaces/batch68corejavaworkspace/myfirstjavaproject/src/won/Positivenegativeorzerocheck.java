package won;

import java.util.Scanner;

public class Positivenegativeorzerocheck {

	public static void main(String[] args) {
		System.out.println("main method stared!!");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number:");
		int num = sc.nextInt();
		if (num > 0) {
			System.out.println("The number is positive");
		} else if (num < 0) {
			System.out.println("The numbr is negative");
		} else {
			System.out.println("The number is Zero");
		}
		sc.close();

	}

}
