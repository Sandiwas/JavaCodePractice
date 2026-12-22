package nov;

public class E7PairSumEqualsTarget {
	public static void main(String[] args) {
		int[] arr = { 2, 2, 7, 5, 3, 8 };
		int target = 10;
		sort(arr);
		pairOFSum(arr, target);
	}

	public static void pairOFSum(int[] arr, int target) {

		if (arr == null || arr.length < 2) {
			System.out.println("Invalid Input");
		}
		for (int i = 0; i < arr.length; i++) {
			if (i > 0 && arr[i] == arr[i - 1]) {
				continue;
			}
			for (int j = i + 1; j < arr.length; j++) {
				if (j > i + 1 && arr[j] == arr[j - 1]) {
					continue;
				}
				if (arr[i] + arr[j] == target) {
					System.out.println(arr[i] + " + " + arr[j] + " = " + target);
				}
			}
		}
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
