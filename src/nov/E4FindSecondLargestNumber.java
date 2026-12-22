package nov;

public class E4FindSecondLargestNumber {
	public static void main(String[] args) {
		int[] arr = { 10, 15, 22, 21, 30, 10, 20 };
		findSecondLargestNumberInArray(arr);
	}

	public static void findSecondLargestNumberInArray(int[] arr) {

		int largest = Integer.MIN_VALUE;
		int secondLargest = Integer.MIN_VALUE;

		if (arr.length < 2) {
			System.out.println("Invlid input");
			return;
		}

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > largest) {
				secondLargest = largest;
				largest = arr[i];
			} else if (arr[i] > secondLargest && arr[i] != largest) {
				secondLargest = arr[i];
			}
		}
		if (secondLargest == Integer.MIN_VALUE) {
			System.out.println("NO second largest number");

		} else {
			System.out.println("Second largest number in array is " + secondLargest);
		}

	}
}
