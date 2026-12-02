package nov;

import java.util.LinkedHashMap;
import java.util.Map;

public class F7CountFrequencyOfCharacters {
	public static void main(String[] args) {
		String str = "Automa tion";
		str = removeSpaceMakeLowerCase(str);
		System.out.println(str);
		findOccurrenceOfChar(str);
	}

	public static void findOccurrenceOfChar(String str) {
		Map<Character, Integer> map = new LinkedHashMap<>();
		char[] arr = str.toCharArray();
		int count = 1;
		for (int i = 0; i < arr.length; i++) {
			if (!map.containsKey(arr[i])) {
				map.put(arr[i], count);
			} else {
				map.put(arr[i], map.get(arr[i]) + count);
			}
		}
		for(char key :map.keySet()) {
			System.out.println(key+" = "+map.get(key) );
		}
	}

	public static String removeSpaceMakeLowerCase(String str) {
		String lowerCase = "";
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (ch != ' ') {
				if (ch >= 'A' && ch <= 'Z') {
					ch = (char) (ch + 32);
				}
				lowerCase = lowerCase + ch;
			}
		}
		return lowerCase;
	}

}
