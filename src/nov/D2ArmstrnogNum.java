package nov;

public class D2ArmstrnogNum {
	public static void main(String[] args) {
		int n = 153;
		checkArmstrongNumber(n);
	}

	public static void checkArmstrongNumber(int n) {
		int c = 0;
		int a;
		int temp = n;

		while (n > 0) {
			a = n % 10;  //extract
			n = n / 10;  //remove
			c = c + (a * a * a); //cobe
		}
		if (temp == c) {
			System.out.println(temp + " is armstrong number");
		} else {
			System.out.println(temp + " is not armstring number");
		}
	}
}
