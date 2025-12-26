package won;

public class Palindrome {

	public static void main(String[] args) {
		int n = 152, temp = n, rev = 0;
		while (n != 0) {
			rev = rev * 10 + n % 10;
			n /= 10;
		}
		System.out.println("Main method started!!");
		if (temp == rev)
			System.out.println("Palindrome");
		else
			System.out.println("Not palindrome");
	}

}

