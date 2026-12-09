package nov;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

public class F8JoinArrayStringFindDuplicate {
	public static void main(String[] args) {
		char[] arr1 = { 'a', 'b', 'c', 'd' };
		char[] arr2 = { 'c', 'd', 'e', 'f' };
		char[] merged = merge(arr1, arr2);
		System.out.println(Arrays.toString(merged));
		findDuplicateCharInMap(merged);

	}

	public static void findDuplicateCharInMap(char[] arr) {
		Map<Character, Integer> map = new LinkedHashMap<Character, Integer>();

		int count = 1;
		for (int i = 0; i < arr.length; i++) {
			if (!map.containsKey(arr[i])) {
				map.put(arr[i], count);
			} else {
				map.put(arr[i], map.get(arr[i]) + count);
			}
		}
		for (char key : map.keySet()) {
			if (map.get(key) > 1) {
				System.out.println(key + " = " + map.get(key));
			}
		}
	}

	public static char[] merge(char[] arr1, char[] arr2) {
		char[] result = new char[arr1.length + arr2.length];
		for (int i = 0; i < arr1.length; i++) {
			result[i] = arr1[i];
		}
		for (int i = 0; i < arr2.length; i++) {
			result[arr1.length + i] = arr2[i];
		}
		return result;
	}
}
