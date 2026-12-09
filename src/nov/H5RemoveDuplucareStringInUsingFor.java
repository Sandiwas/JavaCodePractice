package nov;

import java.util.Arrays;

public class H5RemoveDuplucareStringInUsingFor {
	public static void main(String[] args) {
		String[] arr = { "pune", "pu   ne", "mumbai", "mumb ai", "che nnai", "che nnai" };
		arr = removeSpaceInStringMakeLowerCase(arr);
		System.out.println(Arrays.toString(arr));
		removeDuplicateStringInArray(arr);
	}

	public static void removeDuplicateStringInArray(String[] arr) {
		for (int i = 0; i < arr.length; i++) {
			if (arr[i].equals("0")) {
				continue;
			}
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i].equals(arr[j])) {
					arr[j] = "0";
				}
			}
			if (!arr[i].equals("0")) {
				System.out.print(arr[i] + " ");
			}

		}
	}

	public static String[] removeSpaceInStringMakeLowerCase(String[] arr) {

		for (int i = 0; i < arr.length; i++) {
			String lowerCase = "";
			String word = arr[i];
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
