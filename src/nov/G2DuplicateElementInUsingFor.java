package nov;

public class G2DuplicateElementInUsingFor {
	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 4, 5, 2, 6, 3, 2, 1, 1 };
		findDuplicateElementOccurrences(arr);
	}

	public static void findDuplicateElementOccurrences(int[] arr) {

		for (int i = 0; i < arr.length; i++) {
			int count = 1;
			if (arr[i] == -1) {
				continue;
			}
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] == arr[j]) {
					count++;
					arr[j] = -1;
				}
			}
			if (arr[i] != -1 && count > 1) {
				System.out.println(arr[i] + " = " + count);
			}
		}
	}
}
