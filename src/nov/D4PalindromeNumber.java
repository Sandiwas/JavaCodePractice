package nov;

public class D4PalindromeNumber {
	public static void main(String args[]) {

		int n = 121;
		int remainder = 0;
		int reverse = 0;
		int temp = n;

		while (n > 0) {
			remainder = n % 10; // extract
			n = n / 10; // remove
			reverse = reverse * 10 + remainder; // added extract number for reverse number
		}
		if (temp == reverse) {
			System.out.println("Given number is palindrome");
		} else {
			System.out.println("Given number is not plaindrome");
		}

	}
}
