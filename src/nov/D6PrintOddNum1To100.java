package nov;

public class D6PrintOddNum1To100 {
	public static void main(String[] args) {

		int n = 100;
		for (int i = 1; i <= n; i++) {
			if (i % 2 != 0) {
				System.out.print(i + " ");
			}
		}
	}
}
