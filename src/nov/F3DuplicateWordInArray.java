package nov;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

public class F3DuplicateWordInArray {
	public static void main(String[] args) {
		String[] arr = { "pune", "pune", "mumbai", "mu Mbai", "chEn nai", "chen nAi", "chennai", "Nagpur" };

		arr = removeSpaceMakeLowerCase(arr);
		System.out.println(Arrays.toString(arr));
		findDuplicateWordOccurrence(arr);

	}

	public static void findDuplicateWordOccurrence(String[] arr) {

		Map<String, Integer> map = new LinkedHashMap<>();
		int count = 1;
		for (int i = 0; i < arr.length; i++) {
			if (!map.containsKey(arr[i])) {
				map.put(arr[i], count);
			} else {
				map.put(arr[i], map.get(arr[i]) + count);
			}
		}
		for (String key : map.keySet()) {
			if (map.get(key) > 1) {
				System.out.println(key + " : " + map.get(key));
			}
		}
	}

	public static String[] removeSpaceMakeLowerCase(String[] arr) {

		for (int i = 0; i < arr.length; i++) {
			String word = arr[i];
			String lowerCase = "";
			for (int j = 0; j < word.length(); j++) {
				char ch = word.charAt(j);
				if (ch != ' ') {
					if (ch >= 'A' && ch <= 'Z') {
						ch = (char) (ch + 32);
					}
					lowerCase += ch;
				}
			}
			arr[i] = lowerCase;
		}
		return arr;
	}
}
