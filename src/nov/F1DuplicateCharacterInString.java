package nov;

import java.util.LinkedHashMap;
import java.util.Map;

public class F1DuplicateCharacterInString {
	public static void main(String[] args) {
		String str = "Aut omation";

		str = removeSpaceMakeLowerCase(str);
		System.out.println("Lower case string is : " + str);
		findDuplicateCharOccurance(str);
	}

	public static String removeSpaceMakeLowerCase(String str) {

		String lowerCase = "";
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (ch != ' ') {
				if (ch >= 'A' && ch <= 'Z') {
					ch = (char) (ch + 32);
				}
				lowerCase += ch;
			}
		}
		return lowerCase;

	}

	public static void findDuplicateCharOccurance(String str) {

		Map<Character, Integer> map = new LinkedHashMap<Character, Integer>();
		char[] arr = str.toCharArray();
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
}
