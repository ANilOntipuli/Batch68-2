package won;

import java.util.Scanner;

public class Largestofthreenumbers {

	public static void main(String[] args) {
		System.out.println("main method started!!");
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();
		int max = a;
		if (b > max)
			max = b;
		if (c > max)
			max = c;
		System.out.println(max);
		sc.close();
		System.out.println("main method ended!!");

	}

}
