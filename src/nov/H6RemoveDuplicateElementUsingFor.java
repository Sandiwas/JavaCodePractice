package nov;

import java.util.Arrays;

public class H6RemoveDuplicateElementUsingFor {
	public static void main(String[] args) {
		int[] arr1 = { 2, 3, 4, 4 };
		int[] arr2 = { 3, 5, 6, 6, 6 };
		int[] merged = merge(arr1, arr2);
		System.out.println(Arrays.toString(merged));
		merged = removeDuplicateElementInArray(merged);
		System.out.println(Arrays.toString(merged));
	}

	public static int[] removeDuplicateElementInArray(int[] arr) {
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == 0) {
				continue;
			}
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[j] == arr[i]) {
					arr[j] = 0;
				}
			}
		}
		System.out.println(Arrays.toString(arr));

		int count = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] != 0) {
				count++;
			}
		}
		int[] result = new int[count];

		int index = 0;
		for (int j = 0; j < arr.length; j++) {
			if (arr[j] != 0) {
				result[index++] = arr[j];
			}
		}
		return result;
	}

	public static int[] merge(int[] arr1, int[] arr2) {
		int[] result = new int[arr1.length + arr2.length];
		for (int i = 0; i < arr1.length; i++) {
			result[i] = arr1[i];
		}
		for (int j = 0; j < arr2.length; j++) {
			result[arr1.length + j] = arr2[j];
		}
		return result;
	}
}
