package nov;

import java.util.Arrays;

public class G3DuplicateStringInUsingFor {
	public static void main(String[] args) {
		String[] arr = { "pune", "pune", "mum bai", "mu m bai", "chen nai", "chennai" };
		arr = removeSpaceInStringMakeLowerCase(arr);
		System.out.println(Arrays.toString(arr));
		findDuplicateStringOccurrences(arr);

	}

	public static void findDuplicateStringOccurrences(String[] arr) {
		for (int i = 0; i < arr.length; i++) {
			int count = 1;
			if (arr[i].equals("0")) {
				continue;
			}
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i].equals(arr[j])) {
					count++;
					arr[j] = "0";
				}
			}
			if (!arr[i].equals("0") && count > 1) {
				System.out.println(arr[i] + " = " + count);
			}
		}
	}

	public static String[] removeSpaceInStringMakeLowerCase(String[] arr) {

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
				arr[i] = lowerCase;
			}
		}
		return arr;
	}
}
