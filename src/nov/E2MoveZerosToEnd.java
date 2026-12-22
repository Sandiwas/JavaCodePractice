package nov;

import java.util.Arrays;

public class E2MoveZerosToEnd {
	public static void main(String[] args) {
		int[] arr = { 1, 0, 0, 3, 0, 5 };
		int intdex = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] != 0) {
				arr[intdex++] = arr[i];
			}
		}

		for (int j = intdex; j < arr.length; j++) {

			arr[intdex++] = 0;
		}
		System.out.println(Arrays.toString(arr));
	}
}
