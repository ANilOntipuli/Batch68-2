package won;

public class Swap {

	public static void main(String[] args) {
		 Swap t =new  Swap();
		int a = 2, b = 10;
		a = a + b;
		b = a - b;
		a = a - b;
		System.out.println(a + " " + b);
		t.hello();
		

	}



 public void hello() {
		int n = 12345, rev = 0;
		while (n != 0) {
			rev = rev * 10 + n % 10;
			n = n / 10;
		}
		System.out.println(rev);
	}
}
