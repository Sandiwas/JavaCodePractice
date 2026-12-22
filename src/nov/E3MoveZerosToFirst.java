package nov;

import java.util.Arrays;

public class E3MoveZerosToFirst {
	public static void main(String[] args) {
		int[] arr = { 1, 0, 3, 0, 5, 0, 7 };
		int index = arr.length - 1;
		for (int i = arr.length - 1; i >= 0; i--) {
			if (arr[i] != 0) {
				arr[index--] = arr[i];
			}
		}
		System.out.println(Arrays.toString(arr));
		System.out.println(index);
		for (int j = index; j >= 0; j--) {
			arr[j] = 0;
		}
		System.out.println(Arrays.toString(arr));
	}
}
