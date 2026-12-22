package nov;

public class E6MissingNumberInArray {
	public static void main(String[] args) {

		int[] arr = { 5, 2, 1, 4, 6, 5, 3 };
		sort(arr);
		findMissingnumber(arr);
	}

	public static void findMissingnumber(int[] arr) {

		if (arr.length < 2) {
			System.out.println("Invalid input");
			return;
		}
		int missing = 1;
		for (int i = 0; i < arr.length; i++) {
			if (i > 0 && arr[i] == arr[i - 1]) {
				continue;
			}
			if (missing != arr[i]) {
				System.out.println("Missing number is : " + missing);
				return;
			}
			missing++;
		}
		System.out.println("Mssing number not if not in arrays : " + missing);
	}

	public static void sort(int[] arr) {
		int n = arr.length;
		for (int i = 0; i < n - 1; i++) {
			for (int j = 0; j < n - i - 1; j++) {
				if (arr[j] > arr[j + 1]) {
					int temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
				}
			}
		}
	}
}
