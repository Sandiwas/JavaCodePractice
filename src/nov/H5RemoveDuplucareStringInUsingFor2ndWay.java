package nov;

import java.util.Arrays;

public class H5RemoveDuplucareStringInUsingFor2ndWay {
	public static void main(String[] args) {
		String[] arr = { "Pune", "pu   ne", "mumbai", "Mumb ai", "che Nnai", "che nnai" };
		arr = removeSpaceInWordAndMakeLowerCaseString(arr);
		System.out.println(Arrays.toString(arr));
		arr = removeDuplicareStringInArray(arr);
		System.out.println(Arrays.toString(arr));
	}

	public static String[] removeDuplicareStringInArray(String[] arr) {

		for (int i = 0; i < arr.length; i++) {
			if (arr[i].equals("0")) {
				continue;
			}
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i].equals(arr[j])) {
					arr[j] = "0";
				}
			}
		}
		System.out.println(Arrays.toString(arr));
		int count = 0;
		for (int i = 0; i < arr.length; i++) {
			if (!arr[i].equals("0")) {
				count++;
			}
		}
		String[] result = new String[count];
		int index = 0;
		for (int i = 0; i < arr.length; i++) {
			if (!arr[i].equals("0")) {
				result[index++] = arr[i];
			}
		}
		return result;
	}

	public static String[] removeSpaceInWordAndMakeLowerCaseString(String[] arr) {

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
