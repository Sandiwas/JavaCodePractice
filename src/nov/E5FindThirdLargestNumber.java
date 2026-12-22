package nov;

public class E5FindThirdLargestNumber {
	public static void main(String[] args) {
		int[] arr = { 10, 15, 22, 21, 30, 10, 20 };
		findThirdLargestNumberInArray(arr);
	}

	public static void findThirdLargestNumberInArray(int[] arr) {

		if (arr.length < 3) {
			System.out.println("Invalid Input");
			return;
		}

		int largest = Integer.MIN_VALUE;
		int second = Integer.MIN_VALUE;
		int third = Integer.MIN_VALUE;

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > largest) {
				third = second;
				second = largest;
				largest = arr[i];
			} else if (arr[i] > second && largest != arr[i]) {
				third = second;
				second = arr[i];
			}

			else if (arr[i] > third && largest != arr[i] && arr[i] != second) {

				third = arr[i];
			}

		}
		
		if(third == Integer.MIN_VALUE) {
			System.out.println("No third largest number");
		}else {
			System.out.println("Third largest number in array is : "+third);
		}
		

	}
}
