package nov;

import java.util.Arrays;

public class E1SortBinaryArray {
	public static void main(String[] args) {
		int[] arr = { 0, 0, 0, 1, 0, 1, 0, 1 };
		int index=0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == 0) {
				arr[index++] = arr[i];
			}
		}
		System.out.println(Arrays.toString(arr));
		for (int i = index; i < arr.length; i++) {
				arr[i] = 1;
		}
		System.out.println(Arrays.toString(arr));
	}
}
