package nov;

public class D3SumOfDigit {
	public static void main(String[] args) {

		int n = 121;
		int extract = 0;
		int sum = 0;
		int temp = n;

		while (n > 0) {
			extract = n % 10; // extract
			n = n / 10; // remove
			sum = sum + extract;
		}
		System.out.println("sum of digit of " + temp + " is " + sum);
	}
}
