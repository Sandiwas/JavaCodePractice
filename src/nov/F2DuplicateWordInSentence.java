package nov;

import java.util.LinkedHashMap;
import java.util.Map;

public class F2DuplicateWordInSentence {
	public static void main(String[] args) {
		String str = "I am Learning learning Java java";
		str = makeLowerCase(str);
		System.out.println(str);
		findDuplicateWordOccurrence(str);
	}

	public static void findDuplicateWordOccurrence(String str) {

		Map<String, Integer> map = new LinkedHashMap<String, Integer>();
		String[] arr = str.split(" ");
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

	public static String makeLowerCase(String str) {
		String lowerCase = "";
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (ch >= 'A' && ch <= 'Z') {
				ch = (char) (ch + 32);
			}
			lowerCase += ch;
		}
		return lowerCase;
	}

}
